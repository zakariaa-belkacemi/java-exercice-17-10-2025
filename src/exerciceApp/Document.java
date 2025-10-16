package exerciceApp;
import java.lang.Comparable;
public abstract class Document implements Cloneable ,Comparable<Document> {
    protected String contenu = new String();
    public Document duplique(){
        return null;
    }
    public int compareTo(Document o){
        return 0;
    }
    public void remplit( String informations){}
    public abstract void imprime();
    public abstract void affiche();
}
