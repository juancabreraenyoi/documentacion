- @OneToOne (Uno a Uno)
   Concepto: Una entidad se relaciona con exactamente una instancia de otra entidad.

- Ejemplo del mundo real: Una persona tiene exactamente un pasaporte, y un pasaporte pertenece a exactamente una persona.




- @JoinColumn: indica qué columna contiene la clave foránea (lado propietario)
 
- mappedBy: indica el lado no propietario de la relación
Solo un lado debe tener @JoinColumn, el otro usa mappedBy