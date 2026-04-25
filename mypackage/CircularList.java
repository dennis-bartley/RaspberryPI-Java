package mypackage;

import java.util.ArrayDeque;
import java.util.Deque;

/*
 * This is a list that has a max size.  After the list has grown
 * to its max size, remove the oldest entry when adding a new one.
 */
public class CircularList
{
	protected Deque<Double> deck;
	protected int listSize;

	
	CircularList(int size)
	{
		this.listSize = size;
		this.deck = new ArrayDeque<Double>();
	}
	
	public void add(double x)
	{
		this.deck.addLast(x);
		
		if (this.deck.size() > this.listSize)
		{
			this.deck.removeFirst();
		}
	}
	
	public int size()
	{
		return this.deck.size();
	}
	
	public Deque<Double> getList()
	{
		return deck;
	}
	
	float mean()
	{
		float n = (float)this.deck.size();
		float sum = 0;
		for  (Double x : (Deque<Double>)this.deck)
		{
			System.out.println(x);
			sum += x.floatValue();
		}
		
		return sum / n;
	}	
}