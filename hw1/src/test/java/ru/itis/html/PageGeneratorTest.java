package ru.itis.html;

import org.junit.jupiter.api.Test;
import ru.itis.html.node.HtmlNode;
import ru.itis.html.node.InlineElement;
import ru.itis.html.node.TagElement;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PageGeneratorTest {

    static class TestData {
        @WebComponent(tag = "h1", cssClass = "title")
        private String heading = "заголовок";

        @WebComponent(tag = "ul", id = "menu")
        private List<HtmlNode> items = List.of(new InlineElement("li", "пункт"));

        private String other = "без аннотации";
    }

    static class EmptyData {
        @WebComponent(tag = "ul")
        private List<HtmlNode> items = new ArrayList<>();
    }

    @Test
    void testRenderTag() {
        InlineElement p = new InlineElement("p", "привет");
        assertEquals("<p>привет</p>", p.render());
    }

    @Test
    void testReflection() {
        PageGenerator generator = new PageGenerator();
        List<TagElement> elements = generator.buildElements(new TestData());
        assertEquals(2, elements.size());
        assertEquals("<h1 class=\"title\">заголовок</h1>", elements.get(0).render());
        assertEquals("<ul id=\"menu\">\n    <li>пункт</li>\n</ul>", elements.get(1).render());
    }

    @Test
    void testEmptyList() {
        PageGenerator generator = new PageGenerator();
        List<TagElement> elements = generator.buildElements(new EmptyData());
        assertEquals("<ul></ul>", elements.get(0).render());
    }
}
