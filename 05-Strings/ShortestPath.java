/*
============================================================
Topic: Shortest Path (String Direction Problem)
============================================================

Concept Explanation:

We are given a string representing directions:

N → North
S → South
E → East
W → West

Each character moves the position by 1 unit.

Example:
Path = "WNEENESENNN"

Instead of tracking the entire path, we track the final
coordinates (x, y).

Rules:

N → y + 1
S → y - 1
E → x + 1
W → x - 1

After processing the entire string we calculate the
shortest distance from origin using:

distance = √(x² + y²)

------------------------------------------------------------

Example

Input:
"WNEENESENNN"

Final coordinates:
x = 3
y = 4

Shortest distance:
√(3² + 4²) = 5

------------------------------------------------------------

Time Complexity

O(n)

------------------------------------------------------------

Space Complexity

O(1)

============================================================
*/

public class ShortestPath {

    public static float getShortestPath(String path){

        int x=0;
        int y=0;

        for(int i=0;i<path.length();i++){

            char dir=path.charAt(i);

            // North
            if(dir=='N'){
                y++;
            }

            // South
            else if(dir=='S'){
                y--;
            }

            // East
            else if(dir=='E'){
                x++;
            }

            // West
            else{
                x--;
            }
        }

        int X2=x*x;
        int Y2=y*y;

        return (float)Math.sqrt(X2+Y2);
    }

    public static void main(String args[]){

        String path="WNEENESENNN";

        System.out.println("Shortest Distance = "+getShortestPath(path));
    }
}