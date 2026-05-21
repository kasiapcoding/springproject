package com.example.springproject.service;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
//@RequiredArgsConstructor
public class ServiceA {

    @Autowired
    @Lazy
    private ServiceB serviceB;

    public String getMessageA(){
        return "Hello from Service A";
    }

    public String getMessageFromB(){
        return serviceB.getMessageB();
    }
}

/*

Circular Dependency: When running the Spring Boot application we will see this below error on console:

Description:

The dependencies of some of the beans in the application context form a cycle:

┌─────┐
|  serviceA defined in file [/Users/kasiap/Downloads/springproject 10.45.42 PM/target/classes/com/example/springproject/service/ServiceA.class]
↑     ↓
|  serviceB defined in file [/Users/kasiap/Downloads/springproject 10.45.42 PM/target/classes/com/example/springproject/service/ServiceB.class]
└─────┘


Action:

Relying upon circular references is discouraged and they are prohibited by default. Update your application to remove the dependency cycle between beans. As a last resort, it may be possible to break the cycle automatically by setting spring.main.allow-circular-references to true.


Process finished with exit code 1
 */
