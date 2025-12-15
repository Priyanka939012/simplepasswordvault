package passwordvault.main;

import java.util.Scanner;

import passwordvault.exceptions.AuthFailedException;
import passwordvault.utility.Filevault;
import passwordvault.utility.PasswordEntry;
import passwordvault.utility.PasswordPolicy;
import passwordvault.utility.vault;
import passwordvault.utility.XorCipher;

	public class PasswordVaultApp {

	    public static void main(String[] args) {
	        try {
	            PasswordPolicy policy = new PasswordPolicy();
	            Scanner sc = new Scanner(System.in);

	            System.out.print("Enter master password: ");
	            String input = sc.nextLine();

	            if (!input.equals(policy.getMasterPassword())) {
	                throw new AuthFailedException("Authentication failed!");
	            }

	            vault vault = new Filevault(new XorCipher(), input);
	            vault.load();

	            while (true) {
	                System.out.println("\n1. Add Password");
	                System.out.println("2. View Password");
	                System.out.println("3. Delete Password");
	                System.out.println("4. Exit");
	                System.out.print("Choice: ");
	                String choice = sc.nextLine();

	                if (choice.equals("1")) {
	                    System.out.print("Service: ");
	                    String service = sc.nextLine();

	                    System.out.print("Username: ");
	                    String username = sc.nextLine();

	                    System.out.print("Password: ");
	                    String password = sc.nextLine();

	                    vault.addEntry(service, username, password);
	                    vault.save();
	                    System.out.println("Password Added!");

	                } else if (choice.equals("2")) {
	                    System.out.print("Enter Service: ");
	                    String service = sc.nextLine();

	                    PasswordEntry entry = vault.getEntry(service);
	                    if (entry != null) {
	                        String decrypted = new XorCipher()
	                                .decrypt(entry.getEncryptedPassword(), input);
	                        System.out.println("Password: " + decrypted);
	                    } else {
	                        System.out.println("Not found");
	                    }

	                } else if (choice.equals("3")) {
	                    System.out.print("Enter Service to Delete: ");
	                    vault.deleteEntry(sc.nextLine());
	                    vault.save();
	                    System.out.println("Deleted!");

	                } else if (choice.equals("4")) {
	                    break;
	                } else {
	                    System.out.println("Invalid choice!");
	                }
	            }
	            sc.close();

	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }
	}

