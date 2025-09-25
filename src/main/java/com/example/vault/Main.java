package com.example.vault;

import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        File vaultFile = new File("storage/vault.json");
        Vault vault = new Vault(vaultFile);
        Scanner sc = new Scanner(System.in);
        try{
        System.out.print("Enter master password: ");
        char[] masterPassword = sc.nextLine().toCharArray();
        vault.init(masterPassword);

        if (args.length == 0) {
            System.out.println("Commands: add, list, get");
            return;
        }

        String cmd = args[0];
        ObjectNode data = vault.load(masterPassword);

        switch (cmd) {
            case "add":
                System.out.print("Site: ");
                String site = sc.nextLine();
                System.out.print("Username: ");
                String username = sc.nextLine();
                System.out.print("Password: ");
                String password = sc.nextLine();
                ObjectNode entry = data.putArray("entries").addObject();
                entry.put("site", site);
                entry.put("username", username);
                entry.put("password", password);
                vault.save(data, masterPassword);
                System.out.println("Entry added.");
                break;

            case "list":
                System.out.println(data.get("entries"));
                break;

            case "get":
                System.out.print("Index: ");
                int idx = Integer.parseInt(sc.nextLine());
                System.out.println(data.get("entries").get(idx));
                break;

            default:
                System.out.println("Unknown command.");
        }
    }
    finally{
        sc.close();
    }
    }
}
