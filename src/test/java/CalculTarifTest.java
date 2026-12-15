import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    // Chaque ligne : le defaut qu'elle attrape (voir la chasse aux sabotages).
    @ParameterizedTest(name = "zone {0}, {1} ans, etudiant={2} : {3} FCFA")
    @CsvSource({
            "3, 30, false, 600",  // prix zone 3 / cas de reference
            "1, 30, false, 200",  // prix zone 1 (sabotage 1)
            "2, 0, false, 0",     // age 0 accepte, gratuit (sabotage 9 : age <= 0)
            "2, 4, false, 0",     // 4 ans gratuit (sabotage 4 : age < 4)
            "2, 5, false, 400",   // 5 ans plein tarif + prix zone 2 (sabotages 2 et 3)
            "2, 20, true, 300",   // etudiant -25 % (sabotage 7)
            "2, 59, false, 400",  // 59 ans pas senior (sabotage 6)
            "2, 60, true, 200"    // 60 ans etudiant : une seule reduction, la plus forte (sabotages 5 et 8)
    })
    void prixSelonZoneAgeEtStatut(int zone, int age, boolean etudiant, int attendu) {
        assertThat(calcul.prix(zone, age, etudiant)).isEqualTo(attendu);
    }

    @ParameterizedTest(name = "la zone {0} est refusee")
    @ValueSource(ints = {0, 4, -1})
    void zoneInconnueEstRefusee(int zone) {
        assertThatThrownBy(() -> calcul.prix(zone, 30, false))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ageNegatifEstRefuse() {
        assertThatThrownBy(() -> calcul.prix(1, -1, false))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Age negatif : -1");
    }
}
