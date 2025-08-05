package exam1;

class Apple {}

public class BoxEx {

	public static void main(String[] args) {
		Object obj = "가나다"; // 문자열 가능
		Object obj1 = 100; // 숫자 가능
		// 클래스도 가능
		Box box = new Box();
		box.set("홍길동"); // 자동 타입 변환
		String name = (String) box.get(); // 강제 타입 변환
		System.out.println(name);
		
		Box box2 = new Box();
		box2.set(new Apple()); // 자동 타입 변환
		Apple apple = (Apple) box2.get(); // 강제 타입 변환
	}

}
