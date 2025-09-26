public class Rectangle {
    int height;
    int width;
    Point topLeft;

    int getArea(){
        return height*width;
    }

    int getPerimeter(){
        return 2*(height+width);
    }
    //Bottom right point (x coordinate) : topLeft.x + width
    //Bottom right point (y coordinate) : topLeft.y - height

    Point getBottomRight(){
        Point p1 = new Point();
        p1.x = topLeft.x + width;
        p1.y = topLeft.y - height;
        return  p1;
    }
}
