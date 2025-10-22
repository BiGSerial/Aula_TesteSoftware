import static org.junit.Assert.*;

import org.junit.Test;


public class TesteTradutor {

	@Test
	public void tradutorSemPalavras() {
		Translator t = new Translator();
		
		assertTrue(t.isEmpty());
	}
	
	@Test
	public void tradutorUmaPalavra() {
		Translator t = new Translator();
		
		t.addTranslate("bom", "good");
		
		assertFalse(t.isEmpty());
		
		assertEquals("good", t.translate("bom"));
	}

}
