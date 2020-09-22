package nl.aim.asd.broker.corba;

import org.omg.PortableServer.POA;

/**
 * Generated from IDL interface "Sorter".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 21 Sep 2020, 21:32:55
 */

public class SorterPOATie
	extends SorterPOA
{
	private SorterOperations _delegate;

	private POA _poa;
	public SorterPOATie(SorterOperations delegate)
	{
		_delegate = delegate;
	}
	public SorterPOATie(SorterOperations delegate, POA poa)
	{
		_delegate = delegate;
		_poa = poa;
	}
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
	public SorterOperations _delegate()
	{
		return _delegate;
	}
	public void _delegate(SorterOperations delegate)
	{
		_delegate = delegate;
	}
	public POA _default_POA()
	{
		if (_poa != null)
		{
			return _poa;
		}
		return super._default_POA();
	}
	public int[] sort(int[] dataToSort)
	{
		return _delegate.sort(dataToSort);
	}

}
