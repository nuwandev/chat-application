/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import view.MainWindow;

/**
 *
 * @author TN_Master
 */
public class MessageController {

    public static void saveMessage(String name, String message) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/storange/chat.txt", true))) {
            bw.write(name + " : " + message);
            bw.newLine();
        } catch (IOException ex) {
            Logger.getLogger(MessageController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void reloadChatPreview() {
        try {
            Path filePath = Path.of("src/storange/chat.txt");
            String content = Files.readString(filePath);

            MainWindow.getMemeberListRef().forEach(member -> {
                String personalizedContent = content.replaceAll(member.getName(), "Me");
                member.getChatBoxWindow().getMessagePreviewRef().setText(personalizedContent);
                return true;
            });
        } catch (IOException e) {
            System.err.println("Failed to read file: " + e.getMessage());
        }
    }

    public static void resetStorage() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/storange/chat.txt"))) {
            bw.write("");
        } catch (IOException ex) {
            Logger.getLogger(MessageController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
