package game.src.gerenciadores.escutadores;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

import game.src.componentes.externos.Saida;
import game.src.componentes.objetos.Projetil;
import game.src.componentes.objetos.interativos.ItemColetavel;
import game.src.componentes.objetos.personagens.PersonagemAtaque;
import game.src.componentes.objetos.personagens.PersonagemEscudo;
import game.src.componentes.objetos.personagens.PersonagemJogavel;
import game.src.componentes.objetos.personagens.inimigos.Inimigo;
import game.src.componentes.objetos.terrenos.Terreno;
import game.src.gerenciadores.FiltrosColisoes;

public class EscutadorContatos implements ContactListener {

        @Override
        public void endContact(Contact contact) {
                Fixture fixtureA = contact.getFixtureA();
                Fixture fixtureB = contact.getFixtureB();

                Body corpoA = fixtureA.getBody();
                Body corpoB = fixtureB.getBody();

                // Verifica se ambos têm UserData
                if (corpoA.getUserData() != null && corpoB.getUserData() != null) {

                        Object userA = corpoA.getUserData();
                        Object userB = corpoB.getUserData();

                        boolean colisaoSaida = (userA instanceof Saida && userB instanceof PersonagemJogavel) ||
                                        (userB instanceof Saida && userA instanceof PersonagemJogavel);

                        if (colisaoSaida) {
                                processarSaida(userA, userB, false);
                        }
                }
        }

	@Override
	public void beginContact(Contact contact) {
		Fixture fixtureA = contact.getFixtureA();
		Fixture fixtureB = contact.getFixtureB();

		Body corpoA = fixtureA.getBody();
		Body corpoB = fixtureB.getBody();

// Resolve UserData primeiro no body e, se necessário, no fixture.
        Object userA = corpoA.getUserData() != null ? corpoA.getUserData() : fixtureA.getUserData();
        Object userB = corpoB.getUserData() != null ? corpoB.getUserData() : fixtureB.getUserData();

        if (userA != null && userB != null) {

			boolean colisaoJogadorInimigo = (userA instanceof PersonagemJogavel && userB instanceof Inimigo)
					||
					(userB instanceof PersonagemJogavel && userA instanceof Inimigo);

			if (colisaoJogadorInimigo) {
				processarColisaoJogadorInimigo(userA, userB, contact);
			}

			boolean colisaoJogadorItem = (userA instanceof PersonagemJogavel
					&& userB instanceof ItemColetavel) ||
					(userB instanceof PersonagemJogavel && userA instanceof ItemColetavel);
			if (colisaoJogadorItem) {
				processarColisaoJogadorItem(userA, userB);
			}

			boolean colisaoInimigoProjetil = (userA instanceof Inimigo && userB instanceof Projetil) ||
					(userB instanceof Inimigo && userA instanceof Projetil);
			if (colisaoInimigoProjetil) {
				processarColisaoInimigoProjetil(userA, userB);
			}

			boolean colisaoMapaProjetil = (userA instanceof Terreno && userB instanceof Projetil) ||
					(userB instanceof Terreno && userA instanceof Projetil);
			if (colisaoMapaProjetil) {
				processarColisaoMapaProjetil(userA, userB);
			}

			boolean colisaoJogadorProjetil = (userA instanceof PersonagemJogavel && userB instanceof Projetil) ||
					(userB instanceof PersonagemJogavel && userA instanceof Projetil);
			if (colisaoJogadorProjetil) {
				processarColisaoJogadorProjetil(userA, userB);
			}

			boolean colisaoSaida = (userA instanceof Saida && userB instanceof PersonagemJogavel) ||
					(userB instanceof Saida && userA instanceof PersonagemJogavel);

			if (colisaoSaida) {
				processarSaida(userA, userB, true);
			}
		}
	}

	@Override
	public void postSolve(Contact contact, ContactImpulse impulse) {

	}

	@Override
	public void preSolve(Contact contact, Manifold oldManifold) {

	}

	private void processarColisaoJogadorInimigo(Object userA, Object userB,
			com.badlogic.gdx.physics.box2d.Contact contact) {
		Inimigo inimigo = userA instanceof Inimigo ? (Inimigo) userA
				: (userB instanceof Inimigo ? (Inimigo) userB : null);
		PersonagemJogavel jogador = userA instanceof PersonagemJogavel ? (PersonagemJogavel) userA
				: (userB instanceof PersonagemJogavel ? (PersonagemJogavel) userB : null);
		Fixture fixtureJogador = contact.getFixtureA().getBody().getUserData() instanceof PersonagemJogavel
				? contact.getFixtureA()
				: contact.getFixtureB();
		if (inimigo != null) {
			if (jogador instanceof PersonagemAtaque) {
				PersonagemAtaque jogadorAtaque = (PersonagemAtaque) jogador;
				if (jogadorAtaque.getAtacando()) {
					inimigo.perderVida();
					return;
				}
			}
			if (jogador instanceof PersonagemEscudo) {
				PersonagemEscudo jogadorEscudo = (PersonagemEscudo) jogador;
				if (!jogadorEscudo.escudoLevantado()
						&& fixtureJogador.getFilterData().categoryBits == FiltrosColisoes.ESCUDO) {
					inimigo.perderVida();
					return;
				}
			}
			if (jogador != null) {
				jogador.serAtingido();
			}
		}
	}

	private void processarColisaoJogadorItem(Object userA, Object userB) {
		ItemColetavel item = userA instanceof ItemColetavel ? (ItemColetavel) userA
				: (userB instanceof ItemColetavel ? (ItemColetavel) userB : null);
		PersonagemJogavel jogador = userA instanceof PersonagemJogavel
				? (PersonagemJogavel) userA
				: (userB instanceof PersonagemJogavel ? (PersonagemJogavel) userB
						: null);

		if (jogador != null && item != null && !item.isColetado()) {
			jogador.coletarItem(item);
		}
	}

	private void processarColisaoInimigoProjetil(Object userA, Object userB) {
		Inimigo inimigo = userA instanceof Inimigo ? (Inimigo) userA
				: (userB instanceof Inimigo ? (Inimigo) userB : null);
		Projetil projetil = userA instanceof Projetil ? (Projetil) userA
				: (userB instanceof Projetil ? (Projetil) userB : null);

		if (inimigo != null && projetil != null) {
			if (projetil.getTime()) {
				projetil.marcarParaSumir();
				inimigo.perderVida();
			}
		}
	}

	private void processarColisaoMapaProjetil(Object userA, Object userB) {
		Terreno mapa = userA instanceof Terreno ? (Terreno) userA
				: (userB instanceof Terreno ? (Terreno) userB : null);
		Projetil projetil = userA instanceof Projetil ? (Projetil) userA
				: (userB instanceof Projetil ? (Projetil) userB : null);

		if (mapa != null && projetil != null) {
			projetil.marcarParaSumir();
		}
	}

	private void processarColisaoJogadorProjetil(Object userA, Object userB) {
		PersonagemJogavel jogador = userA instanceof PersonagemJogavel
				? (PersonagemJogavel) userA
				: (userB instanceof PersonagemJogavel ? (PersonagemJogavel) userB
						: null);
		Projetil projetil = userA instanceof Projetil ? (Projetil) userA
				: (userB instanceof Projetil ? (Projetil) userB : null);

		if (jogador != null && projetil != null) {
			if (!projetil.getTime()) {
				projetil.marcarParaSumir();
				jogador.serAtingido();
			}
		}
	}

        private void processarSaida(Object userA, Object userB, boolean entrou) {
                Saida saida = userA instanceof Saida ? (Saida) userA
                                : (userB instanceof Saida ? (Saida) userB : null);
                PersonagemJogavel jogador = userA instanceof PersonagemJogavel
                                ? (PersonagemJogavel) userA
                                : (userB instanceof PersonagemJogavel ? (PersonagemJogavel) userB
                                                : null);

                if (saida != null && jogador != null) {
                        if (entrou) {
                                saida.adicionarPlayer(jogador);
                        }else {
                                saida.retirarPlayer(jogador);
                        }
                }
        }
}