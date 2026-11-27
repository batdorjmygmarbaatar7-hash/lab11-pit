package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() { calc = new ScholarshipCalculator(); }

    // ===== B1: starter-iin ijil oroltuud, gevch assertion YAG UTGAAR =====

    @Test
    void letterGrade_typicalScores_returnExactLetters() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    @Test
    void gpa_typicalScores_returnExactAverage() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), 1e-9);   // (4 + 3) / 2
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), 1e-9);   // (2 + 1) / 2
        assertEquals(0.0, calc.gpa(new double[]{40}), 1e-9);       // F = 0
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarship_typicalCases_returnExactPercent() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

    // ===== B2: zaag utguud =====

    @Test
    void letterGrade_boundaries_returnExactLetters() {
        assertEquals("A", calc.letterGrade(90));
        assertEquals("B", calc.letterGrade(89.99));
        assertEquals("B", calc.letterGrade(80));
        assertEquals("C", calc.letterGrade(79.99));
        assertEquals("C", calc.letterGrade(70));
        assertEquals("D", calc.letterGrade(69.99));
        assertEquals("D", calc.letterGrade(60));
        assertEquals("F", calc.letterGrade(59.99));
    }

    @Test
    void letterGrade_rangeLimits_0isF_100isA() {
        assertEquals("F", calc.letterGrade(0));
        assertEquals("A", calc.letterGrade(100));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-0.01));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(100.01));
    }

    @Test
    void gpa_eachLetterSeparately_returnsItsPoints() {
        assertEquals(4.0, calc.gpa(new double[]{95}), 1e-9);
        assertEquals(3.0, calc.gpa(new double[]{85}), 1e-9);
        assertEquals(2.0, calc.gpa(new double[]{75}), 1e-9);
        assertEquals(1.0, calc.gpa(new double[]{65}), 1e-9);
        assertEquals(0.0, calc.gpa(new double[]{30}), 1e-9);
    }

    @Test
    void gpa_mixedLetters_dividesByCount() {
        // 4 + 3 + 2 + 1 + 0 = 10 / 5
        assertEquals(2.0, calc.gpa(new double[]{95, 85, 75, 65, 30}), 1e-9);
        // 4 + 4 + 4 = 12 / 3
        assertEquals(4.0, calc.gpa(new double[]{90, 100, 95}), 1e-9);
    }

    @Test
    void scholarship_boundary_3point8_and_15credits_is100() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.79, 15, false));
        assertEquals(70, calc.scholarship(3.8, 14, false));
    }

    @Test
    void scholarship_boundary_3point4_and_12credits_is70() {
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.39, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));
    }

    @Test
    void scholarship_boundary_3point0_is50() {
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(0, calc.scholarship(2.99, 30, false));
    }

    @Test
    void scholarship_inputLimits_gpa0_gpa4_credits0_areValid() {
        assertEquals(0, calc.scholarship(0.0, 10, false));
        assertEquals(100, calc.scholarship(4.0, 20, false));
        assertEquals(50, calc.scholarship(3.5, 0, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.01, 10, false));
    }

    @Test
    void scholarship_violation_alwaysZero_evenForTopStudent() {
        assertEquals(0, calc.scholarship(4.0, 30, true));
        assertEquals(100, calc.scholarship(4.0, 30, false));
    }
}
