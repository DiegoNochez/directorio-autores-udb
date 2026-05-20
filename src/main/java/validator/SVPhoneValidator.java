package validator;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator("svPhoneValidator")
public class SVPhoneValidator implements Validator<String> {

    // Formato válido: ####-#### con prefijos 2, 3, 6 o 7 (estándar El Salvador)
    private static final String PHONE_REGEX = "^[2367]\\d{3}-\\d{4}$";

    @Override
    public void validate(FacesContext context, UIComponent component, String value)
            throws ValidatorException {

        // Si el campo está vacío, la validación de required lo maneja
        if (value == null || value.trim().isEmpty()) {
            return;
        }

        // Si no cumple el formato, lanzar error
        if (!value.trim().matches(PHONE_REGEX)) {
            FacesMessage message = new FacesMessage(
                FacesMessage.SEVERITY_ERROR,
                "Teléfono inválido",
                "El número debe tener el formato ####-#### y comenzar con 2, 3, 6 o 7. Ejemplo: 2250-5555"
            );
            throw new ValidatorException(message);
        }
    }
}