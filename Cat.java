public class Cat extends Pet implements Adoptable{
    private boolean goodMouser; 

    public Cat(String name, String breed, int age, int weight, boolean goodMouser){
        super(name, breed, age, weight);
        this.goodMouser = goodMouser;
    }

    @Override
    public String getSpecies(){
        return "Cat";
    }

    @Override
    public double calculateAdoptionFee(){
        double fee = BASE_FEE;

        if(goodMouser){
            fee += 20;
        }
        return fee; 
    }
        
    public boolean isGoodMouser(){
        return goodMouser;
    }

    public void setGoodMouser(boolean goodMouser){
        this.goodMouser = goodMouser; 
    }
}


