import java.util.ArrayList;
import java.util.List;

public class HtmlExportVisitor implements DocumentVisitor {
    private final List<String> blocks = new ArrayList<>();

    public void visit(Paragraph paragraph) {
        blocks.add("<p>" + paragraph.getText() + "</p>");
    }

    public void visit(Heading heading) {
        int n = heading.getLevel();
        blocks.add("<h" + n +">" + heading.getText() + "</h"+n+">");
    }

    public void visit(Image image) {
        String url = image.getUrl();
        String alttext = image.getAltText();
        blocks.add("<img src=\"" + url + "\" alt=\"" + alttext +"\">");
    }

    public void visit(BulletList list) {
        String html= "<ul>" + "\n";
        for (String item : list.getItems()) {
            String line = "  <li>" + item + "</li>"+"\n";
            html += line;
        }
        html += "</ul>";
        blocks.add(html);
    }

    public String export(Document document) {
        blocks.clear();
        document.accept(this);
        return getResult();
    }

    public String getResult() {
        return String.join("\n", blocks);
    }
}