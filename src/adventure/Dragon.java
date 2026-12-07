package adventure;

public abstract class Dragon {
	
	// Only child classes can access this variable
	protected final String name;
	
	protected Dragon(String name)
	{
		this.name =name;
	}
	
	public String getName()
	{
		return name;
	}

}
