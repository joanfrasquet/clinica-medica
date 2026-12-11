# Clínica médica

Programa de escritorio que lee un CSV de consultas médicas y guarda los especialistas y los pacientes en una base de datos. Después se pueden listar.

Trabajo de clase de 1º de DAW (Programación). Java, Swing, JDBC y SQLite.

![La ventana con la lista de pacientes](captura.png)

## Cómo está hecho

- El mismo paciente sale en varias consultas del CSV. Antes de guardar, un `HashSet` quita los repetidos, y en la base de datos el número SIP es único: importar dos veces el mismo fichero no duplica nada.
- El acceso a la base de datos está en las clases DAO, separado de la ventana.
- Todas las inserciones usan consultas preparadas.
- Si una línea del CSV no tiene seis campos, la importación se para y avisa antes de guardar nada.

Los datos del CSV son inventados.

## Ponerlo en marcha

Hace falta Java 25 y Maven. Desde la carpeta del proyecto:

```
mvn compile exec:java -Dexec.mainClass=main.Main
```

La base de datos `clinica.db` se crea sola al abrir el programa.
