
public class Translator {
	
	String translate;
	
	public boolean isEmpty() {
		return (translate == null);
	}
	
	public void addTranslate(String word, String translate){
		this.translate = translate;
	}
	
	public String translate(String string){
		return this.translate;
	}

}
