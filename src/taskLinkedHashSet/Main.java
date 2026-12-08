package taskLinkedHashSet;

public class Main {
    static void main() {
        Task1LinkedHahSet citySet = new Task1LinkedHahSet();

        citySet.setLinkedCity("Moscow");
        citySet.setLinkedCity("New York");
        citySet.setLinkedCity("Tokio");
        citySet.setLinkedCity("Paris");
        citySet.setLinkedCity("Bobruisk");

        citySet.printCitySet();

    }

}
