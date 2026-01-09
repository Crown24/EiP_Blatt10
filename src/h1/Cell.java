package h1;

public class Cell {

	
	private int indexRow;
	private int indexCol;
	private boolean alive;
	private int numLivingNeighbors;
	private boolean isAliveNextGen;
	
	//region Getter Setter
	public int getIndexRow() {
		return indexRow;
	}
	public void setIndexRow(int indexRow) {
		this.indexRow = indexRow;
	}
	
	public int getIndexCol() {
		return indexCol;
	}
	public void setIndexCol(int indexCol) {
		this.indexCol = indexCol;
	}
	
	public boolean isAlive() {
		return alive;
	}
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	
	public int getNumLivingNeighbors() {
		return numLivingNeighbors;
	}
	public void setNumLivingNeighbors(int numLivingNeighbors) {
		this.numLivingNeighbors = numLivingNeighbors;
	}
	
	public boolean isAliveNextGen() {
		return isAliveNextGen;
	}
	public void setAliveNextGen(boolean isAliveNextGen) {
		this.isAliveNextGen = isAliveNextGen;
	}

	//endregion 
	
	public Cell(int indexRow, int indexCol, boolean alive)
	{
		this.indexRow = indexRow;
		this.indexCol = indexCol;
		this.alive = alive;
	}
	
	public Cell(int indexRow, int indexCol)
	{
		this.indexRow = indexRow;
		this.indexCol = indexCol;
	}
	
	
	public void countLivingNeighbors(Cell[][] gridArray)
	{
		int count = 0;
		
		//von Zelle aus -1 bis +1 bei Zeilen und Spalten (um Zelle herum)
		for(int rowOff = -1; rowOff <= 1; rowOff++)
		{
			for(int colOff = -1; colOff <= 1; colOff++)
			{
				if(rowOff == 0 && colOff == 0) continue;	//eigene Zelle überspringen
				
				int neighborRow = this.indexRow + rowOff;
				int neighborCol = this.indexCol + colOff;
				
				if(neighborRow >= 0 && neighborRow < gridArray.length 
						&& neighborCol >= 0 && neighborCol < gridArray[neighborRow].length)
				{
					
					if(gridArray[neighborRow][neighborCol].isAlive())
					{
						count++;
					}	
				}	
			}
		}
		
		this.numLivingNeighbors = count;
		this.decideNextStatus();
	}
	
	
	private void decideNextStatus()
	{
		if(alive == true)
		{
			if(numLivingNeighbors <= 3 && numLivingNeighbors >= 2)
			{
				isAliveNextGen = true;
			}
			
			else
			{
				isAliveNextGen = false;
			}
		}
		
		else
		{
			if(numLivingNeighbors == 3)
			{
				isAliveNextGen = true;
			}
			
			else
			{
				isAliveNextGen = false;
			}
		}
		
		
	}
	
	
	
}
