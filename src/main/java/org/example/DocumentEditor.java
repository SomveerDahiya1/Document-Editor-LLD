package org.example;

public class DocumentEditor {
    Document doc = new Document();
    Persistence DB = new SaveToDB();
    Persistence File = new SaveToFile();

    void addText(String element) {
      doc.addElement(new TextElement(element));
    }
    void addImage(String element) {
        doc.addElement(new ImageElement(element));
    }
    void  render() {
        System.out.println(doc.render());
    }
    void saveToDB() {
        //DB Queries
        DB.save();
        System.out.println("Saved to DB");
    }
    void saveToFile() {
        //File Handling
        File.save();
        System.out.println("Saved to File");
    }
}
