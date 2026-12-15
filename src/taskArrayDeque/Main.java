package taskArrayDeque;

import java.util.ArrayDeque;

public class Main {
    static void main() {
        CreateArryDeq someArrayDeq = new CreateArryDeq();
        CreateArryDeq secondArrayDeq = new CreateArryDeq();

        someArrayDeq.setNewArrayDeq(50);
        someArrayDeq.setNewArrayDeq(30);
        someArrayDeq.setNewArrayDeq(20);
        someArrayDeq.setNewArrayDeq(40);
        someArrayDeq.setNewArrayDeq(10);
// дз2
        someArrayDeq.printInfo();
        secondArrayDeq.specialset(20);
        secondArrayDeq.specialset(30);
        secondArrayDeq.specialset(40);
        secondArrayDeq.specialset(100);
        secondArrayDeq.specialset(500);

        secondArrayDeq.specislLIFO();

    }
}
