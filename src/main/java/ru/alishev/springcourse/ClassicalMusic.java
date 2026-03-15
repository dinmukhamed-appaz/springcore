package ru.alishev.springcourse;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ClassicalMusic implements Music {

    List<String> songs = new ArrayList<>();

    {
        songs.add("Hungarian Rhapsody");
        songs.add("Eine kleine Nachtmusik ");
        songs.add("Radetzky March");
    }

    @Override
    public List<String> getSongs(){
        return songs;
    }

}
