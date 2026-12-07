package taskHashSet;

import java.util.HashSet;
import java.util.Set;

public class NameHashSet {
    HashSet<String> nameHashSet = new HashSet<>(Set.of("Петя", "Иван", "Сеня", "Коля"));

    public void findName(String name){
        if(nameHashSet.contains(name)){
            System.out.println("Ваше имя "+name+" найдено в данных ");
        }else{
            System.out.println("Ваше имя "+name+" отсутствует в данных ");
        }
    }
}
