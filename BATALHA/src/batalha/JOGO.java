package batalha;

public class JOGO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("=== BATALHA INICIADA ===\n");

        PERSONAGEM artemis = new PERSONAGEM("Artemis", 30, 12, 4);
        PERSONAGEM goblin = new PERSONAGEM("Goblin", 20, 8, 2);

        POCAO pocaoPequena = new POCAO("Poção Pequena", 10);

        boolean goblinUsouPocaoNoTurno = false;

        while (artemis.estaVivo() && goblin.estaVivo()) {
            
            // Turno do Artemis
            artemis.atacar(goblin);
            System.out.println(artemis.getNome() + " ataca " + goblin.getNome());
            System.out.println(goblin.getNome() + " possui " + goblin.getVida() + " de vida\n");

            if (!goblin.estaVivo()) {
                break;
            }

            // Turno do Goblin
            goblin.atacar(artemis);
            System.out.println(goblin.getNome() + " ataca " + artemis.getNome());
            System.out.println(artemis.getNome() + " possui " + artemis.getVida() + " de vida\n");

            if (!artemis.estaVivo()) {
                break;
            }

            if (goblin.getVida() <= 10 && !goblinUsouPocaoNoTurno) {
                goblin.usarPocao(pocaoPequena);
                System.out.println(goblin.getNome() + " possui " + goblin.getVida() + " de vida\n");
                goblinUsouPocaoNoTurno = true;
                
                goblin.usarPocao(pocaoPequena); 
            }
        }

        System.out.println("=== FIM DA BATALHA ===");
        
        if (artemis.estaVivo()) {
            System.out.println("Vencedor: " + artemis.getNome());
        } else {
            System.out.println("Vencedor: " + goblin.getNome());
            
        }
	}
}
