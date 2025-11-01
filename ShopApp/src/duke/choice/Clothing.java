/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package duke.choice;

/**
 *
 * @author diego
 */

public class Clothing implements Comparable<Clothing>{
    private String desc;
    private double price;
    public static double min_price=10.0;
    public static double min_tax=0.2;
    public Clothing(String desc, double price, String size) {
        this.desc = desc;
        this.price = price;
    }
    private String size = "M";
    private double tax;

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public double getPrice() {
        return price + (price * getTax());
    }

    public void setPrice(double price) {
        this.price = (price > min_price)?price : 10.0;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        if(tax < min_tax){
            System.out.println("Tax is too low, define it again!");
        }else{
            this.tax = tax;
        }
    }

    /**
     *
     * @return
     */
    @Override
    public String toString(){
        return desc + ", "+ price + ", " + getSize() + "\n";
        
        
    }
    @Override 
    public int compareTo(Clothing c){
        return this.desc.compareTo(c.desc);
    }
}
