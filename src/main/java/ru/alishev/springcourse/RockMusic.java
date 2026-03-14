package ru.alishev.springcourse;

import org.springframework.stereotype.Service;

public class RockMusic implements Music{
    @Override
    public String getSong(){
        return "Wind cries Mary";
    }
}
