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
public class MemberList {

    Node head;
    int size = 0;

    private class Node {

        Member member;
        Node next;

        public Node(Member member) {
            this.member = member;
        }
    }

    public boolean addMember(String name) {
        System.out.println("New Member Added!");
        if (head == null) {
            head = new Node(new Member(name, new ChatWindow(name, size)));
            size++;
            return true;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(new Member(name, new ChatWindow(name, size)));
            size++;
            return true;
        }
    }

    @FunctionalInterface
    public interface Action {

        boolean accept(Member member);
    }

    public void forEach(Action action) {
        Node current = head;
        while (current != null) {
            boolean shouldContinue = action.accept(current.member);
            if (!shouldContinue) {
                break;
            }
            current = current.next;
        }
    }

    public int indexOf(String name) {
        Node current = head;
        int count = 0;
        while (current != null) {
            if (current.member.getName().equals(name)) {
                return count;
            }
            count++;
            current = current.next;
        }
        return -1;
    }

    public boolean contains(String name) {
        Node current = head;
        while (current != null) {
            if (current.member.getName().equals(name)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
