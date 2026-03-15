package ru.alishev.springcourse;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RockMusic implements Music{

    List<String> songs = new ArrayList<>();

    {
        songs.add("Sweater Weather");
        songs.add("Numb");
        songs.add("I Wanna Be Yours");

    }


    @Override
    public List<String> getSongs(){
        return songs;
    }
}
