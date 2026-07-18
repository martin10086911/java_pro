public abstract class Animal{
    private String name; 
    private String color;

    public Animal(){
    }

    public Animal(String name, String color){
        this.name = name;
        this.color = color;
    }
    public String getName(){
        return name;
    }
    public void setName(){
        this.name = name;
    }  
    public String getColor(){
        return color;
    }
    public void setColor(){
        this.color =  color;
    }
    public abstract void eat();
}