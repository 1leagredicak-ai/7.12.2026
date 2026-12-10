package model;

import java.time.LocalDateTime;

public class vrijeme {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Dan: " +dt.getDayOfMonth());
        System.out.println("Mjesec: " +dt.getMonth());
        System.out.println("Sat: " + dt.getHour());
        System.out.println("Trenutno vrijeme: " +dt);
        System.out.println("Godina: " +dt.getYear());
        System.out.println("Broj mjeseci: "+dt.getMonthValue());
        System.out.println("Dan u tjednu: "+dt.getDayOfWeek());

    }
}
