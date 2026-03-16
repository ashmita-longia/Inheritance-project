public class Dog extends Pet implements Adoptable{

    private ServiceDogType service; 

    public Dog(String name, String breed, int age, int weight, ServiceDogType service){
        super(name, breed, age, weight);
        this.service = service; 
    }

    @Override
    public String getSpecies(){
        return "Dog";
    }

    @Override
    public double calculateAdoptionFee(){
        double fee = BASE_FEE + 25;
        if(service != ServiceDogType.NONE){
            fee += 100;
        }
        return fee; 
    }
    @Override
    public String toString() {
        return super.toString() +
            "\nService Dog Type: " + service;
    }

    public ServiceDogType getService(){
        return service;
    }
    public void setService(ServiceDogType service){
        this.service = service; 
    }



}