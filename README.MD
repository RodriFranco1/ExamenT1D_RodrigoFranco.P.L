- EJERCICIO 1

En este ejercicio hemos usado hilos de manera runnable y threads con exclusion
mutua mediante métodos sincronizados en donde:

// Taquilla mantiene el stock de 20

// Comprador lanza 6 hilos que intentan comprar 2 a 5 entradas cada uno

// el acceso al stock es atomico evitando que el stock baje de 0



- EJERCICIO 2

Usamos linkedList wait() notifyAll() (se uso para despertar de forma segura los hilos al llenarse
y vaciarse) y simulacion de tiempos con sleep

// 2 recepcionistas hacen 12 pedidos y lo depositan al mostrador con un máximo
de 3, si se llenan esperan

// 3 operarios del almacen (por eso solo trabajan "3 en 3") en donde simulan que tardan en trabajar
250 ms a 450 ms


- EJERCICIO 3

Usamos Sockets de red no orientados a conexion (DatagramSocket y packet) y lo guardamos en un
HashMap

// Se levanto un servidor que escuche el 7300 para recibir la elecion de  clientes

// El server analiza y actualiza las puntuaciones del usuario en su HashMap

// Si dices salir sales del programa y si pones cualquier cosa no incluida en las 3 elecciones será 
un voto nulo