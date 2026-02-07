# Informe de Resultados - Parte I: Productor/Consumidor

## 1. Análisis de CPU: Busy-Wait (Modo Spin)
En la implementación inicial (`BusySpinQueue`), observamos un consumo de CPU extremadamente alto.

**Hallazgos:**
- **Clase causante:** `BusySpinQueue.java`.
- **Razón:** El hilo entra en un bucle `while(true)` preguntando constantemente por el estado de la cola ("espera activa"). El procesador nunca descansa, incluso cuando no hay nada que producir o consumir.

![alt text](image.png)

---

## 2. Solución Eficiente: Monitores (Modo Monitor)
Implementamos la clase `EfficientQueue` (y usamos `BoundedBuffer`) para manejar la sincronización con monitores.

**Mejoras realizadas:**
- Uso de `synchronized` para protección de datos.
- Uso de `wait()`: El hilo libera el CPU y se "duerme" hasta que hay trabajo.
- Uso de `notifyAll()`: Se despierta a los hilos solo cuando es necesario.

**Resultados:**
- El consumo de CPU bajó a niveles cercanos al **0%**.
- Los hilos pasan la mayor parte del tiempo en estado `WAITING`, siendo despertados solo cuando la cola cambia de estado.

![alt text](image-1.png)

---

## 3. Pruebas de Cola Acotada
Validamos el límite de stock con un productor rápido y un consumidor lento.
- El productor se detiene correctamente al alcanzar la `capacity`.
- No hay desbordamiento de memoria ni consumo de CPU innecesario durante la espera.

![alt text](image-2.png)

![alt text](image-3.png)

---

## Cómo ejecutar el proyecto
### Modo Eficiente (Recomendado)
```powershell
mvn exec:java "-Dmode=monitor" "-DprodDelayMs=50" "-DconsDelayMs=1"
```

### Modo Contraejemplo (Busy-Wait)
```powershell
mvn exec:java "-Dmode=spin" "-DprodDelayMs=50" "-DconsDelayMs=1"
```
