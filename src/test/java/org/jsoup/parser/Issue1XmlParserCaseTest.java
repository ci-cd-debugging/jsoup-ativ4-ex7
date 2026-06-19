package org.jsoup.parser;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class Issue1XmlParserCaseTest {

    @Test
    public void testMixedCaseClosingTag1() {
        Parser parser = Parser.xmlParser().settings(ParseSettings.htmlDefault);
        Document document = Jsoup.parse("<div>test</DIV><p></p>", "", parser);
        assertEquals("<div>\n test\n</div>\n<p></p>", document.toString());
    }

    @Test
    public void testMixedCaseClosingTag2() {
        Parser parser = Parser.xmlParser().settings(ParseSettings.htmlDefault);
        Document document = Jsoup.parse("<DIV>test</div><p></p>", "", parser);
        assertEquals("<div>\n test\n</div>\n<p></p>", document.toString());
    }
}
