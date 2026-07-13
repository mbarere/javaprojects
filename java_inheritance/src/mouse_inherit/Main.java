package mouse_inherit;

public class Main {
    public void main(String [] args) {

        mouse_1 m1 = new mouse_1();
        m1.left_click();
        m1.right_click();
        m1.scroll();

        mouse_2 m2 = new mouse_2();
        m2.right_click();
        m2.left_click();
        m2.setColor();
        m2.new_color();
    }
}
