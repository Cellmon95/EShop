public class MenuItem {

    /**The text that will explain the option**/
    private String label;
    private int inputChoice;
    private Runnable action;

    public int getInputChoice() {
        return inputChoice;
    }

    public String getLabel() {
        return label;
    }

    public Runnable getAction() {
        return action;
    }

    public MenuItem(String label, int inputChoice, Runnable action) {
        this.label = label;
        this.inputChoice = inputChoice;
        this.action = action;
    }
}
