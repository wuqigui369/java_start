package com.ithema.duotai4;

public class Person {
    //养的动物
    private Animal animal;
    //喂的食物
    private String something;

    public Person() {
    }

    public Person(Animal animal, String something) {
        this.animal = animal;
        this.something = something;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setSomething(String something) {
        this.something = something;
    }

    public String getSomething() {
        return something;
    }

    public void keepPet(Animal animal, String something) {
        animal.eat(something);
        if (animal instanceof Dog){
            ((Dog) animal).lookHome();
        } else if (animal instanceof Cat) {
            ((Cat) animal).catchMouse();
        }else {
            System.out.println("其他动物");
        }
    }

}
