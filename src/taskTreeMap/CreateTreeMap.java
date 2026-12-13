package taskTreeMap;

import java.util.Map;
import java.util.TreeMap;

public class CreateTreeMap {
    private TreeMap<String, Integer> pointsMap = new TreeMap();
    public void setTargetsMap(String name, Integer points){
        this.pointsMap.put(name,points);
    }

    public void printInfo(){
        for(Map.Entry<String,Integer> entry: pointsMap.entrySet()){
            System.out.println(entry.getKey() + " - "+ entry.getValue());
        }
    }
}
