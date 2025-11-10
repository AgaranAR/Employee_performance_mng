package com.example.converter;

import com.example.model.Role;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter(forClass = Role.class)
public class RoleConverter implements Converter<Role> {
    @Override
    public Role getAsObject(FacesContext facesContext, UIComponent uiComponent, String s) {
        if (s == null || s.isEmpty())
            return null;
        try {
            return Role.valueOf(s);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String getAsString(FacesContext facesContext, UIComponent uiComponent, Role role) {
        return role == null ? "" : role.name();
    }
}
