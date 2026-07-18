public class test {
    public static void main(String[] args){
        Frog f = new Frog("小青青", "青色");
        System.out.println(f.getName() + "," + f.getColor());
        f.eat();
        f.swim();
    }
}