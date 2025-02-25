package net.javaguides.springmvc.helloworld.controller;

import lombok.RequiredArgsConstructor;
import net.javaguides.springmvc.helloworld.model.HelloWorld;
import net.javaguides.springmvc.helloworld.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/wel")
@Validated
@RequiredArgsConstructor
public class HelloJpaController {
    private final HelloWorldService helloWorldService;
    @GetMapping("")
    public String getAllHellos(Model m){
        List<HelloWorld> allHellos=helloWorldService.getAllHello();
        System.out.println(allHellos);
        m.addAttribute("helloWorld",allHellos.get(0));
        return "helloworld";
    }
    @GetMapping("/add")
    public String addHell(Model m) throws Exception{
        helloWorldService.addHello();
        List<HelloWorld> allHellos=helloWorldService.getAllHello();
        m.addAttribute("helloWorld",allHellos.get(allHellos.size()-1));
        return "helloworld";
    }
}
