import java.util.ArrayList;

public class Solution {
    ArrayList<Integer> list = new ArrayList<>();

    ArrayList<Integer> min_stack = new ArrayList<>();
    int top=0, top1=0;
    int min = Integer.MAX_VALUE;

    public void push(int x) {
        list.add(x);
        top++;

        addMinStack(x);

    }

    private void addMinStack(int x) {
        if(min_stack.isEmpty()){
            min_stack.add(x);
            System.out.println("value added in min stack:"+ x);
            top1++;
        }else{
            int val = min_stack.get(top1-1);
            int min = x  < val ? x : val;
            min_stack.add(min);
            top1++;
        }
    }

    public void pop() {
        if(list.isEmpty())
            return;
        else{
            int val = list.get(top-1);
            list.remove(list.get(top-1));
            top--;
            System.out.println("ele removed:"+val);

            updateMinStack();
        }
    }

    private void updateMinStack() {
        if(min_stack.isEmpty())
            return;
        else{
            min_stack.remove(min_stack.get(top1-1));
            top1--;
        }
    }

    public int top() {
        if(list.isEmpty())
            return -1;
        else{
            System.out.println(list.get(top));
            return list.get(top);
        }

    }

    public int getMin() {
        if(min_stack.isEmpty())
            return -1;
        else {
            System.out.println(min_stack.get(top1-1));
            int smaller = min_stack.get(top1-1);
            return smaller;
        }
    }

    public static void main(String[] args) {
        //19 P 10 P 9 g P 8 g P 7 g P 6 g p g p g p g p g p g
        Solution s = new Solution();
        s.push(10);
        s.push(9);
        s.getMin(); // 9
        s.push(8);
        s.getMin(); //8
        s.push(7);
        s.getMin(); //7
        s.push(6);
        s.getMin(); //6
        s.pop(); //removes 6
        s.getMin(); //7
        s.pop();
        s.getMin();
        s.pop();
        s.getMin();
        s.pop();

        s.getMin();
        s.pop();
        s.getMin();

    }
}
