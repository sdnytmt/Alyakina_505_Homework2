package ru.itis.html.node;

public class SingleTagElement extends TagElement {

    public SingleTagElement(String tag) {
        super(tag);
    }

    @Override
    public String render() {
        return "<" + tag + attributes + ">";
    }
}
