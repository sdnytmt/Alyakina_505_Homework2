package ru.itis.html.node;

public class InlineElement extends TagElement {

    public InlineElement(String tag) {
        super(tag);
    }

    public InlineElement(String tag, String text) {
        super(tag);
        add(new TextElement(text));
    }

    @Override
    public String render() {
        String content = "";
        for (HtmlNode child : children) {
            content += child.render();
        }
        return "<" + tag + attributes + ">" + content + "</" + tag + ">";
    }
}
