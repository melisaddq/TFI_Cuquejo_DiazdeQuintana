package ar.edu.utn.tupad.sigcoin.domain.enums;

public enum TipoConcepto {
    ALQUILER,
    BONIFICACION, // rebaja o recargo acordado (si es rebaja, importe negativo)
    DIFERENCIA_AJUSTE, // diferenca cuando un ajuste provisorio pasa a definitivo
    INTERES_MORA,
    MULTA_RESCISION,
    OTRO
}
