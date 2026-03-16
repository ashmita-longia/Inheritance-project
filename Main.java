public class Main  {
    public static void main(String[] args){
        Dog d1 = new Dog("Pineapple", "Husky Dog", 2, 90, ServiceDogType.GUIDE_DOGS );
        Dog d2 = new Dog("Costco Pizza", "Pomeraniam Dog", 5, 100, ServiceDogType.MOBILITY_ASSISTANCE);

        Cat c1 = new Cat("Eshaal", "Sphynx Cat", 1, 2, true);
        Cat c2 = new Cat("Protein Bar", "Persian Cat", 5, 31, false);

        System.out.println();
        System.out.println(d1);
        System.out.println("Adoption fee: $" + d1.calculateAdoptionFee());
        System.out.println();

        System.out.println(d2);
        System.out.println("Adoption fee: $" + d2.calculateAdoptionFee());
        System.out.println();

        System.out.println(c1);
        System.out.println("Adoption fee: $" + c1.calculateAdoptionFee());
        System.out.println();

        System.out.println(c2);
        System.out.println("Adoption fee: $" + c2.calculateAdoptionFee());
        System.out.println();

        System.out.println("Total pets created: " + Pet.getTotalPets());
    }
}