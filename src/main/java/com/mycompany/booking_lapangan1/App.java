package com.mycompany.booking_lapangan1;



import com.mycompany.booking_lapangan1.view.LapanganView;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {

    System.out.println("Creating GUI..."); // TEST LOG

    try { Thread.sleep(500); } catch (Exception ignored) {}

    SwingUtilities.invokeLater(() -> {
        System.out.println("GUI started"); // TEST LOG
        new LapanganView().setVisible(true);
    });
}

}


