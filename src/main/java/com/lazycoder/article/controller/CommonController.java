package com.lazycoder.article.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class CommonController {

    @RequestMapping(value = "/ping", method = RequestMethod.GET)
    public String ping(){
        return "ping";
    }

//    @PostMapping(value="/customer/save")
//    @ResponseBody
//    public Customer createCustomer(@ModelAttribute ("customer") Customer customer,
//                                   @ModelAttribute ("address") Address address,
//                                   @RequestParam("file") MultipartFile file, @ModelAttribute ("contact") Contact contact)
//    {
//
//
//        if (file.isEmpty()) {
//            //System.out.println("------------------fail-------------------------");
//        }
//
//        try {
//
//            Path currentRelativePath = Paths.get("");
//            String s = currentRelativePath.toAbsolutePath().toString();
//            s=s+"/src/main/webapp/";
//
//            byte[] bytes = file.getBytes();
//
//            Path path = Paths.get(s+file.getOriginalFilename());
//            System.out.println(path);
//            Files.write(path, bytes);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
////		System.out.println(contact.getContactName());
////		System.out.println(contact.getContactPhone());
//        customer.setImageUrl(file.getOriginalFilename());
//        customer.setAddress(address);
//        customer.getContact().add(contact);
//        customerService.save(customer);
//        return customer;
//    }

}

