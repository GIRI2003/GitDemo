package AbstractConcept;

public class ZerodhaCoinApp extends ZerodhaKite{

	@Override
	public void MutualFundInvesting() {
		System.out.println("Mutual Funds Investing is allowed in Zerodha");		
	}

	public static void main(String[] args) {
		ZerodhaCoinApp zerodha = new ZerodhaCoinApp();
		SEBI.Security();
		zerodha.Trading();
		zerodha.StockInvesting();
		zerodha.MutualFundInvesting();
		zerodha.DigitalGold();
	}

}
