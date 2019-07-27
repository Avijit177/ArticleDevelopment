package com.lazycoder.article.controller;

import com.lazycoder.article.dto.PasswordDto;
import com.lazycoder.article.dto.UserDto;
import com.lazycoder.article.event.OnRegistrationCompleteEvent;
import com.lazycoder.article.model.User;
import com.lazycoder.article.model.VerificationToken;
import com.lazycoder.article.service.ArticleUserDetailService;
import com.lazycoder.article.service.InterfaceUserSecurityService;
import com.lazycoder.article.util.CommonUtil;
import com.lazycoder.article.util.GenericResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.MessageSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.UUID;


@Controller
public class RegistrationController {

    @Autowired
    private ApplicationEventPublisher eventPublisher;


    @Autowired
    private ArticleUserDetailService userDetailService;

    @Autowired
    private InterfaceUserSecurityService userSecurityService;

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private CommonUtil commonUtil;


    // Registration

//    @RequestMapping(value = "/user/registration", method = RequestMethod.POST)
//    @ResponseBody
//    public String registerNewUserAccount(@Valid final UserDto accountDto, final HttpServletRequest request) {
//       // LOGGER.debug("Registering user account with information: {}", accountDto);
//
//        final User registered = userDetailService.registerNewUser(accountDto);
//        eventPublisher.publishEvent(new OnRegistrationCompleteEvent(registered, getAppUrl(request),request.getLocale()));
//        return "success";
//    }
    
    
    
    @PostMapping("/user/registration")
    public String registerUserAccount(@ModelAttribute("UserDto") UserDto userDto, final HttpServletRequest request) {
        User registeredUser = userDetailService.registerNewUser(userDto);
        eventPublisher.publishEvent(new OnRegistrationCompleteEvent(registeredUser, getAppUrl(request), request.getLocale()));
        return "login";
    }

    @RequestMapping(value = "/registrationConfirm", method = RequestMethod.GET)
    public String confirmRegistration(final HttpServletRequest request, final Model model, @RequestParam("token") final String token) throws UnsupportedEncodingException {
        Locale locale = request.getLocale();
        final String result = userDetailService.validateVerificationToken(token);
        if (result.equals("valid")) {
//        	 if you want to auto logged in user after registration confirmation then these lines will be needed. 
//       	If logged in automatically then show after logged in landing page otherwise show login page	

//            final User user = userDetailService.getUser(token);
//            authWithoutPassword(user);
//        	 model.addAttribute("message", "message.accountVerified");
//            return "redirect:/home.html?lang=" + locale.getLanguage();

       	  model.addAttribute("message", "message.accountVerified");
          return "redirect:/login?lang=" + locale.getLanguage();

        }

        model.addAttribute("message", "auth.message." + result);
        model.addAttribute("expired", "expired".equals(result));
        model.addAttribute("token", token);
        return "redirect:/failure.html?lang=" + locale.getLanguage();
    }


    @RequestMapping(value = "/resendRegistrationToken", method = RequestMethod.GET)
    @ResponseBody
    public GenericResponse resendRegistrationToken(final HttpServletRequest request, @RequestParam("token") final String existingToken) {
        final VerificationToken newToken = userDetailService.generateNewVerificationToken(existingToken);
        final User user = userDetailService.getUser(newToken.getToken());
        mailSender.send(commonUtil.constructResendVerificationTokenEmail(getAppUrl(request), request.getLocale(), newToken, user));
        return new GenericResponse(messageSource.getMessage("message.resendToken", null, request.getLocale()));
    }

    // Reset password

    @RequestMapping(value = "/password/reset", method = RequestMethod.POST)
    @ResponseBody
    public GenericResponse resetPassword(final HttpServletRequest request, @RequestHeader("email") final String userEmail) {
        User user = userDetailService.findUserByEmail(userEmail);
        if (user != null) {
            final String token = UUID.randomUUID().toString();
            userDetailService.createPasswordResetTokenForUser(user, token);
            mailSender.send(commonUtil.constructResetTokenEmail(getAppUrl(request), request.getLocale(), token, user));
            return new GenericResponse(messageSource.getMessage("message.resetPasswordEmail", null, request.getLocale()));
        }
        return new GenericResponse(messageSource.getMessage("Email.user.email", null, request.getLocale()));
    }




    @RequestMapping(value = "/confirm/password/reset", method = RequestMethod.GET)
    public String showChangePasswordPage(final Locale locale, final Model model, @RequestParam("id") final long id, @RequestParam("token") final String token) {
        final String result = userSecurityService.validatePasswordResetToken(id, token);
        if (result != null) {
            model.addAttribute("message", messageSource.getMessage("auth.message." + result, null, locale));
            return "redirect:/login?lang=" + locale.getLanguage();
        }
        return "redirect:/reset_password.html?lang=" + locale.getLanguage();
    }

    @RequestMapping(value = "/password/save", method = RequestMethod.POST)
    @ResponseBody
    public GenericResponse savePassword(final Locale locale, @Valid PasswordDto passwordDto) {
        final User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        userDetailService.changeUserPassword(user, passwordDto.getNewPassword());
        return new GenericResponse(messageSource.getMessage("message.resetPasswordSuc", null, locale));
    }


    // change user password
    @RequestMapping(value = "/password/update", method = RequestMethod.POST)
    @ResponseBody
    public GenericResponse changeUserPassword(final Locale locale, @Valid PasswordDto passwordDto) {
        final User user = userDetailService.findUserByEmail(((User) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getEmail());
        if (!userDetailService.checkIfValidOldPassword(user, passwordDto.getOldPassword())) {
           // throw new InvalidOldPasswordException();
            return new GenericResponse("Invalid old password");
        }
        userDetailService.changeUserPassword(user, passwordDto.getNewPassword());
        return new GenericResponse(messageSource.getMessage("message.updatePasswordSuc", null, locale));
    }


    private String getAppUrl(HttpServletRequest request) {
        return "http://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();
    }
}
