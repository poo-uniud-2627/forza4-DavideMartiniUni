// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4,
 * partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:»
 * e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 * // Perché: un codice che … farebbe … invece di …
 * 
 * @Test
 *       void unNomeCheDiceIlCaso() {
 *       Forza4 p = new Forza4(); // prepara
 *       … // chiama
 *       assertEquals(…, …); // controlla
 *       }
 *
 *       Non copiate i test di Forza4Test: scrivete i vostri.
 *
 *       Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest
 *       controlla che qui dentro ci
 *       siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia
     * ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // 1
    @Test
    // Perché: un codice che non da al primo turno rosso sbaglia
    void cominciaRosso() {
        Forza4 p = new Forza4(); // prepara
                                 // chiama
        assertEquals(Disco.ROSSO, p.getTurno()); // controlla
    }

    // 2
    // Perché: un codice che da un vincitore a inizio partita sbaglia
    @Test
    void nessunVincitoreIniziale() {
        Forza4 p = new Forza4();          // prepara
                                          // chiama
        assertNull(p.getVincitore());     // controlla
    }

    // 3
    // Perché: un codice che non controlla il limite destro lancerebbe un eccezione
    @Test
    void colonnaSetteNonValida() {
        Forza4 p = new Forza4();             // prepara
                                             // chiama
        assertFalse(p.isValida(7)); // controlla
    }

    // 4
    // Perché: un codice che sovrascrive il disco non è corretto
    @Test
    void dueDischiSopraLAltroNellaColonna2() {
        Forza4 p = new Forza4();          // prepara
        p.gioca(2);
        p.gioca(2);               // chiama
        assertEquals(Disco.ROSSO, p.get(0,2));               // controlla
        assertEquals(Disco.GIALLO, p.get(1,2)); 
    }

    // 5
    // Perché: un codice che non controlla le diagonali non è corretto
    @Test
    void rossoVinceInDiagonaleEFinisceLaPartita() {
        Forza4 p = giocaTutte(new int[] {0,1,1,2,2,3,2,3,4,3,3});          // prepara
        assertEquals(Disco.ROSSO, p.getVincitore());                       // controlla
        assertTrue(p.isFinita());
    }
}
