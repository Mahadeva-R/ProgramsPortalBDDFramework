package exceptions;

@SuppressWarnings("serial")
public class DataBaseConnectionFailedException extends Exception{

	String exception;
	
	public DataBaseConnectionFailedException(String exception)
	{
		this.exception = exception;
	}

	public String getExceptionMsg() {
		return exception;
	}
}
