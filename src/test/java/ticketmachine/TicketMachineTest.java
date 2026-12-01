package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}


	@Test 
	// S3 : On imprime pas le ticket si le montant est insuffisant
	void doesntHaveEnoughtMoney(){

		// GIVEN : Une machine vierge avec un ticket à 50 centimes 

		//WHEN : On insère 20 centimes
		machine.insertMoney(PRICE-1);

		//THEN : ticket ne doit pas être imprimé
		assertFalse(machine.printTicket(),"Le ticket n'a pas été imprimé");
	}

	@Test 
	// S4 : On imprime le ticket si le  montant est suffisant
	void HaveEnoughtMoney(){
		//GIVEN : Une machine vierge avec un ticekt à 50 centimes

		//WHEN : On insère 50 centimes
		machine.insertMoney(PRICE);

		//THEN : Le ticket doit être imprimé
		assertTrue(machine.printTicket(), "Le ticket est imprimé");
	}
	@Test 
	//S5 : Lorsque le ticket est imprimé on enlève à la balance le prix du ticket
	void DecreaseMoney(){
		//GIVEN : Une machine vierge avec un ticket à 50 centimes

		//WHEN : On insère 80 centimes
		machine.insertMoney(PRICE + 30);
		machine.printTicket();

		//THEN : On enlève 50 centimes de la balance
		assertEquals(30, machine.getBalance(), "Balance incorrecte");
	}
	@Test 
	//S6 : Lorsque le ticket est imprimé on ajoute à la collecte le prix du ticket
	void AddCollect(){
		//GIVEN : Une machine vierge avec un ticket à 50 centimes

		//WHEN : On insère 80 centimes
		machine.insertMoney(PRICE + 30);
	
		
		//THEN : On vérifie le total avant l'impression
		assertEquals(0,machine.getTotal(),"Le montant doit être à 0");

		//WHEN : On imprime le ticket 
		machine.printTicket();

		//THEN : On vérifie le total après l'impression
		assertEquals(PRICE, machine.getTotal(), "Total incorrect post impression");
	}

	@Test 
	//S7 : Rendre la monnaie
	void returnMoney(){
		//GIVEN : Une machine vierge avec un ticket à 50 centimes

		//WHEN : On insère 80 centimes
		machine.insertMoney(PRICE + 30);
		machine.printTicket();
		
		//THEN : On vérifie que le montant restant et celui du refund()
		assertEquals(30, machine.refund(), "Remboursement incorrect");
	}

	@Test 
	//S8 : Retour balance à 0
	void resetBalance(){
		//GIVEN : Une machine vierge avec un ticket à 50 centimes

		//WHEN : On insère 80 centimes
		machine.insertMoney(PRICE + 30);
		machine.printTicket();
		machine.refund();
		
		//THEN : On vérifie qu'après le refund le montant est bien à 0
		assertEquals(0, machine.getBalance(), "La balance n'est pas à 0");
	}

	@Test 
	//S9 : On peut pas insérer un montant négatif 
	void NegatifBalance(){
		//GIVEN : Une machine vierge avec un ticket à 50 centimes
		//WHEN : On insère -1 centimes
		//THEN : On vérifie qu'après le refund le montant est bien à 0
		assertThrows(IllegalArgumentException.class,() -> machine.insertMoney(-1), "Montant négatif ou null doit lever une IllegalArgumentException");
	}

	@Test 
	//S10 : On peut pas imprimer un ticket négatif
	void NegatifTicket(){
		//GIVEN : Une machine vierge avec un ticket à 50 centimes
		//WHEN : On insère -1 centimes
		//THEN : On vérifie qu'après le refund le montant est bien à 0
		assertThrows(IllegalArgumentException.class,() -> new TicketMachine(-1), "Une machine ne peut aps imprimer un ticket négatif");
	}


}
