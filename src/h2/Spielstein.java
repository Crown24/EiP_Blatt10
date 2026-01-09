package h2;

public class Spielstein {

	private int currentRow;
	private int currentCol;
	private Spielbrett brett;
	
	//Getter & Setter
	public int getCurrentRow() {
		return currentRow;
	}
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	
	public int getCurrentCol() {
		return currentCol;
	}
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}
	
	public Spielbrett getBrett() {
		return brett;
	}
	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}
	//
	
	public Spielstein(Spielbrett brett, int indexRow, int indexCol)
	{
		this.currentRow = indexRow;
		this.currentCol = indexCol;
		this.brett = brett;
	}
	
	private boolean movesOut()
	{	
		char dir = this.brett.getBrett()[this.currentRow][this.currentCol].getDirection();
		
		int max = this.brett.getDim() -1; //Dim = 5 --> geht von 0 bis 4...
		
		
		/*
		 * 1 L, x 0;
		 * 2 R, x max;
		 * 3 U, 0 x;
		 * 4 D, max x;  
		 * */
		
		if(dir == 'L' && this.currentCol == 0)
		{
			return true;
		}
		
		if(dir == 'R' && this.currentCol == max)
		{
			return true;
		}
		
		if(dir == 'U' && this.currentRow == 0)
		{
			return true;
		}
		
		if(dir == 'D' && this.currentRow == max)
		{
			return true;
		}
		
		return false;
	}
	
	
	public void go(int n)
	{
		
		
		for(int i = 0; i < n; i++)
		{
			char dir = this.brett.getBrett()[this.currentRow][this.currentCol].getDirection();
			boolean boe = this.brett.getBrett()[this.currentRow][this.currentCol].isBoese();
			
			if(boe)
			{
				continue;		//kein break, da alle weiteren Schritte laufen sollen
			}					//Stein soll nur stehen bleiben... kein Abbruch
			
							//else unnötig, Bereich wird eh abgearbeitet, wenn boe = false ist...
			if(!movesOut())
			{
				switch (dir)
				{ 
				case 'U':
						currentRow -= 1;
						break;
						
				case 'D':
						currentRow += 1;
						break;
						
				case 'L':
						currentCol -= 1;
						break;
						
				case 'R':
						currentCol += 1;	
						break;
				}
			}
			
			else			//movesOut = true
			{
				continue;	//forschleife geht in nächsten Schritt...
			}
				
		}
		
	}
	
	
	
}
