
package com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.util;
import java.time.LocalDateTime;

public class Logger {
    public static void log(String message) {
        System.out.println(LocalDateTime.now() + " - " + message);
    }
}