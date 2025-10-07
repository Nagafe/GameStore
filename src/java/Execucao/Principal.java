/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Execucao;

import Banco.GameStore;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.EntityTransaction;
public class Principal {
    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("games");
        EntityManager em =  factory.createEntityManager();
        
        /*
        GameStore gs = new GameStore();
        
        gs.setTitulo("Half-Life");
        gs.setPlataforma("PC");
        gs.setDesenvolvedora("Valve");
        gs.setGenero("FPS");
        gs.setAnoLancamento("1998");
            EntityTransaction tx = em.getTransaction();
            tx.begin();
            em.persist(gs);
            tx.commit();
            em.close();
            factory.close();
        
        GameStore gs2 = new GameStore();
        gs2.setTitulo("Fortnite");
        gs2.setPlataforma("XBOX");
        gs2.setDesenvolvedora("EPIC GAMES");
        gs2.setGenero("Battle Royale 3rd Person");
        gs2.setAnoLancamento("2017");
            EntityTransaction tx2 = em.getTransaction();
            tx2.begin();
            em.persist(gs2);
            tx2.commit();
            em.close();
            factory.close();
        */ 
      /*  GameStore gs3 = new GameStore();
        gs3.setTitulo("Grand Theft Auto: San Andreas");
        gs3.setPlataforma("PS 2");
        gs3.setDesenvolvedora("Rockstar Games");
        gs3.setGenero("Mundo Aberto");
        gs3.setAnoLancamento("2004");
            EntityTransaction tx3 = em.getTransaction();
            tx3.begin();
            em.persist(gs3);
            tx3.commit();
            em.close();
            factory.close();*/
      
      GameStore gs4 = new GameStore();
      gs4.setTitulo("Metroid Dread");
      gs4.setPlataforma("Nintendo Switch 2");
      gs4.setDesenvolvedora("Nintendo");
      gs4.setGenero("Ação - Aventura - RPG - Mundo Aberto");
      gs4.setAnoLancamento("2024");
        EntityTransaction tx4 = em.getTransaction();
        tx4.begin();
        em.persist(gs4);
        tx4.commit();
        em.close();
        factory.close();
    }
}
