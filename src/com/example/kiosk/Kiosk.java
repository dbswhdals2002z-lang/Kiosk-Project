package com.example.kiosk;

import java.util.List;
import java.util.Scanner;
//프로그램 순서 및 흐름 제어를 담당하는 클래스
public class Kiosk {
    //속성
    private List<MenuItem> menuItemList;

    //생성자
    public Kiosk(List<MenuItem> menuItemList) {
        this.menuItemList = menuItemList;
    }

    //기능
    public void start() {
    while(true) {
        int mainMenu; // 변수선언
        System.out.println("메뉴판 출력");
        Scanner scanner = new Scanner(System.in);
        mainMenu = scanner.nextInt(); // 입력받을 수를 mainMenu에 할당
        System.out.println("입력");
        if(mainMenu == 0){
            System.out.println("프로그램을 종료합니다.");
            break;
        }
             scanner.close();

        }
    }
        }


