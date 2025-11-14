- @ManyToMany (Muchos a Muchos) 
- Concepto: Múltiples instancias de una entidad se relacionan con múltiples instancias de otra.
- Ejemplo del mundo real: Un estudiante puede tomar muchos cursos, y un curso puede tener muchos estudiantes.

Detalles importantes:

- Requiere una tabla intermedia (junction table)
- @JoinTable: define la tabla intermedia y sus columnas
- Un lado es propietario (con @JoinTable), el otro usa mappedBy
- Se recomienda usar Set en lugar de List para evitar duplicados