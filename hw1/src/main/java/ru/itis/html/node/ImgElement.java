package ru.itis.html.node;

public class ImgElement extends SingleTagElement {

    public ImgElement(String src, String alt, int width, int height) {
        super("img");
        addAttribute("src", src);
        addAttribute("alt", alt);
        addAttribute("width", String.valueOf(width));
        addAttribute("height", String.valueOf(height));
    }
}
