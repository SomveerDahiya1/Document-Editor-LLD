package org.example;
import java.util.ArrayList;
import java.util.List;

public class Document extends DocumentElements {
    private List <DocumentElements> Elements = new ArrayList<DocumentElements>();
    private String result="" ;

    @Override
    String render() {
     for(DocumentElements element:Elements) {
         result+=element.render(); //String Appending
     }
        return result ;
    }
    void  addElement(DocumentElements e) {
        Elements.add(e);
    }
}
