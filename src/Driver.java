public class Driver {

    public static void main(String[] args) {

        // I made three factories, one for each clothing style.
        // Each factory knows how to build a matching set of garments.
        GarmentFactory professionalFactory = new ProfessionalFactory();
        GarmentFactory casualFactory = new CasualFactory();
        GarmentFactory partyFactory = new PartyFactory();

        // Here I pass each factory into the GarmentStore.
        // The store stays simple because it does not need to know the exact class names of the products it gets back.
        GarmentStore professionalOutfit = new GarmentStore(professionalFactory);
        GarmentStore casualOutfit = new GarmentStore(casualFactory);
        GarmentStore partyOutfit = new GarmentStore(partyFactory);

        System.out.println("Professional Outfit");
        professionalOutfit.showOutfit();

        System.out.println("Casual Outfit");
        casualOutfit.showOutfit();

        System.out.println("Party Outfit");
        partyOutfit.showOutfit();
    }
}