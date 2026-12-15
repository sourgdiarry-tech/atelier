import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ConversionTest {

    private final Conversion conversion = new Conversion();

    @Test
    void zeroFrancDonneZeroEuro() {
        assertThat(conversion.francsVersEuros(0)).isZero();
    }

    @Test
    void francs655957DonnentMilleEuros() {
        assertThat(conversion.francsVersEuros(655_957))
                .isCloseTo(1000.0, within(0.0001));
    }

    @Test
    void milleFrancsDonnentEnviron1Euro5245() {
        // Essai demande : isEqualTo(1.5245) -> echec :
        //   expected: 1.5245 but was: 1.5244898...   (les decimaux ne se comparent pas a l'egalite)
        assertThat(conversion.francsVersEuros(1000))
                .isCloseTo(1.5245, within(0.0001));
    }

    @Test
    void unMontantNegatifEstConvertiEnMontantNegatif() {
        assertThat(conversion.francsVersEuros(-1000))
                .isCloseTo(-1.5245, within(0.0001));
    }
}
