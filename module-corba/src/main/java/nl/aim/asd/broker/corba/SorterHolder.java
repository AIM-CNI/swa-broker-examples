package nl.aim.asd.broker.corba;

/**
 * Generated from IDL interface "Sorter".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 21 Sep 2020, 21:32:55
 */

public final class SorterHolder	implements org.omg.CORBA.portable.Streamable{
	 public Sorter value;
	public SorterHolder()
	{
	}
	public SorterHolder (final Sorter initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type()
	{
		return SorterHelper.type();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = SorterHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream _out)
	{
		SorterHelper.write (_out,value);
	}
}
