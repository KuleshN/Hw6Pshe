package taskArrays;

import java.util.ArrayList;
import java.util.Arrays;

public class TaskArrays1 {
    private ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(22,2,3,4,5));

    public ArrayList<Integer> getNumbers(){
        return new ArrayList<>(numbers);
    }

    public void addInt(int num){
        numbers.add(num);
    }

    public void printArray(){
        System.out.println(getNumbers());
    }
// задание 2 чётные числа
    public void printRightNumbers(){
        ArrayList<Integer> rightNumbers = new ArrayList<>();
        numbers.forEach(numbers ->{
            if (numbers%2==0){
                rightNumbers.add(numbers);
            }
                }

                );
        System.out.println(rightNumbers);
    }
// задание 4 вывод суммы
    public void sumAllnumbers(){
        int sumNumbers=0;
        for (int num:getNumbers()){
            sumNumbers+= num;
        }
        System.out.println(sumNumbers);
    };
// задание 5 маскимальное число
   public void maxNumber(){
       int max= numbers.get(0);
       for(int num:numbers){
           if(num > max){
               max=num;
           }
       }
       System.out.println(max);
   }
}

