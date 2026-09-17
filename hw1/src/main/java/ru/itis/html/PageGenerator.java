package ru.itis.html;

import ru.itis.html.node.HtmlNode;
import ru.itis.html.node.InlineElement;
import ru.itis.html.node.SingleTagElement;
import ru.itis.html.node.TagElement;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class PageGenerator {

    public String generate(Object data) {
        TagElement head = new TagElement("head");

        SingleTagElement charset = new SingleTagElement("meta");
        charset.addAttribute("charset", "UTF-8");
        head.add(charset);

        SingleTagElement viewport = new SingleTagElement("meta");
        viewport.addAttribute("name", "viewport");
        viewport.addAttribute("content", "width=device-width, initial-scale=1.0");
        head.add(viewport);

        TagElement body = new TagElement("body");

        List<TagElement> elements = buildElements(data);
        for (TagElement element : elements) {
            if (element.getTag().equals("title")) {
                head.add(element);
            } else {
                body.add(element);
            }
        }

        String html = "<!DOCTYPE html>\n";
        html += "<html lang=\"ru\">\n";
        html += head.render() + "\n";
        html += body.render() + "\n";
        html += "</html>\n";
        return html;
    }

    public List<TagElement> buildElements(Object data) {
        List<TagElement> elements = new ArrayList<>();
        Field[] fields = data.getClass().getDeclaredFields();
        for (Field field : fields) {
            if (!field.isAnnotationPresent(WebComponent.class)) {
                continue;
            }
            WebComponent component = field.getAnnotation(WebComponent.class);

            Object value;
            try {
                field.setAccessible(true);
                value = field.get(data);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }

            TagElement element;
            if (value instanceof String) {
                element = new InlineElement(component.tag(), (String) value);
            } else {
                element = new TagElement(component.tag());
                List<HtmlNode> children = (List<HtmlNode>) value;
                for (HtmlNode child : children) {
                    element.add(child);
                }
            }

            if (!component.cssClass().isEmpty()) {
                element.addAttribute("class", component.cssClass());
            }
            if (!component.id().isEmpty()) {
                element.addAttribute("id", component.id());
            }
            elements.add(element);
        }
        return elements;
    }
}
