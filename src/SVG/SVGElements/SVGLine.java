package SVG.SVGElements;

import java.util.Locale;

public class SVGLine implements SVGElements {
    double x1, x2, y1, y2;
    public SVGLine(double x1, double y1, double x2, double y2){
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    @Override
    public String toString(){
        return String.format(Locale.US, "<line x1=\"%f\" y1=\"%f\" x2=\"%f\" y2=\"%f\" stroke=\"black\" />", this.x1, this.y1, this.x2, this.y2);
    }

    @Override
    public void moveTo(double dx, double dy) {
        this.x1 += dx;
        this.x2 += dx;
        this.y1 += dy;
        this.y2 += dy;
    }

    @Override
    public void scaleOf(double kx, double ky) {
        this.x1 *= kx;
        this.y1 *= ky;
        this.x2 *= kx;
        this.y2 *= ky;
    }
}
