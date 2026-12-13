package taskLinkedHashMap;

public class Main {
    static void main() {
    CreateLinkedHashMap priceMap = new CreateLinkedHashMap();

    priceMap.setPriceLHM("Pirozhok", 2.50);
    priceMap.setPriceLHM("Apple", 0.50);
    priceMap.setPriceLHM("Plum", 1.00);
    priceMap.setPriceLHM("Bread", 2.20);
    priceMap.setPriceLHM("Vatrushka", 1.50);

    priceMap.printPrice();
    }


}
