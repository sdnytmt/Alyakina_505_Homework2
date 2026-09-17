package ru.itis.html;

import ru.itis.html.node.HtmlNode;
import ru.itis.html.node.ImgElement;
import ru.itis.html.node.InlineElement;
import ru.itis.html.node.SingleTagElement;
import ru.itis.html.node.TagElement;
import ru.itis.html.node.TextElement;

import java.util.ArrayList;
import java.util.List;

public class PageData {

    @WebComponent(tag = "title")
    private String title = "крутая кафей";

    @WebComponent(tag = "header")
    private List<HtmlNode> header = new ArrayList<>();

    @WebComponent(tag = "main")
    private List<HtmlNode> main = new ArrayList<>();

    @WebComponent(tag = "footer", id = "contacts")
    private List<HtmlNode> footer = new ArrayList<>();

    public PageData() {
        fillHeader();
        fillMain();
        fillFooter();
    }

    private void fillHeader() {
        TagElement logo = new TagElement("a");
        logo.addAttribute("href", "index.html");
        logo.add(new ImgElement("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSzRxIKecOAMlOlvS1GZQ5tmK_uu-1zRSy7fmg1Itf_lTpjv89MOQT-1rU&s=10", "лого", 120, 40));
        header.add(logo);

        InlineElement city = new InlineElement("p");
        city.add(new TextElement("мы тип в "));
        city.add(new InlineElement("strong", "Казани"));
        header.add(city);

        InlineElement phone = new InlineElement("p");
        phone.add(new TextElement("телефон: "));
        phone.add(link("tel:+88005553535", "8 (800) 555-35-35"));
        header.add(phone);

        header.add(link("#login", "войти"));

        TagElement menu = new TagElement("ul");
        menu.add(menuItem("#promo", "акции"));
        menu.add(menuItem("#coffee", "кофе"));
        menu.add(menuItem("#contacts", "вконтакты"));
        TagElement nav = new TagElement("nav");
        nav.add(menu);
        header.add(nav);
    }

    private void fillMain() {
        main.add(new InlineElement("h1", "крутая кафейня"));

        TagElement promo = new TagElement("section");
        promo.addAttribute("id", "promo");
        promo.add(new InlineElement("h2", "акции"));
        promo.add(article(new ImgElement("img/koi.jpeg", "купачино акция", 300, 150),
                "два капучино по цене четырех", "каждый день с 8.01.59 до 23.59"));
        promo.add(article(new ImgElement("img/cat.jpeg", "кет", 300, 150),
                "завтрак за 4 киндер пингви", "возьмите кофе и круассан за 4 киндер пингви вместо 10 рублей"));
        main.add(promo);

        TagElement coffee = new TagElement("section");
        coffee.addAttribute("id", "coffee");
        coffee.add(new InlineElement("h2", "кофе"));
        TagElement capu = article(new ImgElement("img/capu.jpeg", "балерина капучина", 200, 200),
                "балерина капучина", "розовенькая");
        capu.add(new InlineElement("p", "2 киндер пингви"));
        coffee.add(capu);
        TagElement cap = article(new ImgElement("img/cap.jpeg", "капучина ассасина", 200, 200),
                "капучина ассасина", "черненький");
        cap.add(new InlineElement("p", "5 квартир в дербышках"));
        coffee.add(cap);
        main.add(coffee);

        TagElement order = new TagElement("section");
        order.add(new InlineElement("h2", "как сделать заказ"));
        TagElement steps = new TagElement("ol");
        steps.add(new InlineElement("li", "ознакомьтесь с меню"));
        steps.add(new InlineElement("li", "приходите ногами"));
        steps.add(new InlineElement("li", "скажите свой юз и мы вам баллы начислим тип"));
        order.add(steps);
        main.add(order);

        TagElement login = new TagElement("section");
        login.addAttribute("id", "login");
        login.add(new InlineElement("h2", "вход"));

        TagElement form = new TagElement("form");
        form.addAttribute("action", "#");
        form.addAttribute("method", "post");

        InlineElement loginLabel = new InlineElement("label", "логин");
        loginLabel.addAttribute("for", "login-name");
        SingleTagElement loginInput = new SingleTagElement("input");
        loginInput.addAttribute("type", "text");
        loginInput.addAttribute("id", "login-name");
        loginInput.addAttribute("name", "login");
        loginInput.addAttribute("required");
        TagElement loginRow = new TagElement("p");
        loginRow.add(loginLabel);
        loginRow.add(loginInput);
        form.add(loginRow);

        InlineElement passwordLabel = new InlineElement("label", "пароль");
        passwordLabel.addAttribute("for", "login-password");
        SingleTagElement passwordInput = new SingleTagElement("input");
        passwordInput.addAttribute("type", "password");
        passwordInput.addAttribute("id", "login-password");
        passwordInput.addAttribute("name", "password");
        passwordInput.addAttribute("required");
        TagElement passwordRow = new TagElement("p");
        passwordRow.add(passwordLabel);
        passwordRow.add(passwordInput);
        form.add(passwordRow);

        SingleTagElement submit = new SingleTagElement("input");
        submit.addAttribute("type", "submit");
        submit.addAttribute("value", "войти");
        TagElement submitRow = new TagElement("p");
        submitRow.add(submit);
        form.add(submitRow);

        login.add(form);
        main.add(login);
    }

    private void fillFooter() {
        footer.add(new InlineElement("h2", "вконтакты"));

        TagElement contacts = new TagElement("ul");
        contacts.add(new InlineElement("li", "дрес: дома"));
        InlineElement phone = new InlineElement("li");
        phone.add(new TextElement("елефон: "));
        phone.add(link("tel:+88005553535", "8 (800) 555-35-35"));
        contacts.add(phone);
        contacts.add(new InlineElement("li", "очта: крутая@почта.ру"));
        footer.add(contacts);

        footer.add(new InlineElement("p", "работаем по средам с 22:00 до 23:00"));
    }

    private InlineElement link(String href, String text) {
        InlineElement link = new InlineElement("a", text);
        link.addAttribute("href", href);
        return link;
    }

    private InlineElement menuItem(String href, String text) {
        InlineElement item = new InlineElement("li");
        item.add(link(href, text));
        return item;
    }

    private TagElement article(ImgElement img, String name, String text) {
        TagElement article = new TagElement("article");
        article.add(img);
        article.add(new InlineElement("h3", name));
        article.add(new InlineElement("p", text));
        return article;
    }
}
