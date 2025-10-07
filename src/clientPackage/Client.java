package clientPackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {

	public static void main(String[] args) throws UnknownHostException, IOException {
		Scanner scan = new Scanner(System.in);
		Socket s =new Socket("localhost",8012);
		System.out.println("un client est conecte");
		System.out.println("donner un entier :");
		int x = scan.nextInt();
		OutputStream cc = s.getOutputStream();
		cc.write(x);
		System.out.println("le client a envoyer "+x+" a server ");
		InputStream in  = s.getInputStream();
		int res = in.read();
		System.out.println("le client a recoit "+res+" de server ");
		System.out.println("result ="+res);
		
	}

}