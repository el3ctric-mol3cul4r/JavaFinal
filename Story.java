/* Academic Pledge
Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. Charlie Sanchez, Treyvon Pearson, Alex Frieders, Alex Kaulfuss
12/1/26
*/

public class Story {
    // --- Intro & First Room ---
    public void printIntro() {
        System.out.println("Welcome. You push through heavy metal doors as tall as the sky.");
        System.out.println("This mansion is the size of a small country. It might take a while to get through it.");
        System.out.println("You walk into the first room you see, and on the wall, there is a giant electronic number board.");
    }

    public void printFirstRoomWin() {
        System.out.println("Congratulations! You’ve completed the first mission.");
        System.out.println("An eerie wind blows and bananas fall from the tall ceilings. Wind inside? Bananas falling from the sky? This place is weird.");
        System.out.println("You exit the room, and try to open the heavy metal doors again. They’re locked. And padlocked. Padlocked. From inside the house….");
        System.out.println("A deep maniacal laugh echoes from the empty hall. You hear a scream. Your best friend…");
        System.out.println("You want to run, and, honestly, you’d leave them behind if you could, but the doors require a five digit code.");
        System.out.println("The deep voice echoes. “Find the code, and the best friend lives.” Holy crap. “Each item you receive will give you a number to the code.”");
        System.out.println("What number are bananas? This sh** is bananas. B-A-N-A-N-A-S.");
    }

    // --- Hangman Room ---
    public void printHangmanPrompt() {
        System.out.println("You run up the winding stairs to a terrifying room. It looks like people have died here.");
        System.out.println("There’s a gallows in the center of the room covered in blood. Oh my god. This is hangman.");
        System.out.println("Quickly, guess your first letter.");
    }

    public void printHangmanWin() {
        System.out.println("Congratulations. You won. It doesn’t feel like it though.");
        System.out.println("You’ve just been told that your best friend is dismembered! The voice cackles. “I didn’t really hurt them. Not this time.”");
        System.out.println("A Gun drops from the sky. You wish you could shoot the disembodied voice.");
    }

    // --- LogicGrid Room ---
    public void printLogicGridRoom() {
        System.out.println("You sprint to the next room. It looks like a giant board with a bite taken out.");
        System.out.println("“Test your logic by assigning the correct people to each color and pet.”");
    }

    public void printLogicGridWin() {
        System.out.println("Congratulations. You're not as stupid as one would think of someone who walked into an abandoned mansion.");
        System.out.println("A Knife drops from the sky. Have you figured out how each one is a number yet? I’ll give you another hint… this is a text based game.");
    }

    // --- Math ---
    public void printMathRoom() {
        System.out.println("Onto the next room. This looks like an English major's nightmares. Math.");
        System.out.println("Those were amateur! Want some more? Just kidding… we need to get you to your best friend as soon as possible.");
        System.out.println("A machete falls into your hands.");
    }

    // --- Troll Riddle Room ---
    public void printTrollRiddle() {
        System.out.println("You come to giant doors that seem impossibly big for being indoors. They’re moss covered and wooden.");
        System.out.println("You pull it open and almost step through before you look down. You would’ve fallen to your death.");
        System.out.println("Three hideous trolls named Treyvon, Charlie, and Alexander walk towards you… midair, humming their evil troll song.");
        System.out.println("The voice speaks. “This is your last challenge. Knights only tell the truth and Knaves only lie. Find out which is which.”");
        System.out.println("Treyvon: Only one of us is a knave.");
        System.out.println("Charlie: No, only one of us is a knight.");
        System.out.println("Alexander: We are all knaves.");
    }

    public void printTrollWin() {
        System.out.println("Congratulations. You’ve outsmarted the voice. A bone falls in front of you and clatters.");
        System.out.println("Your best friends!? No, just your final item. Do you know the code? You run to the door. Bananas, Gun, Knife, Machete, Bone.");
    }

    // --- Final Endings ---
    public void printFirstTryWarning() {
        System.out.println("Incorrect. One more shot. Look at the words.");
    }

    public void printEnding(boolean success, int attempt) {
        if (success && attempt == 1) {
            System.out.println("Correct! Good deduction skills. The doors unlock, and your best friend is on the other side.");
            System.out.println("You run to them and hug them, and a chest falls from an upper window. …It’s filled with cash.");
        } else if (success && attempt == 2) {
            System.out.println("Finally, correct. The doors unlock, and your best friend is on the other side.");
            System.out.println("You run to them and hug them.");
        } else {
            System.out.println("Wrong. Boom! The doors unlock, but you sink to the ground. Your best friend is dead.");
        }
    }
}