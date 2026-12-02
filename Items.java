
/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/
/** Items class, Items are what you get after you complete a puzzle. The character length of each item is a digit of of escape password
 * Author: Treyvon Pearson
 */
import java.util.ArrayList;
public class Items {
    private String name;
    private int charLength;
    private int itemPuzzleLevel;
    public ArrayList<String> gottenItems;
    /** Items constructor. Item objects contain a name, charLengh, and item PuzzleLevel
     * @param name the name of the object
     * @param charLength the amount of characters to spell the item
     * @param itemPuzzleLevel  the level to achieve the item
     */
    public Items(String name, int charLength, int itemPuzzleLevel) {
        this.name = name;
        this.charLength = charLength;
        this.itemPuzzleLevel = itemPuzzleLevel;
    /**return the item name
     * @return String - return the item name
     */
    }
    public String getName() {
        return name; 
    }
    /** return the character length of a word
     * @return int - return the character length as a integer
     */
    public int getCharLength() {
        return charLength;
    }
    /** get the item puzzle level
     * @return  int - return the item puzzle level
     */
      public int getItemPuzzleLevel(int puzzleLevel) {
        return itemPuzzleLevel;
    }
     /** set the name of a item
     * @param the name of the items
     */
    public void SetName(String name) {
        this.name = name;
    }
    /** set the character length of an item
     * @param character length of an item 
     */
    public void setWordLength(int charLength) {
        this.charLength = charLength;
    }
    /**set the puzzle level
     * @param the puzzle level where you can retrieve the item
     */
    public void setPuzzleLevel(int itemPuzzleLevel) {
        this.itemPuzzleLevel = itemPuzzleLevel;
    }
    /**addGottenItems, add achieved items to the gottenItems ArrayList
     * @return void just adds items by their name to gottenItems ArrayList
     */
    public void addGottenItem(String name) {
        gottenItems.add(name);
    }
     /**set the puzzle level
     * @return the gotten items from the puzzles
     */
    public ArrayList<String> getGottenItems() {
        return gottenItems;
    }
}