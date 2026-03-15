package org.example;

public class Main {
    public static void main(String[] args) {
        Widget searchBar = new Widget("Search Bar", 5);
        Widget chatBox = new Widget("Chat Box", 8);
        Widget banner = new Widget("Banner", 3);

        Page myPage = new Page(PageFormat.DESKTOP);
        myPage.addWidget(searchBar);
        myPage.addWidget(chatBox);
        myPage.addWidget(banner);

        System.out.println("Page format: " + myPage.getFormat());
        System.out.println("Page rank: " + myPage.calculateRank());
    }
}
