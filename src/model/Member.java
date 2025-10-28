/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import view.ChatWindow;

/**
 *
 * @author TN_Master
 */
public class Member {

    private final String name;
    private final ChatWindow chatBoxWindow;

    public Member(String name, ChatWindow chatbox) {
        this.name = name;
        this.chatBoxWindow = chatbox;
    }

    public String getName() {
        return this.name;
    }
    
    public ChatWindow getChatBoxWindow() {
        return this.chatBoxWindow;
    }
}
