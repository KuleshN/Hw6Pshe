package taskLinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class CreateLinkedHashMap {
   private LinkedHashMap<String, Double> priceLHM = new LinkedHashMap<>();
   public void setPriceLHM(String product, Double price){
       this.priceLHM.put(product, price);
   }
   public void printPrice(){
       for(Map.Entry<String, Double> entry : priceLHM.entrySet()){
           System.out.println(entry.getKey()+" - "+entry.getValue());
       }
   }

}
