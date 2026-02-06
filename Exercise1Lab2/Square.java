/*
Create a class called Square using the code provided below. This class will have one field (length) and a
method called setLength(), which allows for one value to be passed:
*/
public class Square
{
	private int length;

	public void setLength(int len)
	{
		length = len;
	}

	public int getLength()
	{
		return length;
	}

	public int getArea()
	{
		return length*length;
	}
}