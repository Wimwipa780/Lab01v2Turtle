public class Main {

    public static void main(String[] args) {
        Turtle tao = new Turtle();

        // Snowflake 1
        tao.penColor("blue");
        tao.width(3);

        for (int i = 0; i < 6; i++) {
            tao.forward(70);
            tao.backward(20);

            tao.left(45);
            tao.forward(25);
            tao.backward(25);

            tao.right(90);
            tao.forward(25);
            tao.backward(25);

            tao.left(45);
            tao.backward(50);

            tao.right(60);
        }

        // Move to snowflake 2
        tao.up();
        tao.right(90);
        tao.forward(150);
        tao.left(90);
        tao.down();

        // Snowflake 2
        tao.penColor("cyan");
        tao.width(2);

        for (int i = 0; i < 6; i++) {
            tao.forward(50);
            tao.backward(15);

            tao.left(45);
            tao.forward(18);
            tao.backward(18);

            tao.right(90);
            tao.forward(18);
            tao.backward(18);

            tao.left(45);
            tao.backward(35);

            tao.right(60);
        }

        // Move to snowflake 3
        tao.up();
        tao.right(90);
        tao.forward(150);
        tao.left(90);
        tao.down();

        // Snowflake 3
        tao.penColor("magenta");
        tao.width(2);

        for (int i = 0; i < 6; i++) {
            tao.forward(35);
            tao.backward(10);

            tao.left(45);
            tao.forward(12);
            tao.backward(12);

            tao.right(90);
            tao.forward(12);
            tao.backward(12);

            tao.left(45);
            tao.backward(25);

            tao.right(60);
        }
    }
}