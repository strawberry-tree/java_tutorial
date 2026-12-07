package sec03.exam06;

public class StringConcatExample {
  public static void main(String[] args) {
    int value = 10 + 2 + 8;
    System.out.println(value);
    // 숫자 간 연산 -> 20

    // 먼저 수행된 연산이 문자열결합 연산이면, 이후 + 연산은 모두 문자 결합 연산
    String str1 = 10 + 2 + "8";
    System.out.println(str1); // 128

    String str2 = 10 + "2" + 8;
    System.out.println(str2); // 1028

    String str3 = "10" + 2 + 8;
    System.out.println(str3); // 1028

    String str4 = "10" + (2 + 8);
    System.out.println(str4); // 1010
  }
}
