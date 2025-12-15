// Program: EscapeCave
// Written by: Kyle De Castro
// Program Description: This program runs a simple text based game with scenarios to select using a binary search tree 
// File name: EscapeCave.java
// File description: This file is the main javafx class
// Other files in this project: BinarySearchTree.java
// Challenges: Thinking of scenarios that branch out as we need to use a game that relies on search and using BST ADTs
// Time Spent: 5+ hours
//
//               Revision History
// Date:                   By:                  Action:
// ---------------------------------------------------
// 04/17/2024              KDC                  created

// test hello 123
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EscapeCave extends Application {
    private BinarySearchTree tree;
    private Label descriptionLabel;
    private TextField inputField;

@Override
public void start(Stage primaryStage) {
    tree = new BinarySearchTree();
    setupTree();
    //main scenario
     descriptionLabel = new Label("Upon waking up you find yourself in a dark cave and hear humming from the bars "
            + " of the cave that leads outside."
            + " You see two objects in front of you, a knife and a saw. Which one will you pick up?");
    inputField = new TextField();
    inputField.setOnAction(event -> processInput());

    VBox root = new VBox(descriptionLabel, inputField);
    Scene scene = new Scene(root, 1800,200);

    primaryStage.setScene(scene);
    primaryStage.setTitle("Escape Cave");//10/10 title
    primaryStage.show();
}

private void setupTree() {//scenarios for the game
    tree.insert("knife");
    tree.insert("knife.strangerock");
    tree.insert("knife.weirdhole");
    tree.insert("knife.weirdhole.rock");
    tree.insert("knife.weirdhole.lock");
    tree.insert("saw");
    tree.insert("saw.lock");
    tree.insert("saw.bars");
}
//variable to use to reset game
private boolean resetOptions = false;

private void processInput() {
    String userInput = inputField.getText().trim().toLowerCase();
    

    if (resetOptions) {
        //pseudo reset options to "knife" or "saw" again, but you can skip to whatever scenario
        //as long as you type the correct case on input field
        descriptionLabel.setText("Upon waking up you find yourself in a dark cave and hear humming from the bars "
                + " of the cave that leads outside."
                + " You see two objects in front of you, a knife and a saw. Which one will you pick up?");
        resetOptions = false;
    }
    //using search ADT to check if node is in tree
    switch (userInput) {
        case "knife":
            if (tree.search("knife")) {
                descriptionLabel.setText("You picked up a knife. Upon further inspection of the cave,"
                        + " you see two things, a strange rock with a key hole to the left and a weird hole to the right. What do you pick"
                        + " for your knife to interact with? (Type 'knife.strangerock' or 'knife.weirdhole')");
            }
            break;
            
        case "knife.strangerock":
            if (tree.search("knife.strangerock")) {
                descriptionLabel.setText("You approach the strange rock and use the knife on the key hole."
                        + " BOOM! Unfortunately you poke too deep and hit the wires which were for the electrocuted bars and it explodes as"
                        + " you went out with a bang. You died try again. Press enter to reset.");
                resetOptions = true;
            }
            break;
            
        case "knife.weirdhole":
            if (tree.search("knife.weirdhole")) {
                descriptionLabel.setText("You cautiously approach the weird hole and stick in your knife."
                        + " It fits perfectly and you notice the knife is magnetic as it pulls a key to"
                        + " its end. You now how two options to use the key on, the weird rock or the lock"
                        + " near the bars of the cave. (Type 'knife.weirdhole.rock' or 'knife.weirdhole.lock')");
            }
            break;
            
        case "knife.weirdhole.rock":
            if (tree.search("knife.weirdhole.rock")) {
                descriptionLabel.setText("You use the key on the weird rock. Huzzah! It fits with the keyhole"
                        + " that you see on it, the humming static that you hear from the bars are now gone"
                        + " and the lock falls off. Freedom! you win! Press enter if you want to play again.");
            resetOptions = true;
            }
            break;
            
        case "knife.weirdhole.lock":
            if (tree.search("knife.weirdhole.lock")) {
                descriptionLabel.setText("You want to use the key on the lock near the bars. As you get closer the humming"
                        + " gets louder, but you still want to use the key. ZAP! You graze the bars and they had electricity running"
                        + " through them. You burn to a crisp, very gory. You died try again. Press enter to reset.");
            resetOptions = true;
            }
            break;
        //dead ends    
        case "saw":
            if (tree.search("saw")) {
                descriptionLabel.setText("You picked up a saw. Upon further inspection of the cave, "
                        + "you see two things, the caves bars and a lock near the caves bars. What do you pick "
                        + "for your saw to interact with? (Type 'saw.lock' or 'saw.bars')");
            }
            break;
            
        case "saw.lock":
            if (tree.search("saw.lock")) {
                descriptionLabel.setText("You approach the lock near the bars, as you get closer the humming"
                        + " gets louder, but you still want to saw off the lock. ZAP! As you touch the bars they had electricity running"
                        + " through them as you burn to a crisp. Very gory. You died try again. Press enter to reset.");
            resetOptions = true;
            }
            break;
            
        case "saw.bars":
            if (tree.search("saw.bars")) {
                descriptionLabel.setText("You approach the lock near the bars, as you get closer the humming"
                        + " gets louder, but you still want to saw off the bars. ZAP! As you touch the bars they had electricity running"
                        + " through them as you burn to a crisp. Very gory. You died try again. Press enter to reset.");
            resetOptions = true;
            }
            break;
            //ran out of creativity at the saw part
        case "exit":
            System.exit(0);
            break;
        default:
        //no default as each case has its own scenario and options. No one fixed "error" message can be used    
    }
    inputField.clear();//reset field after every scenario
}

    public static void main(String[] args) {
        launch(args);
        
    }
}
