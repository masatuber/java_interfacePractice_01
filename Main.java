public class Main {
  public static void main(String[] args) {
    Animal dog = new Dog();
    dog.speak();  // ドック用のインスタンスのメソッド呼ぶ

    Animal cat = new Cat();
    cat.speak();  // キャット用のインスタンスのメソッドを呼ぶ

  }
}
