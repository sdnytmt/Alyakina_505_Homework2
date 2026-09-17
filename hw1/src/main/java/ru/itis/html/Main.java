package ru.itis.html;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        PageData data = new PageData();
        String html = new PageGenerator().generate(data);

        new HtmlFileWriter().write(html, "output.html");
        System.out.println("Страница записана в output.html");
    }
}
