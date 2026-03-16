
public abstract class Pet{
    private static int totalPets = 0;
    private String name; 
    private String breed;
    private int age; 
    private int weight; 


    public Pet(String name, String breed, int age, int weight){
        this.name = name; 
        this.age = age; 
        this.breed = breed; 
        this.weight = weight;
        //  if (weight >= 0) {
        //     this.weight = weight;
        // } else {
        //     this.weight = 0;
        // }

        totalPets++;

    }

    public abstract String getSpecies();

    public static int getTotalPets(){
        return totalPets;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getBreed(){
        return breed;
    }
    public int getWeight(){
        return weight;
    }

    public void setAge(int age){
        if(age >= 0){
            this.age = age; 
        }
    }

    public void setWeight(int weight){
        if(weight >= 0 ){
            this.weight = weight;
        }
    }
    public String toString() {
        return "Name: " + name +
           "\nBreed: " + breed +
           "\nAge: " + age +
           "\nWeight: " + weight;
}
}
