package taskTreeSet;

public class Main {
    static void main() {
        SetTreeSet someSet = new SetTreeSet();

        someSet.setNewTreeSet(5);
        someSet.setNewTreeSet(18);
        someSet.setNewTreeSet(3);
        someSet.setNewTreeSet(99);
        someSet.setNewTreeSet(1);

        someSet.printTreeSet();
// 3тье задание
        FindFrontier findFrontier = new FindFrontier();
        int number = 4;
        System.out.println("Верхнее число " + findFrontier.setHigher(someSet.getNewTreeSet(), number));
        System.out.println("Нижнее число " +findFrontier.setLower(someSet.getNewTreeSet(), number));
    }
}
