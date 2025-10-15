//(c) A+ Computer Science
//www.apluscompsci.com

//Name -

import java.io.IOException;
import java.util.Set;

public class MathSetRunner
{
	public static void main(String args[]) throws IOException
	{
		// Sample test cases (from the lab handout)
		String[][] cases = {
			{"1 2 3 4 5", "4 5 6 7 8"},
			{"10 11 12 13 14 15 16 17", "11 13 15 17 19 21 23"},
			{"4 5 5 6 76 7 7 8 8 8 8 8", "23 3 4 3 5 3 53 5 46 46 4 6 5 3 4"}
		};

		for (String[] c : cases)
		{
			MathSet ms = new MathSet(c[0], c[1]);

			Set<Integer> A = ms.getA();
			Set<Integer> B = ms.getB();
			Set<Integer> U = ms.union();
			Set<Integer> I = ms.intersection();
			Set<Integer> AminusB = ms.differenceAMinusB();

			// Compute B-A and symmetric diff using provided methods (or derive from A/B)
			Set<Integer> BminusA = ms.differenceBMinusA();
			Set<Integer> symDiff = ms.symmetricDifference();

			System.out.println("Set one " + A);
			System.out.println();
			System.out.println("Set two " + B);
			System.out.println();
			System.out.println("union - " + U);
			System.out.println();
			System.out.println("intersection - " + I);
			System.out.println();
			System.out.println("difference A-B - " + AminusB);
			System.out.println();
			System.out.println("difference B-A - " + BminusA);
			System.out.println();
			System.out.println("symmetric difference " + symDiff);
			System.out.println();
		}
	}
}
