package taskHashMap;

import java.util.HashMap;
import java.util.Map;

public class Main {
    static void main() {
        PeopleHashMap peopleHashMap = new PeopleHashMap();

        peopleHashMap.setPeople("Ivan",43);
        peopleHashMap.setPeople("Ira",16);
        peopleHashMap.setPeople("Marfa",31);
        peopleHashMap.setPeople("Nikita",17);
        peopleHashMap.setPeople("Artur",55);


        peopleHashMap.printInfo();
        // 2ое задание
        System.out.println(peopleHashMap.getPeople().containsKey("Semen"));
        System.out.println(peopleHashMap.getPeople().containsKey("Ivan"));

       printChildren(peopleHashMap.getPeople(), 18);

    }
       //3тье задание
   static void printChildren(HashMap<String, Integer> map, int age){
       System.out.println("Люди моложе " + age);
        for (HashMap.Entry<String,Integer> entry: map.entrySet()){
            if(entry.getValue()<age){
                System.out.println("Имя "+entry.getKey() + " Возраст "+entry.getValue());}
        }
    }
}



