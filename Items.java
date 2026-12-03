
/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/
/** Items class, Items are what you get after you complete a puzzle. The character length of each item is a digit of of escape password
 * Author: Treyvon Pearson
 */
public class Items {
    private String name;
    private int itemPuzzleLevel;
    /** Items constructor. Item objects contain a name, and item PuzzleLevel
     * @param name the name of the object
     * @param itemPuzzleLevel  the level to achieve the item
     */
    public Items(String name, int itemPuzzleLevel) {
        this.name = name;
        this.itemPuzzleLevel = itemPuzzleLevel;
    }
    /**return the item name
     * @return String - return the item name
     */
    public String getName() {
        return name; 
    }
    /** return the character length of a word
     * @return int - return the character length as a integer
     */
    public int getCharLength() {
        return name.length();
    }
    /** get the item puzzle level
     * @return  int - return the item puzzle level
     */
      public int getItemPuzzleLevel() {
        return itemPuzzleLevel;
    }
     /** set the name of a item
     * @param name the new name of the item
     */
    public void setName(String name) {
        this.name = name;
    }
    /**Sets the puzzle level
     * @param itemPuzzleLevel the level where you can retrieve the item
     */
    public void setPuzzleLevel(int itemPuzzleLevel) {
        this.itemPuzzleLevel = itemPuzzleLevel;
    }
}

