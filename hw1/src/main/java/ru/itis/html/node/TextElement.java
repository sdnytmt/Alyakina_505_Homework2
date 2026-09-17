package ru.itis.html.node;

public class TextElement implements HtmlNode {
    private String text;

    public TextElement(String text) {
        this.text = text;
    }

    @Override
    public String render() {
        return text;
    }
}
