package taskHashMap;

import java.util.HashMap;

public class PeopleHashMap {

    private  HashMap<String, Integer> people = new HashMap<>();
    public void setPeople(String name, int age){
        this.people.put(name, age);
    }

    public HashMap<String, Integer> getPeople(){
        return new HashMap<String, Integer>(people);
    }

    public void printInfo(){
        System.out.println(getPeople());
    }
}
