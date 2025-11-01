/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duke.choice;

/**
 *
 * @author diego
 */
public class Costumer {
    private String name;
    private String size;
    private Clothing[] items = {};
    
    public Costumer(String name, int measure) {
        this.name = name;
        setSize(measure);
    }
    public String getName() {
        return name;
    }
    
    public String getSize() {
        return size;
    }

    public void setSize(int measure) {
        size = switch (measure) {
            case 1, 2, 3 -> "S";
            case 4, 5, 6 -> "M";
            case 7, 8, 9 -> "L";
            default -> "X";
        };
        
    }

   /* public int getMeasure() {
        return measure;
    }

    public void setMeasure(int measure) {
        this.measure = measure;
    }*/
    public void setItems(Clothing[] items) {
        this.items= items;
    }
    
    
    public Clothing[] getItems() {
        return items;
    }
    
    public double getTotalCost(){
        double cost=0.0;
        for (Clothing item : getItems() ) {
            cost = cost + item.getPrice();
        }
        return cost;
    }

    
}
