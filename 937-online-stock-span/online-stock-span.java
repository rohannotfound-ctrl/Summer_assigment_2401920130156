class StockSpanner {
Stack<int[]> stack;
int day;
    public StockSpanner() {
        stack=new Stack<>();
        day=0;
    }
    
    public int next(int price) {
        day++;
        while(!stack.isEmpty() && stack.peek()[0]<=price){
            stack.pop();
        }
        int span;

        if(stack.isEmpty()){
            span=day;
        }else{
            span=day-stack.peek()[1];
        }
        stack.push(new int[]{price, day});
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */