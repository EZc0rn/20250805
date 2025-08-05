package exam1;

public class Box {
	private Object object; //Object 클래스는 모든 클래스의 조상
	
	public void set(Object object) {
		this.object = object;
	}
	
	public Object get() {
		return object;
	}

}
