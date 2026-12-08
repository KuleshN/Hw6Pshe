package taskLinkedHashSet;

import java.util.LinkedHashSet;

public class Task1LinkedHahSet {
    private LinkedHashSet<String> linkedCity = new LinkedHashSet();

    public void setLinkedCity(String city){
        this.linkedCity.add(city);
    }

    public LinkedHashSet<String> getLinkedCity(){
        return new LinkedHashSet<>(linkedCity);
    }

    public void printCitySet(){
        System.out.println(getLinkedCity());
    }

}
