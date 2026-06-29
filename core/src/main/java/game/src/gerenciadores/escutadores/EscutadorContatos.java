package game.src.gerenciadores.escutadores;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

import game.src.componentes.objetos.Projetil;
import game.src.componentes.objetos.interativos.ItemColetavel;
import game.src.componentes.objetos.personagens.PersonagemJogavel;
import game.src.componentes.objetos.personagens.inimigos.Inimigo;

public class EscutadorContatos implements ContactListener {

    @Override
    public void endContact(Contact contact) {
    }

    @Override
    public void beginContact(Contact contact) {
        Fixture fixtureA = contact.getFixtureA();
        Fixture fixtureB = contact.getFixtureB();

        Body corpoA = fixtureA.getBody();
        Body corpoB = fixtureB.getBody();

        // Verifica se ambos têm UserData
        if (corpoA.getUserData() != null && corpoB.getUserData() != null) {

            Object userA = corpoA.getUserData();
            Object userB = corpoB.getUserData();

            // Checa se é uma colisão entre Jogador e Inimigo
            boolean colisaoJogadorInimigo = (userA instanceof PersonagemJogavel && userB instanceof Inimigo) ||
                    (userB instanceof PersonagemJogavel && userA instanceof Inimigo);

            if (colisaoJogadorInimigo) {

                System.out.println("colidiu");

                PersonagemJogavel jogador = null;
                if (userA instanceof PersonagemJogavel) {
                    jogador = (PersonagemJogavel) userA;
                } else if (userB instanceof PersonagemJogavel) {
                    jogador = (PersonagemJogavel) userB;
                }

                // if(jogador instanceof PersonagemEscudo) {
                // PersonagemEscudo jogadorEscudo = (PersonagemEscudo) jogador;
                // if(jogadorEscudo.isDefendendo()) {
                // return;
                // }
                // }

                if (jogador != null) {
                    jogador.serAtingido();
                }
            }

            boolean colisaoJogadorItem = (userA instanceof PersonagemJogavel && userB instanceof ItemColetavel) ||
                    (userB instanceof PersonagemJogavel && userA instanceof ItemColetavel);
            if (colisaoJogadorItem) {
                ItemColetavel item = null;
                PersonagemJogavel jogador = null;
                if (userA instanceof ItemColetavel) {
                    item = (ItemColetavel) userA;
                    jogador = (PersonagemJogavel) userB;
                } else if (userB instanceof ItemColetavel) {
                    item = (ItemColetavel) userB;
                    jogador = (PersonagemJogavel) userA;
                }

                if (jogador != null && item != null && !item.isColetado()) {
                    final PersonagemJogavel j = jogador;
                    final ItemColetavel i = item;
                    // guarda para processar fora do step do Box2D
                    Gdx.app.postRunnable(new Runnable() {
                        @Override
                        public void run() {
                            j.coletarItem(i);
                        }
                    });
                }
            }
            boolean colisaoInimigoProjetil = (userA instanceof Inimigo && userB instanceof Projetil) ||
                    (userB instanceof Inimigo && userA instanceof Projetil);
            if (colisaoInimigoProjetil) {
                Inimigo inimigo = userA instanceof Inimigo ? (Inimigo) userA : (userB instanceof Inimigo ? (Inimigo) userB : null);
                Projetil projetil = userA instanceof Projetil ? (Projetil) userA : (userB instanceof Projetil ? (Projetil) userB : null);

                if (inimigo != null && projetil != null) {
                    projetil.marcarParaSumir();
                    inimigo.perderVida();
                }
            }
        }
    }

    @Override
    public void postSolve(Contact contact, ContactImpulse impulse) {
    }

    @Override
    public void preSolve(Contact contact, Manifold oldManifold) {

    }
}