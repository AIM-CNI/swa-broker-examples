package nl.aim.asd.broker.corba;


/**
 * Generated from IDL interface "Sorter".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 21 Sep 2020, 21:32:55
 */

public abstract class SorterPOA
	extends org.omg.PortableServer.Servant
	implements org.omg.CORBA.portable.InvokeHandler, nl.aim.asd.broker.corba.SorterOperations
{
	static private final java.util.HashMap<String,Integer> m_opsHash = new java.util.HashMap<String,Integer>();
	static
	{
		m_opsHash.put ( "sort", Integer.valueOf(0));
	}
	private String[] ids = {"IDL:nl/aim/asd/broker/corba/Sorter:1.0"};
	public nl.aim.asd.broker.corba.Sorter _this()
	{
		org.omg.CORBA.Object __o = _this_object() ;
		nl.aim.asd.broker.corba.Sorter __r = nl.aim.asd.broker.corba.SorterHelper.narrow(__o);
		return __r;
	}
	public nl.aim.asd.broker.corba.Sorter _this(org.omg.CORBA.ORB orb)
	{
		org.omg.CORBA.Object __o = _this_object(orb) ;
		nl.aim.asd.broker.corba.Sorter __r = nl.aim.asd.broker.corba.SorterHelper.narrow(__o);
		return __r;
	}
	public org.omg.CORBA.portable.OutputStream _invoke(String method, org.omg.CORBA.portable.InputStream _input, org.omg.CORBA.portable.ResponseHandler handler)
		throws org.omg.CORBA.SystemException
	{
		org.omg.CORBA.portable.OutputStream _out = null;
		// do something
		// quick lookup of operation
		java.lang.Integer opsIndex = (java.lang.Integer)m_opsHash.get ( method );
		if ( null == opsIndex )
			throw new org.omg.CORBA.BAD_OPERATION(method + " not found");
		switch ( opsIndex.intValue() )
		{
			case 0: // sort
			{
				int[] _arg0=nl.aim.asd.broker.corba.LongListHelper.read(_input);
				_out = handler.createReply();
				nl.aim.asd.broker.corba.LongListHelper.write(_out,sort(_arg0));
				break;
			}
		}
		return _out;
	}

	public String[] _all_interfaces(org.omg.PortableServer.POA poa, byte[] obj_id)
	{
		return ids;
	}
}
