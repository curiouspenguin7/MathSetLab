//(c) A+ Computer Science
//www.apluscompsci.com

//Name -

import java.util.Set;
import java.util.TreeSet;
import java.util.Arrays;

public class MathSet
{
	private Set<Integer> one;
	private Set<Integer> two;

	public MathSet()
	{
		one = new TreeSet<>();
		two = new TreeSet<>();
	}

	public MathSet(String o, String t)
	{
		one = parse(o);
		two = parse(t);
	}

	private static Set<Integer> parse(String s)
	{
		Set<Integer> out = new TreeSet<>();
		if (s == null || s.trim().isEmpty()) return out;
		for (String tok : s.trim().split("\\s+"))
			out.add(Integer.parseInt(tok));
		return out;
	}

	public Set<Integer> getA() { return new TreeSet<>(one); }
	public Set<Integer> getB() { return new TreeSet<>(two); }

	public Set<Integer> union()
	{
		Set<Integer> u = new TreeSet<>(one);
		u.addAll(two);
		return u;
	}

	public Set<Integer> intersection()
	{
		Set<Integer> i = new TreeSet<>(one);
		i.retainAll(two);
		return i;
	}

	public Set<Integer> differenceAMinusB()
	{
		Set<Integer> d = new TreeSet<>(one);
		d.removeAll(two);
		return d;
	}

	// Optional helpers if you want them:
	public Set<Integer> differenceBMinusA()
	{
		Set<Integer> d = new TreeSet<>(two);
		d.removeAll(one);
		return d;
	}

	public Set<Integer> symmetricDifference()
	{
		Set<Integer> sd = union();
		sd.removeAll(intersection());
		return sd;
	}
}
