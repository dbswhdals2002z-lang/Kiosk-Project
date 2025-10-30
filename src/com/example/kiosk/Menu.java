package com.example.kiosk;

import java.util.ArrayList;
import java.util.List;

//- MenuItem 클래스를 관리하는 클래스
//    - 예시 : 버거 메뉴, 음료 메뉴 등 각 카테고리 내에 여러 `MenuItem`을 포함합니다
public class Menu {
    //속성 (- [ ]  `List<MenuItem>` 은 `Kiosk` 클래스가 관리하기에 적절하지 않으므로 Menu 클래스가 관리하도록 변경합니다.
    //- [ ]  여러 버거들을 포함하는 상위 개념 ‘버거’ 같은 `카테고리 이름` 필드를 갖습니다.
    private String categoryName;
    private List<MenuItem> menuItemlist;


    //생성자
    public Menu(String categoryName){
        this.categoryName = categoryName;

    }
    //기능
    public String getcategoryName(){return categoryName; }//카테고리 이름 속성을 반환하는 메서드

    public List<MenuItem> getMenuItemList() {
        return menuItemlist;
    }





}

