package sec03.exam03;

public class ByteOperationExample {
  public static void main(String[] args) {
    byte result1 = 10 + 20;
    System.out.println(result1);

    byte x = 10;
    byte y = 20;
    int result2 = x + y;
    // byte => int로 변환되어 연산되므로, byte result2로 선언하면 컴파일 에러
    System.out.println(result2);
  }
}
