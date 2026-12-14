# BiblioExpress - Examen Final

**Alumno:** Santiago Balverdi

**Materia:** Programación III

**Fecha:** 14/12/2026

## 1. Materiales disponibles

Resultado: 200 OK. Cuatro materiales disponibles.

![Materiales disponibles](evidencias/01.png)

## 2. Prestamo a socio regular

Resultado: 200 OK. Material prestado correctamente.

![Prestamo regular](evidencias/02.png)

## 3. Prestamo duplicado

Resultado: 409 Conflict.

![Prestamo duplicado](evidencias/03.png)

## 4. Devolucion de socio regular

Resultado: 200 OK. Multa de $500.

![Devolucion regular](evidencias/04.png)

## 5. Prestamo a socio premium

Resultado: 200 OK.

![Prestamo premium](evidencias/05.png)

## 6. Devolucion de socio premium

Resultado: 200 OK. Multa de $250 con descuento del 50%.

![Devolucion premium](evidencias/06.png)

## 7. Devolucion duplicada

Resultado: 409 Conflict.

![Devolucion duplicada](evidencias/07.png)

## 8. Material inexistente

Resultado: 404 Not Found.

![Material inexistente](evidencias/08.png)

## 9. Socio inexistente

Resultado: 404 Not Found.

![Socio inexistente](evidencias/09.png)

## 10. Datos invalidos

Resultado: 400 Bad Request.

![Datos invalidos](evidencias/10.png)

## 11. Devolucion sin atraso

Resultado: 200 OK. Multa de $0.

![Devolucion sin atraso](evidencias/11.png)

## 12. Depuracion de DNI duplicados

Resultado: 200 OK. Se reciben seis DNI y se devuelven cuatro unicos.

![Depuracion de DNI](evidencias/12.png)

## 13. MultaCampania

Resultado: 200 OK. Multa de $300.

![Multa campania](evidencias/13.png)

## 14. MultaFinDeSemana

Resultado: 200 OK. Multa de $700.

![Multa fin de semana](evidencias/14.png)

## Conclusion

Se realizaron 14 pruebas funcionales satisfactorias.

Las estrategias alternativas se probaron modificando temporalmente la estrategia activa en PrestamoService.

La aplicacion utiliza arquitectura en capas, almacenamiento en memoria, herencia, polimorfismo, Strategy, HashMap y HashSet.
