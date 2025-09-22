package com.luismontes.projects.exception;

public class ObjectNotFoundException extends RuntimeException {

    private final String entity;
    private final String field;
    private final String value;
    
    
      public ObjectNotFoundException(String entity){
        super("Uno o más registros de " + entity + " no existen");
        this.entity = entity;
        this.field = null;
        this.value = null;
        
       
    }

    public ObjectNotFoundException(String entity, String field, String value) {
        super(entity + " no encontrado con " + field + " = " + value);
        this.entity = entity;
        this.field = field;
        this.value = value;
    }

    public ObjectNotFoundException(String entity, String field, String value, Throwable cause) {
        super(entity + " no encontrado con " + field + " = " + value, cause);
        this.entity = entity;
        this.field = field;
        this.value = value;
    }

    public String getEntity() {
        return entity;
    }

    public String getField() {
        return field;
    }

    public String getValue() {
        return value;
    }
}
