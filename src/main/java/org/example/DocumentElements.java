package org.example;

public abstract class DocumentElements {
   abstract String render() ;
}
 class TextElement extends DocumentElements {
    private String text;
    public TextElement(String text) {
        this.text = text;
    }
    @Override  //Overriding
    String render() {
        return text+" " ;
    }
}
class ImageElement extends DocumentElements {
    private String imagePath;
    public ImageElement(String imagePath) {
        this.imagePath = imagePath;
    }
    @Override  //Overriding
    String render() {
        return "\n" + "Image: " + imagePath  ;
    }
}

class NewElement extends DocumentElements { //New Feature
    @Override
    String render() {
        return "\n" + "New Element";
    }
}