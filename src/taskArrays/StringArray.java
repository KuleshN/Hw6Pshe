package taskArrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

public class StringArray {
    private ArrayList<String> poema= new ArrayList<>(Arrays.asList("Я", "сколько можно", "Доброе утро коллеги"));

   public ArrayList<String> getPoema(){
       return new ArrayList<>(poema);
   }

   public void longerSting(){
       AtomicReference<String> longString = new AtomicReference<>("");
       poema.forEach(fewWords->{
           if(fewWords.length()> longString.get().length()){
               longString.set(fewWords);
           }
       });
       System.out.println(longString);

   }
}
