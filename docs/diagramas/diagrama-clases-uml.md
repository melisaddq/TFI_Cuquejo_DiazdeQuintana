# Diagrama de Clases UML — Modelo de Dominio SIGCOIN

Este documento contiene la representación UML del modelo de dominio del **Sistema de Gestión Contable Inmobiliaria (SIGCOIN)**.

## Entidades

```mermaid
classDiagram
    class UsuarioEntity {
        +Long id
        +String nombreUsuario
        +String email
        +String passwordHash
        +Rol rol
        +Boolean activo
        +LocalDateTime creadoEn
    }

    class PersonaEntity {
        +Long id
        +TipoDocumento tipoDocumento
        +String numeroDocumento
        +String cuit
        +String nombre
        +String apellido
        +String email
        +String telefono
        +String direccion
        +Boolean activo
        +LocalDateTime creadoEn
        +getNombreCompleto() String
    }

    class InmuebleEntity {
        +Long id
        +String direccion
        +String localidad
        +String provincia
        +String identificacion
        +TipoInmueble tipo
        +EstadoInmueble estado
        +String observaciones
        +LocalDateTime creadoEn
    }

    class InmueblePropietarioEntity {
        +InmueblePropietarioEntityId id
        +BigDecimal porcentaje
    }

    class ContratoEntity {
        +Long id
        +Set~PersonaEntity~ inquilinos
        +Set~PersonaEntity~ garantes
        +LocalDate fechaInicio
        +LocalDate fechaFin
        +Moneda moneda
        +BigDecimal importeInicial
        +BigDecimal importeVigente
        +TipoAjuste tipoAjuste
        +BigDecimal porcentajeAcuerdo
        +Integer periodicidadMeses
        +LocalDate fechaProximoAjuste
        +BigDecimal comisionPorcentaje
        +BigDecimal interesMoraDiario
        +EstadoContrato estado
        +LocalDate fechaRescision
        +ParteRescision rescindidoPor
        +String motivoRescision
        +BigDecimal multa
        +LocalDateTime creadoEn
        +aplicarAjuste(BigDecimal nuevoImporte)
    }

    class TipoIndiceEntity {
        +Long id
        +String nombre
        +Periodicidad periodicidad
        +Boolean activo
        +String descripcion
    }

    class ValorIndiceEntity {
        +Long id
        +LocalDate fecha
        +BigDecimal valor
        +FuenteIndice fuente
        +LocalDateTime cargadoEn
    }

    class AjusteContratoEntity {
        +Long id
        +LocalDate fechaAplicacion
        +BigDecimal importeAnterior
        +BigDecimal porcentaje
        +BigDecimal nuevoImporte
        +Boolean provisorio
        +LocalDateTime creadoEn
    }

    class BonificacionContratoEntity {
        +Long id
        +TipoBonificacion tipo
        +BigDecimal porcentaje
        +BigDecimal monto
        +LocalDate desde
        +LocalDate hasta
        +String motivo
        +LocalDateTime creadoEn
    }

    class LiquidacionEntity {
        +Long id
        +LocalDate periodo
        +LocalDate fechaVencimiento
        +Moneda moneda
        +EstadoLiquidacion estado
        +List~ConceptoLiquidacionEntity~ conceptos
        +LocalDateTime creadoEn
        +agregarConcepto(ConceptoLiquidacionEntity concepto)
        +getTotal() BigDecimal
    }

    class ConceptoLiquidacionEntity {
        +Long id
        +TipoConcepto tipo
        +String descripcion
        +BigDecimal importe
    }

    class PagoEntity {
        +Long id
        +LocalDate fecha
        +BigDecimal importe
        +Moneda moneda
        +BigDecimal tipoCambio
        +MedioDePago medioPago
        +BigDecimal interesCalculado
        +BigDecimal interesCobrado
        +LocalDateTime creadoEn
    }

    class ComprobanteEntity {
        +Long id
        +TipoComprobante tipo
        +Integer puntoVenta
        +Integer numero
        +LocalDateTime fechaEmision
        +BigDecimal importeTotal
        +EstadoComprobante estado
        +String motivoAnulacion
        +anular(String motivo)
    }

    class CajaEntity {
        +Long id
        +String nombre
        +TipoCaja tipo
        +Moneda moneda
        +BigDecimal saldoInicial
        +Boolean activa
    }

    class MovimientoCajaEntity {
        <<inmutable>>
        +Long id
        +TipoMovimiento tipo
        +MedioDePago medioDePago
        +String concepto
        +BigDecimal importe
        +LocalDateTime fechaHora
    }

    class CierreCajaEntity {
        +Long id
        +LocalDate fecha
        +BigDecimal saldoCalculado
        +BigDecimal saldoContado
        +BigDecimal diferencia
        +LocalDateTime cerradoEn
    }

    class SolicitudPagoEntity {
        +Long id
        +String concepto
        +BigDecimal importe
        +PrioridadSolicitud prioridad
        +EstadoSolicitudPago estado
        +LocalDateTime fechaSolicitud
        +LocalDateTime fechaResolucion
        +aprobar()
        +rechazar()
    }

    class ConfiguracionInmobiliariaEntity {
        <<única fila>>
        +Long id
        +BigDecimal comisionPorDefecto
        +BigDecimal interesMoraDiarioPorDefecto
    }

    %% Personas e inmuebles
    PersonaEntity "1" -- "*" InmueblePropietarioEntity : posee
    InmuebleEntity "1" -- "*" InmueblePropietarioEntity : pertenece
    InmuebleEntity "1" <-- "*" ContratoEntity : sujeto a
    ContratoEntity "*" -- "*" PersonaEntity : inquilinos
    ContratoEntity "*" -- "*" PersonaEntity : garantes

    %% Índices y ajustes
    TipoIndiceEntity "0..1" <-- "*" ContratoEntity : ajusta por
    TipoIndiceEntity "1" <-- "*" ValorIndiceEntity : valores
    ContratoEntity "1" <-- "*" AjusteContratoEntity : aplica
    ValorIndiceEntity "0..1" <-- "*" AjusteContratoEntity : valor anterior / nuevo
    AjusteContratoEntity "0..1" <-- "0..1" AjusteContratoEntity : reemplaza provisorio
    ContratoEntity "1" <-- "*" BonificacionContratoEntity : rebajas / recargos

    %% Liquidaciones y pagos
    ContratoEntity "1" <-- "*" LiquidacionEntity : genera
    LiquidacionEntity "1" *-- "*" ConceptoLiquidacionEntity : compone
    LiquidacionEntity "1" <-- "*" PagoEntity : cancela
    PagoEntity "1" <-- "*" ComprobanteEntity : documenta

    %% Tesorería
    UsuarioEntity "0..1" <-- "*" CajaEntity : responsable
    CajaEntity "1" <-- "*" MovimientoCajaEntity : registra
    CajaEntity "1" <-- "*" CierreCajaEntity : arqueo diario
    PagoEntity "0..1" <-- "*" MovimientoCajaEntity : ingreso
    SolicitudPagoEntity "0..1" <-- "*" MovimientoCajaEntity : egreso
    MovimientoCajaEntity "0..1" <-- "0..1" MovimientoCajaEntity : contramovimiento de

    %% Usuarios que registran operaciones
    UsuarioEntity "1" <-- "*" SolicitudPagoEntity : solicita / resuelve
    UsuarioEntity "1" <-- "*" ComprobanteEntity : emite
    UsuarioEntity "1" <-- "*" PagoEntity : registra
    UsuarioEntity "1" <-- "*" LiquidacionEntity : liquida
```

## Reglas del modelo

* **Saldo de caja:** no se guarda; se calcula como `saldoInicial` (o el último cierre) + ingresos − egresos.
* **Movimientos de caja:** son inmutables. Un error se corrige con un contramovimiento.
* **Liquidación:** una sola por contrato y período. Su total es la suma de sus conceptos (las rebajas suman en negativo).
* **Pagos parciales:** una liquidación puede tener varios pagos. El interés por mora se registra en cada pago (calculado y cobrado).
* **Índices:** se guarda el valor en crudo. El ICL se carga por día y el IPC con el día 1 de cada mes; el porcentaje lo calcula la aplicación.
* **Ajustes provisorios:** si el índice todavía no salió, el ajuste queda provisorio y, al confirmarse, la diferencia se agrega como concepto en las liquidaciones afectadas.