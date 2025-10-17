package com.ohgiraffers.section01.xml;

import com.ohgiraffers.common.SearchCriteria;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("==== 마이바티스 동적 쿼리 =====");
            System.out.println("1. if");
            System.out.println("2. choose");
            System.out.println("3. foreach");
            System.out.println("4. trim");
            System.out.println("9. 종료");
            System.out.print("메뉴 선택 : ");
            int no = sc.nextInt();
            switch (no) {
                case 1 : ifSubMenu(); break;
                case 2 : chooseSubMenu(); break;
                case 3 : forEachSubMenu(); break;
                case 9 :
                    System.out.println("프로그램을 종료합니다."); return;
            }
        } while(true);

    }

    private static void forEachSubMenu() {
        Scanner sc = new Scanner(System.in);
        MenuService menuService = new MenuService();
        do {
            System.out.println("===== forEach 서브 메뉴 =====");
            System.out.println("1. 랜덤한 메뉴 5개 추출해서 조회하기");
            System.out.println("9. 이전 메뉴로");
            System.out.print("메뉴 선택 : ");
            int no = sc.nextInt();

            switch (no) {
                case 1 : menuService.searchMenuByRandomMenuCode(createRandomMenuCodeList()); break;
                case 9 : return;
            }
        } while(true);
    }

    private static Set<Integer> createRandomMenuCodeList() {
        Set<Integer> set = new TreeSet<>();
        while(set.size() < 5) {
            /* 메뉴 번호 1 ~ 21 까지로 가정 */
            int temp = (int) (Math.random() * 21) + 1;
            set.add(temp);
        }
        return set;
    }

    private static void chooseSubMenu() {
        Scanner sc = new Scanner(System.in);
        MenuService menuService = new MenuService();
        do {
            System.out.println("===== choose 서브 메뉴 =====");
            System.out.println("1. 카테고리 상위 분류별 메뉴 보여주기(식사, 음료, 디저트)");
            System.out.println("9. 이전 메뉴로");
            System.out.print("메뉴 선택 : ");
            int no = sc.nextInt();

            switch (no) {
                case 1 : menuService.selectMenuSupCategory(inputSupCategory()); break;
                case 9 : return;
            }
        } while(true);
    }

    private static SearchCriteria inputSupCategory() {
        Scanner sc = new Scanner(System.in);
        System.out.print("상위 카테고리 입력(식사, 음료, 디저트) : ");
        String value = sc.nextLine();
        return new SearchCriteria("category", value);
    }

    private static void ifSubMenu() {
        Scanner sc = new Scanner(System.in);
        MenuService menuService = new MenuService();
        do {
            System.out.println("===== if 서브 메뉴 =====");
            System.out.println("1. 원하는 금액대에 적합한 추천 메뉴 목록 보여주기");
            System.out.println("2. 메뉴 이름 또는 카테고리명으로 검색하여 메뉴 목록 보여주기");
            System.out.println("9. 이전 메뉴로");
            System.out.print("메뉴 선택 : ");
            int no = sc.nextInt();

            switch (no) {
                case 1 : menuService.selectMenuByPrice(inputPrice()); break;
                case 2 : menuService.searchMenu(inputSearchCriteria()); break;
                case 9 : return;
            }
        } while(true);
    }

    private static SearchCriteria inputSearchCriteria() {
        Scanner sc = new Scanner(System.in);
        System.out.print("검색하실 기준 입력(name or category) : ");
        String condition = sc.nextLine();
        System.out.print("검색하실 키워드 입력 : ");
        String value = sc.nextLine();
        return new SearchCriteria(condition, value);
    }

    private static int inputPrice() {
        Scanner sc = new Scanner(System.in);
        System.out.print("검색하실 가격의 최대 금액 입력 : ");
        int price = sc.nextInt();
        return price;
    }
}
