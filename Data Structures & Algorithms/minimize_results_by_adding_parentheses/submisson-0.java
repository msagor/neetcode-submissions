//from leetcode - https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/description/?envType=company&envId=capital-one&favoriteSlug=capital-one-all
//implemented myself
class Solution {
    public String minimizeResult(String expression) {

        String leftExpression = expression.substring(0, expression.lastIndexOf("+"));

        String rightExpression = expression.substring(expression.lastIndexOf("+")+1);

        int smallestValue = Integer.MAX_VALUE;
        String smallestExpr = "";

        for(int i=0; i<leftExpression.length(); i++){
            for(int j=0; j<rightExpression.length(); j++){
                StringBuilder sb1 = new StringBuilder(leftExpression);
                sb1.insert(i, '(');
                String left = sb1.toString();

                StringBuilder sb2 = new StringBuilder(rightExpression);
                sb2.insert(j+1, ')');
                String right = sb2.toString();

                String exp = left+"+"+right;
                int value = computeValue(exp);

                if(value<smallestValue){
                    smallestExpr = exp;
                    smallestValue = value;
                }

            }
        }

        return smallestExpr;
        
    }

    public int computeValue(String expression){
        String val1 = "";
        String val2 = "";
        String val3 = "";

        //first get the chars before ( parenthesis
        int idx = 0;
        while(expression.charAt(idx)!='('){
            val1 = val1+ expression.charAt(idx);
            idx++;
        }

        //we reached ( parenthesis
        idx++;

        //second get the chars before ) parenthesis
        while(expression.charAt(idx)!=')'){
            val2 = val2+expression.charAt(idx);
            idx++;
        }

         //we reached ) parenthesis
        idx++;

        //third get the chars from ) until the end
        while(idx<expression.length()){
            val3 = val3+expression.charAt(idx);
            idx++;
        }


        //fourth, fix val2 - it has a plus sign in init
        String[] val2Split = val2.split("\\+");
        int val2Int = 1;
        if(!val2.isEmpty()){
            val2Int = Integer.parseInt(val2Split[0]) + Integer.parseInt(val2Split[1]);
        }

        int value = 0;
        value = (val1.isEmpty()?1:Integer.parseInt(val1)) * 
                    (val2Int) *
                    (val3.isEmpty()?1:Integer.parseInt(val3));


        return value;
    }
}
