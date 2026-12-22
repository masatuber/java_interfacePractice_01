public class Dog implements Animal{
  //  ここでオーバーライドが登場する
  @Override
  public void speak() {
    System.out.println("ワンワン！");
  }

}