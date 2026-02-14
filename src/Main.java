import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner readConsole = new Scanner(System.in);
		String leerConsola;
		int num;
		Blog miBlog = new Blog();
		Post post;
		do {
				
			do {
				System.out.println("1. Añadir post");
				System.out.println("2. Ver post");
				System.out.println("3. Eliminar post");
				System.out.println("4. Enseñar jugadores");
				System.out.println("5. Salir");
				System.out.print("Opcion: ");
				leerConsola = readConsole.nextLine();
				num = Integer.parseInt(leerConsola);
				if (num < 1 || num > 5) {
					System.out.println("No es una opcion valida");
					System.out.println("");
				}
			} while (num < 1 || num > 5);
			
			
			switch (num) {
			case 1:
				post = new Post();
				miBlog.addPost(post); 
				break;
			case 2:
				post = miBlog.getPost(1);
				post.showPost();
				break;
			case 3:
				post = miBlog.getPost(1);
				if (null != post)
				{
					miBlog.removePost(1);
				}
				break;
			case 4:
				for (int i = 0; i < 10; i ++)
				{
				miBlog.getPost(i).toString();
				}
				break;
			case 5:

				break;
			}
			System.out.println("");
		} while (num != 5);
		
	}

}
