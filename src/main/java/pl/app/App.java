package pl.app;
import pl.vistas.MenuPrincipal;
public class App {

    public static void main(String[] args) {
        
    try {
        MenuPrincipal menu = new MenuPrincipal(); 
        menu.setLocationRelativeTo(null); 
        menu.setVisible(true); 

    } catch (Exception e) {
        System.out.println("ERROR: " + e.getMessage());
    }
  }
}