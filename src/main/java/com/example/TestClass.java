package com.example;

import com.example.annotation.AutoInjectable;
import com.example.services.SomeInterface;
import com.example.services.AnotherInterface;

public class TestClass {
    @AutoInjectable
    private SomeInterface someService;

    @AutoInjectable
    private AnotherInterface anotherService;

    private String name;

    public TestClass(String name) {
        this.name = name;
    }

    public void execute() {
        System.out.println("TestClass '" + name + "' выполняет операции:");
        if (someService != null) {
            someService.doSomething();
            System.out.println("Info: " + someService.getInfo());
        }
        if (anotherService != null) {
            anotherService.performAction();
            System.out.println("Calculation: 5 + 3 = " + anotherService.calculate(5, 3));
        }
    }

    // Геттеры для проверки
    public SomeInterface getSomeService() {
        return someService;
    }

    public AnotherInterface getAnotherService() {
        return anotherService;
    }
}