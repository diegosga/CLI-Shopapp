/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package duke.choice;

import java.util.Arrays;
import io.helidon.webserver.Routing;
import io.helidon.webserver.ServerConfiguration;
import io.helidon.webserver.WebServer;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.logging. Level;
import java.util.logging.Logger;
/**
 *
 * @author diego
 */
public class ShopApp {
    
    
   
    public static void main(String[] args) {
        System.out.println("Welcome to Duke Shop\n");
        
        Costumer c1= new Costumer("Pinky",3);
        Clothing [] items ={new Clothing("Blue Jacket",20.9,"M"),
            new Clothing("Orange T-shirt",10.5,"S"), 
            new Clothing("Green Scarf",5,"S"),
            new Clothing("Blue T-shirt",10.5,"S")};

       c1.setSize(3);
        
      try {

// demo 9

        ItemList list = new ItemList(items);


        Routing routing = Routing.builder().get("/items", list).build();

        ServerConfiguration config = ServerConfiguration.builder().
                bindAddress(InetAddress.getLocalHost()).port(8888).build();
        WebServer ws = WebServer.create(config, routing);
        ws.start();
        } 
      catch(UnknownHostException ex) {

        ex.printStackTrace();

    }
            
    }
    
}
