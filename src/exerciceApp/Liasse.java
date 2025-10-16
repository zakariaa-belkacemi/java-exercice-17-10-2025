package exerciceApp;
import java.util.Set;
import java.util.TreeSet;
public class Liasse {
    private Set <Document> documents = new TreeSet<Document>();

    public void getDocuments() {
        for (Document doc : documents) {
            System.out.println(doc);
        }
    }
    
}
