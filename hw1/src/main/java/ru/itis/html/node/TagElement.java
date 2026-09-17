package ru.itis.html.node;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TagElement implements HtmlNode {
    protected String tag;
    protected String attributes = "";
    protected List<HtmlNode> children = new ArrayList<>();

    public TagElement(String tag) {
        this.tag = tag;
    }

    public void addAttribute(String name, String value) {
        attributes += " " + name + "=\"" + value + "\"";
    }

    public void addAttribute(String name) {
        attributes += " " + name;
    }

    public void add(HtmlNode child) {
        children.add(child);
    }

    public String getTag() {
        return tag;
    }

    @Override
    public String render() {
        if (children.isEmpty()) {
            return "<" + tag + attributes + "></" + tag + ">";
        }
        String content = children.parallelStream()
                .map(child -> child.render())
                .collect(Collectors.joining("\n"));
        content = "    " + content.replace("\n", "\n    ");
        return "<" + tag + attributes + ">\n" + content + "\n</" + tag + ">";
    }
}
