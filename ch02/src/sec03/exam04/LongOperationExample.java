package sec03.exam04;

public class LongOperationExample {
  public static void main(String[] args) {
    // int보다 허용 범위가 큰 long이 피연산자이면
    // 다른 피연산자도 long으로 변환되어 연산
    byte value1 = 10;
    int value2 = 100;
    long value3 = 100L;

    // 따라서 long에 저장해야 함
    long result = value1 + value2 + value3;
    System.out.println(result);
  }
}
