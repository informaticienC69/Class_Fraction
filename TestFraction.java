
class Fraction {
	private int num;
	private int deno=1;


 Fraction( int nu, int den ){
		num = nu;
		setDeno(den);
		}
	
	public int getNum() { return num; }
	public int getDeno() { return deno; }
	
	public void setNum(int num){
		this.num = num;
		}
	public void setDeno( int deno){
		if (deno !=0) this.deno= deno;	
	}

	// -void afficher() pour l'affichage sous la forme "num/den" ou "num" si den=1;
	 public void afficher(){
		 if(deno==1){
			 System.out.println(" Fraction est : " + num);
			 }else{
				System.out.println("Fraction est : " + num + " / " + deno);
			 }
		 }

public Fraction plus( Fraction f){
		int num1;
		int  deno1;
		num1= this.num * f.deno + this.deno* f.num;
		deno1 = this.deno * f.deno;
		return new Fraction(num1 , deno1);

	 }


//Fraction moins(Fraction) pour la soustraction entre deux fractions;

public Fraction moins( Fraction f){
		int newNum=this.num * f.deno - f.num * this.deno ;
		int newDeno = this.deno * f.deno;
		return new Fraction(newNum, newDeno);
	
}

//-Fraction fois(Fraction) pour le produit de deux fractions;

public Fraction fois( Fraction f){
	int newNum = this.num * f.num;
	int newDeno = this.deno * f.deno;
	return new Fraction(newNum, newDeno);
}

//-Fraction divise(Fraction) pour la division de deux fractions

public Fraction divise(Fraction f){
	//int newNum = this.num * f.deno;
	//int newDeno = this.deno * f.num;
     if (f.num == 0) {
		return null;
	}
	return this.fois(f.inverse());
}

//Fraction inverse() pour l'inversion d'une fraction.

public Fraction inverse( ){
	if (this.num == 0) {
		return null;
	}
	 return new Fraction (this.deno, this.num);
}

}

public class TestFraction{
	public static void main( String  args[ ]){
		Fraction f1 = new Fraction( 2, 5);
		Fraction f2 = new Fraction( 7, 2);
		f1.afficher();
		f2.afficher();
		System.out.println("La somme de f1 et f2 est : ");
		f2.plus(f1).afficher();	
		System.out.println("La soustraction de f1 et f2 est : ");
		f1.moins(f2).afficher();
		System.out.println("Le produit de f1 et f2 est : ");
		f1.fois(f2).afficher();
		System.out.println("La division de f1 et f2 est : ");

		if(f1.inverse(f2) != null) {
			f1.divise(f2).afficher();
		} else {
			System.out.println("La division de f1 par f2 n'est pas possible : ");
		}
				
		if (f1.inverse() != null) {
			f1.inverse().afficher();
			} else {
				System.out.println("L'inverse de f1 n'est pas possible : ");
		}
}
}