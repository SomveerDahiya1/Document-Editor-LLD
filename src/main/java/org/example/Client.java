package org.example;

public class Client {
    public static void main(String[] args) {
    DocumentEditor document=new DocumentEditor();
    document.addText("Hello Developers !");
    document.addText("What's up ?");
    document.addImage("software.jpg");

    document.render();
    document.saveToDB();//Business Logic
    }
}