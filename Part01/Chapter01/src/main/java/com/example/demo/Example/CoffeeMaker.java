package com.example.demo.Example;

public class CoffeeMaker {
    private EspressoMachine espressoMachine;

    public void setCoffeeMachine(CoffeeMachine coffeeMachine){
        this.coffeeMachine = coffeeMachine;
    }

    public void makeCoffee(){
        System.out.println(espressoMachine.brew());

    }

}
