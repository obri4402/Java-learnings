public class OverloadMethod {
    public static void main(String[] args){

        //method that share the same name but different parameters

        String pizza = bakePizza("Flat bread", "mozzarella", "pepperoni");
        System.out.println(pizza);
    }
    static String bakePizza(String bread){
        return bread + " pizza";
    }
    static String bakePizza(String bread, String cheese){
        return cheese + " " + bread + " pizza";
    }
    static String bakePizza(String bread, String cheese, String topping){
        return topping + " " + cheese + " " + bread + " pizza";
    }
}
