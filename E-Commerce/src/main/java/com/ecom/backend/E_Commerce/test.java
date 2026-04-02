package com.ecom.backend.E_Commerce;

public class test {
    public String rev(String res){
        StringBuilder temp =  new StringBuilder();
        int n = res.length();
//        for (int i = n; i>0; i++ ){
//            temp.append(res.charAt(i));
//
//        }
        temp.reverse();
        return temp.toString();
    }
    public static void main(String[] args) {
        String res =  "i want to learn java";
       test t = new test();
        t.rev(res);
    }
8963

}



