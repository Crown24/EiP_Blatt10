package h1;

public class Grid {

	private Cell[][] gridArray;
	
	public void setGridArray(Cell[][] gridArray) {
		this.gridArray = gridArray;
	}

	public Cell[][] getGridArray()
	{
		return gridArray;
	}
	
	public Grid(Cell[] cells, int gridRows, int gridCols)
	{
		this.gridArray = new Cell[gridRows][gridCols];
		
		for(int r = 0; r < gridRows; r++)		//Gitter mit Zellen füllen
		{										//innere Schleife läuft zuerst komplett durch,
			for(int c = 0; c < gridCols; c++)	//dann wird äußere (r) +1 erhöht und c läuft wieder durch...
			{
				this.gridArray[r][c] = new Cell(r, c);
			}
		}
		
		if(cells != null) 
		{
			for(int i = 0; i < cells.length; i ++)	//Länge von Zeile (.length 1. Dimension)
			{											
				
				int row = cells[i].getIndexRow();
				int col = cells[i].getIndexCol();
				
				if(row >= 0 && row < gridRows && col >= 0 && col < gridCols)
				{
					gridArray[row][col].setAlive(true);
									
				}
				
			}
		}
		
		for(int r = 0; r < gridRows; r++)
		{
			for(int c = 0; c < gridCols; c++)
			{
				this.gridArray[r][c].countLivingNeighbors(this.gridArray);
			}
		}
		
	}
	
	public void computeNextGen()
	{
		for(int row = 0; row < gridArray.length; row++)
		{
			for(int col = 0; col < gridArray[row].length; col++)	//Länge von row = Anzahl an Spalten
			{
				this.gridArray[row][col].countLivingNeighbors(this.gridArray);
			}
		}
		
		for(int row = 0; row < gridArray.length; row++)
		{
			for(int col = 0; col < gridArray[row].length; col++)
			{
				boolean nextStatus = gridArray[row][col].isAliveNextGen();
				
				this.gridArray[row][col].setAlive(nextStatus);
			}
		}
		
		
		
	}
	
	public void computeGeneration(int n)
	{
		/*
		 Nur wenn i = 1; i <= n; i++ ist...
		if(n == 0)
		{
			return;
		}
		*/
		
		for(int i = 0; i < n; i++)
		{
			this.computeNextGen();
		}
	}
	
}
