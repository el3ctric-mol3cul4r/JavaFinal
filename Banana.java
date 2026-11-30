/**
 * Banana subclass of items
 */
class Banana extends Items {
    public Banana(String name, int wordLength) {
        super(name, wordLength);
    }
    @Override
    void ItemsCall() { 
        System.out.println("Test");
    }
}