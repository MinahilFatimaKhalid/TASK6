public class Plot {
    String id;
    PlotType type;
    ShapeType shapeType;
    double[] dims;
    double area;                     
    long basePrice;
    boolean available;

    Plot(String id, PlotType type, ShapeType shapeType, double[] dims) {
        this.id = id;
        this.type = type;
        this.shapeType = shapeType;
        this.dims = dims;
        computeArea();
        computeBasePrice();
        this.available = true;
    }

    

    }
enum PlotType {
    RES_5_MARLA, RES_10_MARLA, RES_1_KANAL, COMM_SHOP, COMM_OFFICE, PARKING
}

}
