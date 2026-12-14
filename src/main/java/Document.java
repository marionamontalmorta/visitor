import java.util.ArrayList;
import java.util.List;

public class Document {
    private final List<DocumentElement> elements = new ArrayList<>();

    public void add(DocumentElement element) {
        elements.add(element);
    }

    public List<DocumentElement> getElements() {
        return List.copyOf(elements);
    }

    public void accept(DocumentVisitor visitor) {
        for (DocumentElement element : elements) {
            element.accept(visitor);
        }
    }
}