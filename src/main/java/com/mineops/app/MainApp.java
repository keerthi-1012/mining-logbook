package com.mineops.app;

import java.util.Scanner;

import com.mineops.dao.MineSiteDao;
import com.mining.logbook.entity.MineSite;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MineSiteDao dao = new MineSiteDao();

        while (true) {
            System.out.println("1. Add Mine");
            System.out.println("2. Monthly Production Report");
            System.out.println("0. Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                MineSite m = new MineSite();

                System.out.print("Mine Id: ");
                m.setMineId(sc.nextInt());
                sc.nextLine();

                System.out.print("Name: ");
                m.setName(sc.nextLine());

                System.out.print("Location: ");
                m.setLocation(sc.nextLine());

                System.out.print("Status: ");
                m.setStatus(sc.nextLine());

                dao.save(m);
            }
            else if (ch == 0) {
                System.exit(0);
            }
        }
    }
}
