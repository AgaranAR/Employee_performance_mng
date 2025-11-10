package com.example.converter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;
import java.math.BigDecimal;

@FacesConverter("salaryConverter")
public class SalaryConverter implements Converter {
    @Override
    public Object getAsObject(FacesContext facesContext, UIComponent uiComponent, String s) {
        if (s == null || s.trim().isEmpty())
            return null;
        try {
            String normalized = s.replaceAll("[, ]", "");
            return new BigDecimal(normalized);
        } catch (Exception ex) {
            throw new javax.faces.convert.ConverterException("Invalid salary format");
        }
    }

    @Override
    public String getAsString(FacesContext facesContext, UIComponent uiComponent, Object o) {
        if (o == null)
            return "";
        return o.toString();
    }
}
