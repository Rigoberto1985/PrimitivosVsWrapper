public class Main{//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public void main(String[] args) {
    // Tipos de Datos Primitivos VS Wrappers

    //Declaracion Basica
    int primitivosInt = 10;
    Integer wrapperInt = 10;

    System.out.println("int primitivosInt =" + primitivosInt);
    System.out.println("Integer wrapper = "+ wrapperInt);

    //Autoboxing y unboxing
    Integer autoBox = primitivosInt;   // autoboxing (int -> Integer)
    int unBox = wrapperInt;
    System.out.println("\nAutoboxing int -> Integer = " + autoBox);
    System.out.println("Unboxing Integer -> int = "+ unBox);

    //Comparaciones
    int a = 100;
    int b = 100;
    Integer x = 100;
    Integer y = 100;
    Integer z = 200;

    System.out.println("\nComparaciones:");
    System.out.println("a == b -> " +(a == b));
    System.out.println("x == y -> " + (x == b));
    System.out.println("x == z -> " + (x == z));
    System.out.println("x.equals(y) -> " + x.equals(y));
    System.out.println("x.equals -> " + x.equals(z));

    //Operaciones Aritmeticas
    int SumaPrimitivos = a + b;
    Integer SumaWrapper = x +y;
    System.out.println("\nSuma Primitiva (a+b) =" +SumaPrimitivos);
    System.out.println("Suma Wrapper (x+y) ="+SumaWrapper);

    //Converciones de String a numero
    String numeroTexto = "123";
    int numeroPrimitivos = Integer.parseInt((numeroTexto));
    Integer numWrapper = Integer.valueOf(numeroTexto);
    System.out.println("\nConveresiones de String: ");
    System.out.println("Integer parseInt(\"123\") -> " + numeroPrimitivos);
    System.out.println("Integer.valu0f(\"123\") -> " + numWrapper);

    //Uso de Coleciones (Solo Wrapperfunciones en coleciongenerica)
    java.util.List<Integer> Lista = new java.util.ArrayList<>();
    Lista.add(10);
    Lista.add(20);
    Lista.add(30);

    System.out.println("\nListac conWrapper;");
    for (Integer n : Lista){
        System.out.println("Elimento: " + n);
    }

    //Nullability(Solo los Wrapper pueden ser null)
    Integer puedeSerNull = null;
    System.out.println("\nWrapper con null perimitido:");
    System.out.println("Integer puedeSerNull = " + puedeSerNull);



}
}
