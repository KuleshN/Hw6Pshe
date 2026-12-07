package taskArrays;

public class Main {

    static void main() {
        TaskArrays1 numbers = new TaskArrays1();
        StringArray stringArray = new StringArray();

        numbers.printArray();
        numbers.addInt(6);
        numbers.printArray();
        numbers.printRightNumbers();
        numbers.sumAllnumbers();
        numbers.addInt(22);
        numbers.maxNumber();

        System.out.println(stringArray.getPoema());
        stringArray.longerSting();
    }

}
