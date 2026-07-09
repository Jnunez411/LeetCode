class Solution {
    public String convert(String s, int numRows) {
        StringBuilder res = new StringBuilder();
        if (s.length() == 1 ){
            return s;
        }
        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i= 0 ; i <numRows ; i++){
            rows[i]=new StringBuilder(); 
        }
        boolean isDown=false; 
        int currentRow = 0 ;
        for (char c : s.toCharArray()){
            rows[currentRow].append(c);
            if (currentRow == 0 || currentRow == numRows-1){
                isDown = !isDown;
            }
            currentRow += isDown? 1 :-1;
        }
        for (StringBuilder row : rows){
            res.append(row);
        }
        return res.toString();
    }
}