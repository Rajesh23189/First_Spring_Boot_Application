package com.telusko.FirstSpringBootEx;

import org.springframework.stereotype.Component;

@Component
public class Dev {

    public Dev()
    {
        System.out.println("Dev Bean Created");
    }

    public void build()
    {
        System.out.println("Build An Application");
    }
}
