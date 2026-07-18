public class Rabbit extends Animal{
    public Rabbit(){
    }

    public Rabbit(String name, String color){
        supper(name, color);
    }
    @Override
    public void eat(){
        System.out.println("兔子在吃胡萝卜")；
    }
}