package net.javaguides.springmvc.helloworld.service;

import lombok.RequiredArgsConstructor;
import net.javaguides.springmvc.helloworld.dao.wel.HelloWorldRepo;
import net.javaguides.springmvc.helloworld.model.HelloWorld;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class HelloWorldServiceImpl implements HelloWorldService{

    private final HelloWorldRepo helloWorldRepo;

    @Override
    public void addHello() throws Exception {
        HelloWorld helloWorld1=new HelloWorld();
        helloWorld1.setMessage("hi from first");
        LocalDateTime localDateTime=LocalDateTime.now();
        helloWorld1.setDateTime(localDateTime.toString());
        if(helloWorld1.getMessage()=="hi from first"){
            throw new Exception("there is eror");
        }
        helloWorldRepo.save(helloWorld1);
    }

    @Override
    public List<HelloWorld> getAllHello() {

        return helloWorldRepo.findAll();
    }
}
