package nl.aim.asd.broker.corba;


/**
 * Generated from IDL interface "Sorter".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 21 Sep 2020, 21:32:55
 */

public abstract class SorterHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(SorterHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_interface_tc("IDL:nl/aim/asd/broker/corba/Sorter:1.0", "Sorter");
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final nl.aim.asd.broker.corba.Sorter s)
	{
			any.insert_Object(s);
	}
	public static nl.aim.asd.broker.corba.Sorter extract(final org.omg.CORBA.Any any)
	{
		return narrow(any.extract_Object()) ;
	}
	public static String id()
	{
		return "IDL:nl/aim/asd/broker/corba/Sorter:1.0";
	}
	public static Sorter read(final org.omg.CORBA.portable.InputStream in)
	{
		return narrow(in.read_Object(nl.aim.asd.broker.corba._SorterStub.class));
	}
	public static void write(final org.omg.CORBA.portable.OutputStream _out, final nl.aim.asd.broker.corba.Sorter s)
	{
		_out.write_Object(s);
	}
	public static nl.aim.asd.broker.corba.Sorter narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof nl.aim.asd.broker.corba.Sorter)
		{
			return (nl.aim.asd.broker.corba.Sorter)obj;
		}
		else if (obj._is_a("IDL:nl/aim/asd/broker/corba/Sorter:1.0"))
		{
			nl.aim.asd.broker.corba._SorterStub stub;
			stub = new nl.aim.asd.broker.corba._SorterStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
		else
		{
			throw new org.omg.CORBA.BAD_PARAM("Narrow failed");
		}
	}
	public static nl.aim.asd.broker.corba.Sorter unchecked_narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof nl.aim.asd.broker.corba.Sorter)
		{
			return (nl.aim.asd.broker.corba.Sorter)obj;
		}
		else
		{
			nl.aim.asd.broker.corba._SorterStub stub;
			stub = new nl.aim.asd.broker.corba._SorterStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
	}
}
