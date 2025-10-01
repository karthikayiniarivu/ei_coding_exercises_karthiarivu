import biryani.*;

public class BiryaniFactory {

    public static Biryani createBiryani(String type) {
        switch(type.toLowerCase()) {
            case "chicken": return new ChickenBiryani();
            case "veg": return new VegBiryani();
            case "mutton": return new MuttonBiryani();
            default: throw new IllegalArgumentException("Unknown Biryani type: " + type);
        }
    }
}