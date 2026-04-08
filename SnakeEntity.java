import java.util.ArrayList;
import java.awt.Point;

public class SnakeEntity {
    public ArrayList<Point> body;
    public char direction = 'R';

    public SnakeEntity() {
        body = new ArrayList<>();
        body.add(new Point(5, 5));
    }

    public void move() {
        Point head = body.get(0);
        Point newHead = new Point(head);

        if (direction == 'U' ) newHead.y--;
        if (direction == 'D' ) newHead.y++;
        if (direction == 'L' ) newHead.x--;
        if (direction == 'R' ) newHead.x++;

        body.add(0, newHead);
        body.remove(body.size() - 1);
    }
}