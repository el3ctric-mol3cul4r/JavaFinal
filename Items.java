/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

/** Items abstrasct class 
 * Author: Treyvon Pearson
 */
public class Items {
    private String name;
    private int wordLength;
    private int itemPuzzleLevel;
    public Items(String name, int wordLength) {
        this.name = name;
        this.wordLength = wordLength;
    /** return the item name
     * @return String - return the item name
     * 
     */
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