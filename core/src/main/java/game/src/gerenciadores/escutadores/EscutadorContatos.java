package game.src.gerenciadores.escutadores;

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
import game.src.componentes.objetos.terrenos.Terreno;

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

                Inimigo inimigo = userA instanceof Inimigo ? (Inimigo) userA
                        : (userB instanceof Inimigo ? (Inimigo) userB : null);
                PersonagemJogavel jogador = userA instanceof PersonagemJogavel ? (PersonagemJogavel) userA
                        : (userB instanceof PersonagemJogavel ? (PersonagemJogavel) userB : null);

                if (inimigo != null && jogador != null) {
                    jogador.serAtingido();
                }

                // if(jogador instanceof PersonagemEscudo) {
                // PersonagemEscudo jogadorEscudo = (PersonagemEscudo) jogador;
                // if(jogadorEscudo.isDefendendo()) {
                // return;
                // }
                // }
            }

            boolean colisaoJogadorItem = (userA instanceof PersonagemJogavel && userB instanceof ItemColetavel) ||
                    (userB instanceof PersonagemJogavel && userA instanceof ItemColetavel);
            if (colisaoJogadorItem) {

                ItemColetavel item = userA instanceof ItemColetavel ? (ItemColetavel) userA
                        : (userB instanceof ItemColetavel ? (ItemColetavel) userB : null);
                PersonagemJogavel jogador = userA instanceof PersonagemJogavel ? (PersonagemJogavel) userA
                        : (userB instanceof PersonagemJogavel ? (PersonagemJogavel) userB : null);

                if (jogador != null && item != null && !item.isColetado()) {
                    jogador.coletarItem(item);
                }
            }
            boolean colisaoInimigoProjetil = (userA instanceof Inimigo && userB instanceof Projetil) ||
                    (userB instanceof Inimigo && userA instanceof Projetil);
            if (colisaoInimigoProjetil) {

                Inimigo inimigo = userA instanceof Inimigo ? (Inimigo) userA
                        : (userB instanceof Inimigo ? (Inimigo) userB : null);
                Projetil projetil = userA instanceof Projetil ? (Projetil) userA
                        : (userB instanceof Projetil ? (Projetil) userB : null);

                if (inimigo != null && projetil != null) {
                    projetil.marcarParaSumir();
                    inimigo.perderVida();
                }
            }

            boolean colisaoMapaProjetil = (userA instanceof Terreno && userB instanceof Projetil) ||
                    (userB instanceof Terreno && userA instanceof Projetil);
            if (colisaoMapaProjetil) {

                Terreno mapa = userA instanceof Terreno ? (Terreno) userA
                        : (userB instanceof Terreno ? (Terreno) userB : null);
                Projetil projetil = userA instanceof Projetil ? (Projetil) userA
                        : (userB instanceof Projetil ? (Projetil) userB : null);

                if (mapa != null && projetil != null) {
                    projetil.marcarParaSumir();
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