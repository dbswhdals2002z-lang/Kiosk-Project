package com.example.kiosk;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //List 선언 및 초기화
        List<MenuItem> menuItemList = new ArrayList<>();

        //menuItemList 인스턴스화 , 리스트에 추가작업
        // add 함수를 통해 new MenuItem(이름, 가격, 설명) List에 삽입
        menuItemList.add(new MenuItem("1. ShackBurger", "토마토, 양상추, 쉑소스가 토핑된 치즈버거", 6.9));
        menuItemList.add(new MenuItem("2. SmokeShack", "베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거", 8.9));
        menuItemList.add(new MenuItem("3. Cheeseburger","포테이토 번과 비프패티, 치즈가 토핑된 치즈버거", 6.9));
        menuItemList.add(new MenuItem("4. Hamburger","비프패티를 기반으로 야채가 들어간 기본버거", 5.4 ));

        //Kiosk 객체 생성(인스턴스화)
        Kiosk kiosk = new Kiosk(menuItemList);


        // 햄버거 메뉴 입출력 반복문 while 이용
        while(true){
            System.out.println("[ SHAKESHACK MENU ]");
            System.out.println("1. ShackBurger   | W 6.9 | 토마토, 양상추, 쉑소스가 토핑된 치즈버거");
            System.out.println("2. SmokeShack    | W 8.9 | 베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거");
            System.out.println("3. Cheeseburger  | W 6.9 | 포테이토 번과 비프패티, 치즈가 토핑된 치즈버거");
            System.out.println("4. Hamburger     | W 5.4 | 비프패티를 기반으로 야채가 들어간 기본버거");
            System.out.println("0. 종료          | 종료");

            System.out.println("메뉴를 선택해주세요!");
            //메뉴선택 인스턴스화
           int menuChoice = scanner.nextInt(); // 번호를 입력할 거기때문에 정수형 int 사용

            if (menuChoice == 0) {
                System.out.println("프로그램을 종료합니다.");
                break; // while 반복문 종료시키기
            } else if(menuChoice == 1){
            System.out.println("ShackBurger를 선택하셨습니다!");
        }else if(menuChoice == 2){
                System.out.println("SmokeShack을 선택하셨습니다!");}
            else if(menuChoice == 3){
                System.out.println("Cheeseburger를 선택하셨습니다!");
            }
            else if(menuChoice == 4){
                System.out.println("Hamburger를 선택하셨습니다!");
            }
            else{
                System.out.println("존재하지않는 메뉴를 선택하셨습니다!");
                System.out.println("menuChoice = " + menuChoice);
                scanner.close();

            }

        }
        // 햄버거 메뉴 카테고리
        Menu burgerMenu = new Menu("햄버거");
       String menu1 = burgerMenu.getcategoryName();
        System.out.println("menu1 = " + "1. ShackBurger   | W 6.9 | 토마토, 양상추, 쉑소스가 토핑된 치즈버거");
        System.out.println("menu1 = " +"2. SmokeShack    | W 8.9 | 베이컨, 체리 페퍼에 쉑소스가 토핑된 치즈버거");
        System.out.println("menu1 = " + "3. Cheeseburger  | W 6.9 | 포테이토 번과 비프패티, 치즈가 토핑된 치즈버거");
        System.out.println("menu1 = " + "4. Hamburger     | W 5.4 | 비프패티를 기반으로 야채가 들어간 기본버거");



        // 음료 메뉴 카테고리
        Menu drinkMenu = new Menu("음료");
        String menu2 = drinkMenu.getcategoryName();
        System.out.println("menu2 = " +"1. 콜라   | W 2.0 | 기본콜라(제로X)");
        System.out.println("menu2 = " + "2. 콜라   | W 2.0 | 제로콜라");
        System.out.println("menu = " + "3. 오렌지 주스   | W 1.5 | 캔으로 된 기본오렌지주스");
        System.out.println("menu = " + "4. 스프라이트   | W 1.8 | 기본스프라이트(제로X)");


        // 후식 메뉴 카테고리
        Menu desertMenu = new Menu("디저트");
        String menu3 = desertMenu.getcategoryName();
        System.out.println("menu3 = " + "1. 아이스크림   | W 0.0 | 무료로 드시고 가세요!" );
        System.out.println("menu3 = " + "2. 빵   | W 0.0 | 무료로 드시고 가세요" );

    }
}
