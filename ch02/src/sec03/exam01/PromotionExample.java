package sec03.exam01;

public class PromotionExample {
  public static void main(String[] args) {
    byte byteValue = 10;
    int intValue = byteValue;

    // byte 1바이트 -> int 4바이트
    System.out.println(intValue);

    char charValue = '가';
    intValue = charValue;

    // char 2바이트 -> int 4바이트
    System.out.println(intValue);

    // int 4바이트 -> long 8바이트
    intValue = 50;
    long longValue = intValue;
    System.out.println(longValue);

    // float가 long보다 표현가능범위 넓음
    longValue = 100;
    float floatValue = longValue;
    System.out.println(floatValue);

    // long 4바이트 -> float 8바이트
    floatValue = 100.5F;
    double doubleValue = floatValue;
    System.out.println(doubleValue);
  }
}
