package sec02.exam07;

public class FloatDoubleExample {
  public static void main(String[] args) {
    float var1 = 3.14F;
    double var2 = 3.14;

    // float는 4바이트 double은 8바이트
    // 각각 7자리, 15자리 정도 정밀도
    float var3 = 0.1234567890123456789F;
    double var4 = 0.1234567890123456789;

    System.out.println(var1);
    System.out.println(var2);
    System.out.println(var3);
    System.out.println(var4);

    double var5 = 3e6; // 3 * 10 ^ 6
    float var6 = 3e6F; // 3 * 10 ^ 6
    double var7 = 2e-3; // 2 * 10 ^ (-3)

    System.out.println(var5);
    System.out.println(var6);
    System.out.println(var7);
  }
}
