public class Paragraph implements DocumentElement{
    private final String text;

    public Paragraph(String text) {
        this.text = text;
    }

    public String getText() { return text; }
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }

}