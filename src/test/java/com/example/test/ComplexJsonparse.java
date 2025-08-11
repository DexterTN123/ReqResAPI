package test.java.com.example.test;

import io.restassured.path.json.JsonPath;

public class ComplexJsonparse {
    public static void main(String[] args) {
       json js= new json();
        String response = js.getComplexJson();
    }
}