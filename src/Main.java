import com.sun.source.doctree.TextTree;
import service.Impl.BoldText;
import service.Impl.Italic;
import service.Impl.PlainTextView;
import service.TextView;

public class Main {
    public static void main(String[] args) {
        TextView text = new PlainTextView("Hello World");
        text.render();
        System.out.println();

        TextView boldText = new BoldText(text);
        boldText.render();
        System.out.println();

        TextView newText = new BoldText(new Italic(new BoldText(new Italic(text))));
        newText.render();
        System.out.println();
    }
}