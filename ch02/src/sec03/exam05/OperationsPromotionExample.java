package sec03.exam05;

public class OperationsPromotionExample {
  public static void main(String[] args) {
    byte byteValue1 = 10;
    byte byteValue2 = 20;
    int intValue = byteValue1 + byteValue2;
    System.out.println(intValue);

    char charValue1 = 'A';
    char charValue2 = 1;
    int intValue2 = charValue1 + charValue2;
    System.out.println(intValue2);
    System.out.println((char) intValue2);

    int intValue3 = 10;
    int intValue4 = intValue3 / 4;
    System.out.println(intValue4);
    // 정수끼리의 연산 결과는 정수

    int intValue5 = 10;
    double intValue6 = 10 / 4.0;
    // 둘 중 하나가 double이면 double로 연산됨
    System.out.println(intValue6);

    int x = 1;
    int y = 2;
    double result = (double) x / y;
    // x / y로 하면 정수 간 연산이라 0이 되고, 0.0으로 저장됨
    System.out.println(result);
  }
}
