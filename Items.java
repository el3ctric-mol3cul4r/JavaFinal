/** Items abstrasct class 
 * 
 */
abstract class Items {
    abstract void ItemsCall();
    private String name;
    private int wordLength;
    private int itemPuzzleLevel;
    public Items(String name, int wordLength) {
        this.name = name;
        this.wordLength = wordLength;
    }
    public String getName() {
        return name; 
    }
    public int getWordLength() {
        return wordLength;
    }
      public int getItemPuzzleLevel(int puzzleLevel) {
        return itemPuzzleLevel;
    }
    public void SetName(String name) {

        this.name = name;
    }
    public void setWordLength(int wordLength) {
        this.wordLength = wordLength;
    }
    public void setPuzzleLEvel(int itemPuzzleLevel) {
        this.itemPuzzleLevel = itemPuzzleLevel;
    }

}