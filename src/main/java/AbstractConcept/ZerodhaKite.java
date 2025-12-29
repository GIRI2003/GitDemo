package AbstractConcept;

public abstract class ZerodhaKite implements SEBI{

	@Override
	public void StockInvesting() {
		System.out.println("Stocks Investments is allowed in Zerodha");		
	}

//	@Override
//	public void MutualFundInvesting() {
//		System.out.println("Mutual Funds Investments");		
//	}

	@Override
	public void Trading() {
		System.out.println("Trading is allowed in Zerodha");		
	}
	
	public void DigitalGold() {
		System.out.println("Digital Gold is allowed in Zerodha");
	}
	
}
