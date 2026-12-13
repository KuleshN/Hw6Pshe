package taskTreeMap;

public class Main {
    static void main() {
        CreateTreeMap students = new CreateTreeMap();

        students.setTargetsMap("Ivan", 66);
        students.setTargetsMap("Artemi", 76);
        students.setTargetsMap("Grisha", 56);
        students.setTargetsMap("Nikita", 66);
        students.setTargetsMap("Zahar", 96);

        students.printInfo();
    }
}
