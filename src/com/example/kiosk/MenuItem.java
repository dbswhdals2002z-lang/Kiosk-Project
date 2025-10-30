package com.example.kiosk;
//- 세부 메뉴 속성 가지는 클래스
//    - 햄버거의 이름, 가격설명
//        - 예시: ShackBurger, 6.9, 토마토, 양상추, 쉑소스가 토핑된 치즈버거
//        - `new MenuItem("ShackBurger", 6.9, "토마토, 양상추, 쉑소스가 토핑된 치즈버거")`
public class MenuItem {
    //속성
    private String name; //메뉴 이름 속성
    private String description; //메뉴 설명 속성
    private double price; //메뉴 가격 속성

    //생성자 //Menuitem 객체를 만들 때, 이름 가격 설명 이름을 각각 설정
    public MenuItem(String name,String description,double price){
        this.name=name;
        this.description=description;
        this.price=price;
    }

    //메서드 (getter 속성을 가져오는 기능)
 public String getName(){
        return name;
 } // 이름 속성을 반환하는 메서드
 public String getDescription(){ return description;} // 설명 속성을 반환하는 메서드
 public double getPrice(){
        return price;
 } // 가격 속성을 반환하는 메서드

    // 선택한 메뉴 : 이름, 가격, 설명
    @Override
    public String toString(){
        return String.format("이름, 가격, 설명");
    }

}



