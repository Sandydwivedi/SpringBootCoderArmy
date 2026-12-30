package com.Sandy.Spring_Hibernate_internals.model;

import jakarta.persistence.AttributeConverter;

public class BooleanToStringConvertor implements
        AttributeConverter<Boolean,String> {

    @Override
    public String convertToDatabaseColumn(Boolean attribute) {
        if(attribute==null) return null;

        return attribute==true?"YES":"NO";
    }

    @Override
    public Boolean convertToEntityAttribute(String dbData) {

        if(dbData==null) return null;

       return "YES".equals(dbData);
    }
}
