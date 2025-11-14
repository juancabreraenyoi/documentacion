- @OneToMany y @ManyToOne (Uno a Muchos / Muchos a Uno)
- Concepto: Una entidad se relaciona con múltiples instancias de otra entidad.
- Ejemplo del mundo real: Un departamento tiene muchos empleados, pero cada empleado pertenece a un solo departamento.

Detalles importantes:

- El lado @ManyToOne es SIEMPRE el propietario (tiene la clave foránea)
- El lado @OneToMany usa mappedBy para indicar el campo en la otra entidad
- Es mejor usar List o Set en el lado "Many"