package net.javaguides.springmvc.helloworld.service;

import net.javaguides.springmvc.helloworld.model.HelloWorld;

import java.util.List;

public interface HelloWorldService {
    public void addHello() throws Exception ;

    public List<HelloWorld> getAllHello();
}
