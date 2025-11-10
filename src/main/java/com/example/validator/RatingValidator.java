package com.example.validator;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;

@FacesValidator("ratingValidator")
public class RatingValidator implements Validator {
    @Override
    public void validate(FacesContext facesContext, UIComponent uiComponent, Object o) throws ValidatorException {
        if (o == null)
            return;
        int v;
        try {
            v = Integer.parseInt(o.toString());
        } catch (Exception ex) {
            throw new ValidatorException(new javax.faces.application.FacesMessage("Rating must be a number"));
        }
        if (v < 1 || v > 5)
            throw new ValidatorException(new javax.faces.application.FacesMessage("Rating must be between 1 and 5"));
    }
}
