import Mennus.DegreeMgMenu;
import untils.MySqlConnect;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        DegreeMgMenu menu = new DegreeMgMenu();
        menu.load();
    }
}