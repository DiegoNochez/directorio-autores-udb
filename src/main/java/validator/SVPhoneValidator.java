package validator;

/**
 * Validador de número telefónico - Estándar El Salvador.
 *
 * Formato esperado: ####-####
 * Prefijos válidos: 2, 3, 6, 7
 * Regex: ^[2367]\d{3}-\d{4}$
 *
 * TODO - Persona 2: Implementar este validador JSF.
 * Pasos:
 *  1. Descomentar @FacesValidator
 *  2. Implementar la interfaz Validator
 *  3. Implementar método validate() con la regex
 *  4. Lanzar ValidatorException si el formato es incorrecto
 *
 * @author Persona 2
 */
// @FacesValidator("svPhoneValidator")
public class SVPhoneValidator {

    // Regex del estándar telefónico de El Salvador
    private static final String PHONE_REGEX = "^[2367]\\d{3}-\\d{4}$";

    // TODO Persona 2: implementar validate()
}