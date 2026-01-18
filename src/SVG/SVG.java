package SVG;

import SVG.SVGElements.SVGElements;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Locale;

public class SVG {
    private final ArrayList<SVGElements> elements;
    private double width;
    private double height;
    // public final ArrayList<Fonts> usedFontNames;

    public SVG(){
        this.elements = new ArrayList<>();
        this.width = 100;
        this.height = 100;
        // this.usedFontNames = new ArrayList<>();
    }

    public SVG(double width, double height){
        this.elements = new ArrayList<>();
        this.width = width;
        this.height = height;
        // this.usedFontNames = new ArrayList<>();
    }

    public SVG(SVGElements svgElements, double width, double height){
        this(width, height);
        this.addElement(svgElements);
    }

    public SVG(SVGElements svgElements){
        this();
        this.addElement(svgElements);
    }

    public void write(String filename) {
        try {
            PrintWriter file = new PrintWriter(new FileOutputStream(filename));
            file.printf(Locale.US, "<svg xmlns=\"http://www.w3.org/2000/svg\" version=\"1.1\" width=\"%f\" height=\"%f\" viewBox=\"0 0 %f %f\">", this.width, this.height, this.width, this.height);

            // // Fonts
            // if(!usedFontNames.isEmpty()){
            //     System.out.println("New font");
            //     file.printf("<defs>\n<style>\n");
            //     for (Fonts fontName : this.usedFontNames){
            //         file.printf(fontName.getFontData().toString());
            //         file.printf("\n");
            //     }
            //     file.printf("</style></defs>\n");
            // }

            // Elements
            for (SVGElements elt : this.elements){
                file.printf(elt.toString());
                file.printf("\n");
            }
            file.printf("</svg>\n");
            file.close();
        } catch (FileNotFoundException e){
            return;
        }
    }

    public ArrayList<SVGElements> getElements() {
        return this.elements;
    }

    public ArrayList<SVGElements> getCopyElements(){
        return new ArrayList<>(this.elements);
    }

    public void addElement(SVGElements e){
        elements.add(e);
    }

    public void addElements(ArrayList<SVGElements> svgElements){
        elements.addAll(svgElements);
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    // public void addUsedFont(Fonts fontName){
    //     this.usedFontNames.add(fontName);
    // }

    // public void addUsedFonts(ArrayList<Fonts> fontNames){
    //     this.usedFontNames.addAll(fontNames);
    // }

    public void center(double newWidth, double newHeight){
        if(newWidth < this.width || newHeight < this.height){
            return; // TODO: error
        }
        double dx = (newWidth - width)/2;
        double dy = (newHeight - height)/2;

        this.moveTo(dx, dy);

        this.width = newWidth;
        this.height = newHeight;
    }

    public void moveTo(double dx, double dy){
        for(SVGElements elt: this.elements){
            elt.moveTo(dx, dy);
        }

        // Faut rezise le truc
    }

    public void scaleOf(double kx, double ky){
        for(SVGElements elt: this.elements){
            elt.scaleOf(kx, ky);
        }

        this.width *= kx;
        this.height *= ky;
        // TODO: Et y'a bcp de truc a resize qui sont ***** surtout le texte
    }

    // static public ArrayList<Fonts> joinFonts(ArrayList<Fonts> fonts1, ArrayList<Fonts> fonts2){
    //     ArrayList<Fonts> fontsOutput = fonts1;
    //     for(Fonts fontName : fonts2){
    //         if(!fontsOutput.contains(fontName)){
    //             fontsOutput.add(fontName);
    //         }
    //     }
    //     return fontsOutput;
    // }

    // public ArrayList<Fonts> getUsedFonts() {
    //     return usedFontNames;
    // }
}
