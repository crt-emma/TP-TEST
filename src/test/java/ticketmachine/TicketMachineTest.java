package ticketmachine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
	// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void nImprimePasSiMontantInsuffisant() {
		machine.insertMoney(PRICE - 1);
		assertFalse(machine.printTicket(), "Le ticket ne devrait pas être imprimé");
	}

		@Test
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void imprimerSiMontantSuffisant() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Le ticket devrait être imprimé");
	}

		@Test
	// S5 : quand on imprime un ticket, la balance est décrémentée du prix du ticket
	void balanceDecrementeeApresImpression() {
		// GIVEN une machine vierge
		// WHEN on insère 80 centimes et on imprime un ticket à 50
		machine.insertMoney(80);
		machine.printTicket();
		// THEN il doit rester 80 - 50 = 30 centimes dans la balance
		assertEquals(80 - PRICE, machine.getBalance(), "La balance n'a pas été décrémentée");
	}

		@Test
	// S6 : le montant collecté est mis à jour quand on imprime (pas avant)
	void totalMisAJourSeulementAImpression() {
		// WHEN on insère de l'argent
		machine.insertMoney(PRICE);
		// THEN le total n'a pas encore changé
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer avant l'impression");
		// WHEN on imprime
		machine.printTicket();
		// THEN le total a augmenté du prix du ticket
		assertEquals(PRICE, machine.getTotal(), "Le total doit être mis à jour après l'impression");
	}
		@Test
	// S7 : refund() rend correctement la monnaie
	void refundRendLaMonnaie() {
		machine.insertMoney(80);
		machine.printTicket();          // il reste 30
		assertEquals(80 - PRICE, machine.refund(), "La monnaie rendue est incorrecte");
	}

	@Test
	// S8 : refund() remet la balance à zéro
	void refundRemetBalanceAZero() {
		machine.insertMoney(30);
		machine.refund();
		assertEquals(0, machine.getBalance(), "La balance doit être à zéro après refund");
	}

		@Test
	// S9 : on ne peut pas insérer un montant négatif
	void montantNegatifInterdit() {
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10),
				"Un montant négatif doit lever une exception");
	}

	@Test
	// S10 : on ne peut pas créer de machine avec un prix négatif
	void prixNegatifInterdit() {
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1),
				"Un prix négatif doit lever une exception");
	}
}
