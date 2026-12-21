package FinalPrep.lab05;


public class Segment {
    private Point start;
    private Point end;

    public Segment(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    @Override
    public String toString() {
        return "Segment(start=" + start + ", end=" + end + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Segment)) {
            return false;
        }

        Segment other = (Segment) obj;

        return this.start.equals(other.start)
                && this.end.equals(other.end);
    }

    public static void main(String[] args) {
        Point p1 = new Point(2, 3);
        Point p2 = new Point(8, 7);

        Point p3 = new Point(2, 3);
        Point p4 = new Point(8, 7);

        Point p5 = new Point(5, 5);
        Point p6 = new Point(9, 9);

        Segment s1 = new Segment(p1, p2);
        Segment s2 = new Segment(p3, p4);
        Segment s3 = new Segment(p5, p6);

        System.out.println(s1);
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));
            }
}
