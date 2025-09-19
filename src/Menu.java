import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

    public static boolean runMenu(Scanner scanner, String startDesc, boolean mainMenu, ArrayList<MenuItem> options){
        System.out.println(startDesc);
        for (MenuItem option : options){
            System.out.println(option.getLabel());
        }
        if (!mainMenu){
            System.out.println("0. tillbaka");
        }
        else {
            System.out.println("0. avsluta");
        }
        int inputChoice = 0;

        try{
            inputChoice = scanner.nextInt();
            scanner.nextLine();
        }
        catch (InputMismatchException ex){
            System.out.println("Felaktig input");
            return true;
        }

        if (inputChoice > 0 && inputChoice <= options.size()) {
           MenuItem menuItem = getMenuItem(options, inputChoice);
           if (menuItem != null){
               menuItem.getAction().run();
           }
           else {
               System.out.println("Felaktig input");
           }
        } else return inputChoice != 0; //if input is 0 return false

        return true;
    }
    /**Get Menu item on choice input**/
    private static MenuItem getMenuItem(ArrayList<MenuItem> menuItems, int choiceInput){
        for (MenuItem menuItem : menuItems){
            if (menuItem.getInputChoice() == choiceInput){
                return menuItem;
            }
        }
        return null;
    }
}
