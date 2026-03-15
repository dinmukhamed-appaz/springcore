package ru.alishev.springcourse;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;



public class ClassicalMusic implements Music {

    @Override
    public String getSong(){
        return "Hungarian Rhapsody";
    }

}
