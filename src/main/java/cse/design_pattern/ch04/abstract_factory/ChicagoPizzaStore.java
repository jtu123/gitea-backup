/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cse.design_pattern.ch04.abstract_factory;

/**
 *
 * @author user
 */
public class ChicagoPizzaStore extends PizzaStore{
    private final PizzaIngredientFactory ingredientFactory;

    public ChicagoPizzaStore() {
        ingredientFactory = new ChicagoPizzaIngredientFactory();
    }
    @Override
    protected Pizza createPizza(String type) {
        Pizza pizza;
        if ("cheese".equals(type)) {
            pizza = new CheesePizza(ingredientFactory);
            pizza.setName("Chicago Style Cheese Pizza");
        } else if ("veggie".equals(type)) {
            pizza = new VeggiePizza(ingredientFactory);
            pizza.setName("Chicago Style Veggie Pizza");
        } else {
            throw new IllegalArgumentException("Unknown pizza type: " + type);
        }
        return pizza;
    }
}
