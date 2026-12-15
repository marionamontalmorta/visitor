import java.util.ArrayList;
import java.util.List;

public class MarkdownExportVisitor implements DocumentVisitor {
    private final List<String> blocks = new ArrayList<>();

    public void visit(Paragraph paragraph) {
        blocks.add(paragraph.getText());
    }

    public void visit(Heading heading) {
        int n = heading.getLevel();
        blocks.add("#".repeat(n) + " " + heading.getText());
    }

    public void visit(Image image) {
        String url = image.getUrl();
        String alttext = image.getAltText();
        blocks.add("![" + alttext + "](" + url + ")");
    }

    public void visit(BulletList list) {
        List<String> lines = new ArrayList<>();
        for (String item : list.getItems()) {
            lines.add("- " + item);
        }
        if (!lines.isEmpty()) {
            blocks.add(String.join("\n", lines));
        }
    }

    public String export(Document document) {
        blocks.clear();
        document.accept(this);
        return getResult();
    }

    public String getResult() {
        return String.join("\n\n", blocks);
    }
}