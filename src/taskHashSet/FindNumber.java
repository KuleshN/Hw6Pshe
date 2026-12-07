package taskHashSet;

import java.util.HashSet;
import java.util.Set;

public class FindNumber {
    HashSet<Integer> tenNumbers = new HashSet<>(Set.of(10,20,33,3,4,5,78,12,34,1));

    public void findNum(int number){
        if (tenNumbers.contains(number)){
            System.out.println("число "+number +" есть в данных");
        }else{
            System.out.println("число "+number +" отсутствует");
        }

    }
}
