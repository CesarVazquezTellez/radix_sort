¿Qué es Radix Sort?
Radix Sort es un algoritmo de ordenamiento no comparativo que ordena números procesándolos dígito por dígito, desde el dígito menos significativo hasta el más significativo (LSD - Least Significant Digit). Utiliza Counting Sort como subrutina estable para ordenar por cada posición de dígito.
Características Importantes:

Complejidad temporal: O(d × (n + k))

d = número de dígitos del número máximo
n = cantidad de elementos
k = rango de dígitos (0-9 para base decimal = 10)


Complejidad espacial: O(n + k) - requiere arreglos auxiliares
Tipo de algoritmo: No comparativo (no compara elementos entre sí)
Estabilidad: Estable - mantiene el orden relativo de elementos iguales
Base: Normalmente base 10 (decimal), pero puede usar otras bases

Ventajas:

Muy eficiente para números enteros con rango conocido
Complejidad lineal cuando d es constante: O(n)
No usa comparaciones (evita el límite teórico O(n log n))
Predecible y consistente en rendimiento

Desventajas:

Requiere memoria adicional significativa
Solo funciona bien con enteros o strings
Menos eficiente con números de muchos dígitos
No es in-place


Funcionamiento del Código
Este programa implementa Radix Sort (LSD) usando Counting Sort estable:
1. Lectura de datos (readNumbersFromFile)

Lee números desde un archivo de texto
Permite múltiples números por línea separados por espacios
Convierte la lista a un arreglo de enteros

2. Encontrar el máximo (getMax)

Recorre el arreglo para encontrar el número más grande
Este valor determina cuántas pasadas (dígitos) se necesitan

3. Algoritmo Radix Sort (radixSort)
java   for (int exp = 1; max / exp > 0; exp *= 10)

exp representa la posición del dígito: 1 (unidades), 10 (decenas), 100 (centenas), etc.
Itera mientras existan dígitos en el número máximo
En cada iteración, llama a countingSort() para ordenar por ese dígito específico

4. Counting Sort por dígito (countingSort)
Paso A: Contar frecuencias
java   int digit = (num / exp) % 10;
   count[digit]++;

Extrae el dígito en la posición exp
Cuenta cuántos números tienen cada dígito (0-9)

Paso B: Acumular posiciones
java   count[i] += count[i - 1];
```
   - Transforma las frecuencias en posiciones finales

   **Paso C: Construir arreglo ordenado**
   - Recorre el arreglo **de derecha a izquierda** (para mantener estabilidad)
   - Coloca cada elemento en su posición correcta según el dígito actual
   - Decrementa el contador

   **Paso D: Copiar resultado**
   - Copia el arreglo ordenado de vuelta al original

### 5. **Escritura de resultados** (`writeNumbersToFile`)
   - Escribe cada número ordenado en una línea separada

---

## Prueba de Escritorio (Ejemplo Manual)

### Datos de entrada:
**Archivo de entrada**: `datos.txt`
```
170 45 75 90 802 24 2 66
```

**Arreglo inicial**:
```
[170, 45, 75, 90, 802, 24, 2, 66]
```

---

### **PASO 1: Encontrar el máximo**

`getMax()` retorna: **802** (3 dígitos)

Por lo tanto, necesitamos **3 pasadas** (unidades, decenas, centenas)

---

### **ITERACIÓN 1: Ordenar por UNIDADES** (exp = 1)

**Extraer dígitos de unidades**:
```
170 → (170 / 1) % 10 = 0
45  → (45 / 1) % 10  = 5
75  → (75 / 1) % 10  = 5
90  → (90 / 1) % 10  = 0
802 → (802 / 1) % 10 = 2
24  → (24 / 1) % 10  = 4
2   → (2 / 1) % 10   = 2
66  → (66 / 1) % 10  = 6
```

**Contar frecuencias**:
```
Dígito:  0   1   2   3   4   5   6   7   8   9
Count:  [2,  0,  2,  0,  1,  2,  1,  0,  0,  0]
         ↑       ↑       ↑   ↑   ↑
       170,90  802,2   24  45,75  66
```

**Acumular posiciones**:
```
count[0] = 2
count[1] = 2 + 0 = 2
count[2] = 2 + 2 = 4
count[3] = 4 + 0 = 4
count[4] = 4 + 1 = 5
count[5] = 5 + 2 = 7
count[6] = 7 + 1 = 8
```

**Construir arreglo ordenado** (recorrer de derecha a izquierda):
```
66 → dígito=6, pos=count[6]-1=7 → output[7]=66
2  → dígito=2, pos=count[2]-1=3 → output[3]=2
24 → dígito=4, pos=count[4]-1=4 → output[4]=24
802→ dígito=2, pos=count[2]-1=2 → output[2]=802
90 → dígito=0, pos=count[0]-1=1 → output[1]=90
75 → dígito=5, pos=count[5]-1=6 → output[6]=75
45 → dígito=5, pos=count[5]-1=5 → output[5]=45
170→ dígito=0, pos=count[0]-1=0 → output[0]=170
```

**Resultado después de unidades**:
```
[170, 90, 802, 2, 24, 45, 75, 66]
```

---

### **ITERACIÓN 2: Ordenar por DECENAS** (exp = 10)

**Extraer dígitos de decenas**:
```
170 → (170 / 10) % 10 = 7
90  → (90 / 10) % 10  = 9
802 → (802 / 10) % 10 = 0
2   → (2 / 10) % 10   = 0
24  → (24 / 10) % 10  = 2
45  → (45 / 10) % 10  = 4
75  → (75 / 10) % 10  = 7
66  → (66 / 10) % 10  = 6
```

**Contar frecuencias**:
```
Dígito:  0   1   2   3   4   5   6   7   8   9
Count:  [2,  0,  1,  0,  1,  0,  1,  2,  0,  1]
       802,2    24      45      66 170,75    90
```

**Acumular y construir...**

**Resultado después de decenas**:
```
[802, 2, 24, 45, 66, 170, 75, 90]
```

---

### **ITERACIÓN 3: Ordenar por CENTENAS** (exp = 100)

**Extraer dígitos de centenas**:
```
802 → (802 / 100) % 10 = 8
2   → (2 / 100) % 10   = 0
24  → (24 / 100) % 10  = 0
45  → (45 / 100) % 10  = 0
66  → (66 / 100) % 10  = 0
170 → (170 / 100) % 10 = 1
75  → (75 / 100) % 10  = 0
90  → (90 / 100) % 10  = 0
```

**Contar frecuencias**:
```
Dígito:  0   1   2   3   4   5   6   7   8   9
Count:  [6,  1,  0,  0,  0,  0,  0,  0,  1,  0]
       6nums 170                            802
```

**Resultado final**:
```
[2, 24, 45, 66, 75, 90, 170, 802]
```

---

### Resultado Final:

**Archivo de salida**: `resultado.txt`
```
2
24
45
66
75
90
170
802
```

---

## Visualización del Proceso
```
Arreglo original:  [170, 45, 75, 90, 802, 24, 2, 66]

┌─────────────────────────────────────────────────┐
│ PASADA 1: Ordenar por UNIDADES                  │
│ [170, 90, 802, 2, 24, 45, 75, 66]               │
│  ↑    ↑    ↑   ↑   ↑   ↑   ↑   ↑                │
│  0    0    2   2   4   5   5   6                │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│ PASADA 2: Ordenar por DECENAS                   │
│ [802, 2, 24, 45, 66, 170, 75, 90]               │
│   ↑   ↑   ↑   ↑   ↑    ↑   ↑   ↑                │
│   0   0   2   4   6    7   7   9                │
└─────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────┐
│ PASADA 3: Ordenar por CENTENAS                  │
│ [2, 24, 45, 66, 75, 90, 170, 802]               │
│  ↑  ↑   ↑   ↑   ↑   ↑    ↑    ↑                 │
│  0  0   0   0   0   0    1    8                 │
└─────────────────────────────────────────────────┘

Arreglo ordenado:  [2, 24, 45, 66, 75, 90, 170, 802]