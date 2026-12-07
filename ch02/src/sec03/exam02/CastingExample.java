package sec03.exam02;

public class CastingExample {
  public static void main(String[] args) {
    // int 4바이트 -> char 2바이트
    int intValue = 44032;
    char charValue = (char) intValue;
    System.out.println(charValue); // '가'

    // long 8바이트 -> int 4바이트
    long longValue = 500;
    intValue = (int) longValue;
    System.out.println(intValue); // 500

    // double 8바이트 -> int 4바이트
    double doubleValue = 3.14;
    intValue = (int) doubleValue;
    System.out.println(intValue);
  }
}
