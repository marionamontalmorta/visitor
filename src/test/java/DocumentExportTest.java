import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentExportTest {

    private static final String EXPECTED_HTML =
            "<h1>Design Patterns</h1>\n"
                    + "<p>Design patterns provide reusable solutions.</p>\n"
                    + "<h2>Available patterns</h2>\n"
                    + "<ul>\n"
                    + "  <li>Observer</li>\n"
                    + "  <li>Visitor</li>\n"
                    + "  <li>Strategy</li>\n"
                    + "</ul>\n"
                    + "<img src=\"diagram.png\" alt=\"Class diagram\">";

    private static final String EXPECTED_MARKDOWN =
            "# Design Patterns\n"
                    + "\n"
                    + "Design patterns provide reusable solutions.\n"
                    + "\n"
                    + "## Available patterns\n"
                    + "\n"
                    + "- Observer\n"
                    + "- Visitor\n"
                    + "- Strategy\n"
                    + "\n"
                    + "![Class diagram](diagram.png)";


    private static Document documentWith(DocumentElement element) {
        Document document = new Document();
        document.add(element);
        return document;
    }

    private static Document sampleDocument() {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Image("diagram.png", "Class diagram"));
        return document;
    }

    private static String html(Document document) {
        return new HtmlExportVisitor().export(document);
    }

    private static String markdown(Document document) {
        return new MarkdownExportVisitor().export(document);
    }


    @Test
    void headingLevel1() {
        Document document = documentWith(new Heading("Title", 1));
        assertEquals("<h1>Title</h1>", html(document));
        assertEquals("# Title", markdown(document));
    }

    @Test
    void headingLevel6() {
        Document document = documentWith(new Heading("Small", 6));
        assertEquals("<h6>Small</h6>", html(document));
        assertEquals("###### Small", markdown(document));
    }

    @Test
    void paragraph() {
        Document document = documentWith(new Paragraph("Hello world."));
        assertEquals("<p>Hello world.</p>", html(document));
        assertEquals("Hello world.", markdown(document));
    }

    @Test
    void imageUrlAndAltInCorrectPositions() {
        Document document = documentWith(new Image("photo.jpg", "A photo"));
        assertEquals("<img src=\"photo.jpg\" alt=\"A photo\">", html(document));
        assertEquals("![A photo](photo.jpg)", markdown(document));
    }

    @Test
    void bulletListWithMultipleItems() {
        Document document = documentWith(new BulletList(List.of("One", "Two", "Three")));
        assertEquals("<ul>\n  <li>One</li>\n  <li>Two</li>\n  <li>Three</li>\n</ul>", html(document));
        assertEquals("- One\n- Two\n- Three", markdown(document));
    }

    @Test
    void emptyBulletList() {
        Document document = documentWith(new BulletList(List.of()));
        assertEquals("<ul>\n</ul>", html(document));
        assertEquals("", markdown(document));
    }

    @Test
    void emptyBulletListIsOmittedBetweenMarkdownBlocks() {
        Document document = new Document();
        document.add(new Paragraph("Before"));
        document.add(new BulletList(List.of()));
        document.add(new Paragraph("After"));
        assertEquals("Before\n\nAfter", markdown(document));
    }


    @Test
    void completeDocumentHtml() {
        assertEquals(EXPECTED_HTML, html(sampleDocument()));
    }

    @Test
    void completeDocumentMarkdown() {
        assertEquals(EXPECTED_MARKDOWN, markdown(sampleDocument()));
    }

    @Test
    void emptyDocumentExportsEmptyString() {
        Document document = new Document();
        assertEquals("", html(document));
        assertEquals("", markdown(document));
    }

    @Test
    void repeatedHtmlExportsWithSameVisitorAreIdentical() {
        Document document = sampleDocument();
        HtmlExportVisitor exporter = new HtmlExportVisitor();
        String first = exporter.export(document);
        String second = exporter.export(document);
        assertEquals(EXPECTED_HTML, first);
        assertEquals(first, second);
    }

    @Test
    void repeatedMarkdownExportsWithSameVisitorAreIdentical() {
        Document document = sampleDocument();
        MarkdownExportVisitor exporter = new MarkdownExportVisitor();
        String first = exporter.export(document);
        String second = exporter.export(document);
        assertEquals(EXPECTED_MARKDOWN, first);
        assertEquals(first, second);
    }

    @Test
    void exportsDoNotModifyTheDocument() {
        Document document = sampleDocument();
        HtmlExportVisitor htmlExporter = new HtmlExportVisitor();
        MarkdownExportVisitor markdownExporter = new MarkdownExportVisitor();

        String html1 = htmlExporter.export(document);
        String md = markdownExporter.export(document);
        String html2 = htmlExporter.export(document);

        assertEquals(EXPECTED_HTML, html1);
        assertEquals(EXPECTED_MARKDOWN, md);
        assertEquals(html1, html2);
    }
}
