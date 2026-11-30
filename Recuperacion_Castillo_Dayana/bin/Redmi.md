Responde cada pregunta en 3 a 6 líneas. Al final de cada respuesta escribe
Fuente y el enlaceque usaste.
1.
¿Qué es un paquete (package) en Java y por qué los programadores agrupan sus clases enpaquetes? Menciona tres razones.
   Un paquete <java> nos sirve para agrupar clases que tienen algo en común, para que estas tengan su propio espacio y se puedan almacenar los codigos de manera más amigable.
  1.Una de de las razones es para evitar el conflicto entre los nombres de las clases.
  2. Al agrupar mantenemos un orden y una estructura que resulta más cómoda para trabajar.
  3. Al crear una biblioteca podemos volvel a ocupar muy facilmente las bibliotecas despues, a lo que me refiero es que se pueden importar de manera más sencilla.
  https://www-w3schools-com.translate.goog/java/java_packages.asp?_x_tr_sl=en&_x_tr_tl=es&_x_tr_hl=es&_x_tr_pto=tc
2.
¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio? Da unejemplo de cada uno tomado del código base.
 1. La bliblioteca estandar es aquella que ya tiene herramientas listas sin tener que programarlas desde cero
  Ejemplo de una biblioteca ya creada: Math.sqrt(numero);

  2. la blioteca propia es aquella que se crea desde un inicio. esta no viene preestablecida y toca programar desde cero.
   Aqui un ejemplo de una biblioteca propia: package bibliotecas;
   https://www-w3schools-com.translate.goog/java/java_packages.asp?_x_tr_sl=en&_x_tr_tl=es&_x_tr_hl=es&_x_tr_pto=tc

3.
¿Por qué Math y String no necesitan import, pero Arrays, Random y LocalDate sí lonecesitan?
 1. Math y String: Pertenecen al paquete java.lang, que es el paquete básico y fundamental de Java. Java lo importa automáticamente en todos los programas sin que tengas que escribirlo.
 2. Arrays, Random y LocalDate: Están guardados en otros paquetes más específicos (java.util y java.time). Como no se usan en todos los programas, Java te pide que los llames con import para mantener el código ligero.

4.
¿Qué significa que un método sea public static? ¿Por qué podemos escribir Matematicas.sumar(2, 3 sin crear nada antes?
• public: Significa que el método es visible y se puede usar desde cualquier otra clase o paquete del proyecto.
• static: Significa que el método le pertenece directamente a la clase (Matematicas) y no a un objeto individual.
• Por qué no creamos nada antes: Gracias a la palabra static, no necesitas crear un objeto con new Matematicas(). Puedes llamar al método directamente usando el nombre de la clase (Matematicas.sumar(...)), igual que haces con Math.sqrt(...).
