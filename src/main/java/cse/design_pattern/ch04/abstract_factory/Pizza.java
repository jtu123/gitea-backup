/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cse.design_pattern.ch04.abstract_factory;

import java.util.List;
import java.util.stream.Collectors;
/**
 *
 * @author user
 */
public abstract class Pizza {
    
protected String name;
    protected Dough dough;
    protected Sauce sauce;
    protected List<Veggies> veggies;
    protected Cheese cheese;
    protected Pepperoni pepperoni;
    protected Clams clam;

    public abstract void prepare();

    public void bake() {
        System.out.println("Bake for 25 minutes at 350");
    }

    public void cut() {
        System.out.println("Cutting the pizza into diagonal slices");
    }

    public void box() {
        System.out.println("Place pizza in official PizzaStore box");
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("---- " + name + " ----\n");
        if (dough != null) result.append(dough).append('\n');
        if (sauce != null) result.append(sauce).append('\n');
        if (cheese != null) result.append(cheese).append('\n');
        if (veggies != null && !veggies.isEmpty()) {
            result.append(veggies.stream().map(Object::toString)
                    .collect(Collectors.joining(", "))).append('\n');
        }
        if (pepperoni != null) result.append(pepperoni).append('\n');
        if (clam != null) result.append(clam).append('\n');
        return result.toString();
    }
}
