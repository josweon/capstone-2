package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionFileManager {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public static void saveOrderToReceipt(String orderDetails){
        LocalDateTime now = LocalDateTime.now();
        String formattedDate = now.format(formatter);

        String filePath = String.format("src/main/resources/%s.txt", formattedDate);

        try {
            BufferedWriter bufWritter = new BufferedWriter(new FileWriter(filePath));
            String receipt = orderDetails;
            bufWritter.write(receipt);

            bufWritter.close();

        } catch (IOException ioe) {
            System.out.println("Invalid input: " + ioe.getMessage());
        }
    }
}
