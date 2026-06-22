package br.edu.ifsc.pps.gv;

import br.edu.ifsc.pps.gv.entities.Flight;
import br.edu.ifsc.pps.gv.exceptions.InvalidEntityException;
import br.edu.ifsc.pps.gv.facade.FlightFacade;

public class Program {

	public static void main(String[] args) throws InvalidEntityException {
		FlightFacade facade = new FlightFacade();
		
		Flight flight = new Flight.Builder()
				.withNumber("G3 1500")
				.withCompany("GOL")
				.withFrom("Guarulhos (GRU)")
				.withTo("Navegantes (NVT")
				.withCapacity(180)
				.build();
		
		facade.insert(flight);
		
		
	}
}
