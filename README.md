SonidoSur Eventos es una empresa de arriendo de equipamiento audiovisual (visual, sonido e iluminación) para eventos y presentaciones. Actualmente registra sus arriendos en planillas sueltas, generando errores de cálculo y pérdida de seguimiento. La aplicación permitirá registrar arriendos asociados a clientes, clasificar automáticamente la gama del equipo según sus especificaciones, gestionar su estado y calcular el valor total del servicio.



Elemento principal, datos comunes y tipos (C1): EquipoAudiovisual (clase abstracta) con código, días (1 a 15) y cantidad (1 a 20). Subtipos: EquipoVisual (pulgadas de 30 a 150; tipoCable en lista HDMI, DP, VGA), EquipoSonido (watts de 100 a 2000; micrófonos de 0 a 10) y EquipoIluminacion (focos de 1 a 20; usaDmx booleano).

Valor calculado y regla de cálculo (C2): Valor total del arriendo (calcularTotal()). Cada tipo tiene un precio base multiplicado por la cantidad de días y cantidad (Visual: $25.000, Sonido: $30.000, Iluminación: $20.000), más un recargo por gama (Entrada: 0%, Media: 15%, Alta: 30%, obtenida por puntaje de sus atributos propios). Además, Sonido suma $2.000 por cada micrófono, y tanto Sonido como Iluminación suman $15.000 * dias si incluyen personal operador.

Comportamiento común (C3): Interfaz OperableEnEvento con los métodos requiereOperador() (consulta booleana) y activarOperador() (habilita el servicio de técnico operador), implementada por EquipoSonido y EquipoIluminacion.

Entidad relacionada y sus datos (C4): Cliente, con rut, nombre y tipo (Persona o Empresa). Un cliente puede tener múltiples arriendos de equipo asociados.

Identificador único (C5): Código con formato EQ- + 3 dígitos . Ejemplos válidos: EQ-101 y EQ-205.

Valores del estado, en orden (C6): Registrado, Arrendado y Devuelto.

Para las variantes (R2 y R3): Máximo 3 arriendos activos por cliente (R2) y capacidad máxima simultánea de 5 equipos visuales, 10 de sonido y 10 de iluminación sin contar los Devuelto (R3).
