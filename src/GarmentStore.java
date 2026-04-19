public class GarmentStore {

    private Top top;
    private Pants pants;
    private Shoes shoes;

    public GarmentStore(GarmentFactory factory) {
        // The nice thing here is that the store does not care which concrete classes are being created
        // It just asks the factory for a matching outfit.
        top = factory.createTop();
        pants = factory.createPants();
        shoes = factory.createShoes();
    }

    public void showOutfit() {
        System.out.println("Outfit created:");
        System.out.println(top.getDescription());
        System.out.println(pants.getDescription());
        System.out.println(shoes.getDescription());
        System.out.println();
    }
}