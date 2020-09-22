package nl.aim.asd.broker.corba;

/**
 * Generated from IDL alias "LongList".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 21 Sep 2020, 21:32:55
 */

public final class LongListHolder
	implements org.omg.CORBA.portable.Streamable
{
	public int[] value;

	public LongListHolder ()
	{
	}
	public LongListHolder (final int[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return LongListHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = LongListHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		LongListHelper.write (out,value);
	}
}
