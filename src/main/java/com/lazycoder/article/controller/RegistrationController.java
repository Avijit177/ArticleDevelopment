package com.lazycoder.article.controller;

import com.lazycoder.article.dto.UserDto;
import com.lazycoder.article.event.OnRegistrationCompleteEvent;
import com.lazycoder.article.model.User;
import com.lazycoder.article.service.ArticleUserDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.io.UnsupportedEncodingException;
import java.util.Locale;


@Controller
public class RegistrationController {

    @Autowired
    private ApplicationEventPublisher eventPublisher;


    @Autowired
    private ArticleUserDetailService userDetailService;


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

    @RequestMapping(value = "/registrationConfirm", method = RequestMethod.GET)
    public String confirmRegistration(final HttpServletRequest request, final Model model, @RequestParam("token") final String token) throws UnsupportedEncodingException {
        Locale locale = request.getLocale();
        final String result = userDetailService.validateVerificationToken(token);
        if (result.equals("valid")) {
            final User user = userDetailService.getUser(token);
            // if (user.isUsing2FA()) {
            // model.addAttribute("qr", userService.generateQRUrl(user));
            // return "redirect:/qrcode.html?lang=" + locale.getLanguage();
            // }


            // authWithoutPassword(user);

            model.addAttribute("message", "message.accountVerified");
            return "redirect:/console.html?lang=" + locale.getLanguage();
        }

        model.addAttribute("message", "auth.message." + result);
        model.addAttribute("expired", "expired".equals(result));
        model.addAttribute("token", token);
        return "redirect:/badUser.html?lang=" + locale.getLanguage();
    }


    @PostMapping("/registration")
    public String registerUserAccount(@ModelAttribute("UserDto") UserDto userDto, final HttpServletRequest request) {
        User registeredUser = userDetailService.registerNewUser(userDto);
        eventPublisher.publishEvent(new OnRegistrationCompleteEvent(registeredUser, getAppUrl(request), request.getLocale()));
        return "login";
    }


    private String getAppUrl(HttpServletRequest request) {
        return "http://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();
    }
}
