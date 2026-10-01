# 📺 Java POO · Tienda electrónica

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)

Sistema de inventario y ventas para una tienda de electrónica, construido para aplicar **herencia, sobrescritura de métodos y polimorfismo** en Java.

> Ejercicio del **Bootcamp Full Stack Java (2026)**.

## ✨ Funcionalidades

- Registro de productos (televisores y computadores portátiles) en el inventario.
- Listado del inventario con información específica según el tipo de producto.
- Búsqueda de productos por nombre, sin distinguir mayúsculas.
- Ventas con descuento de stock y aviso cuando el producto está **agotado**.

## 🧠 Conceptos aplicados

- **Herencia:** `Televisor` y `ComputadoraPortatil` extienden `ProductoElectrodomestico`.
- **Sobrescritura (`@Override`)** de `mostrarInformacion()` reutilizando `super`.
- **Polimorfismo:** la tienda maneja una lista de la clase base y cada objeto responde según su tipo.
- **Sobrecarga de constructores** en la clase base.

## 🗂️ Diagrama de clases

```
ProductoElectrodomestico
├── Televisor            (+ tamaño de pantalla, resolución)
└── ComputadoraPortatil  (+ marca, memoria RAM, número de serie)

TiendaElectronica ──► List<ProductoElectrodomestico>
```

## ▶️ Cómo ejecutarlo

Requisitos: JDK 17 o superior.

```bash
git clone https://github.com/evelyntec/java-poo-tienda-electronica.git
cd java-poo-tienda-electronica/src
javac com/Aplicacion.java com/clases/*.java
java com.Aplicacion
```

---

## 👩‍💻 Autora

**Evelyn Álvarez Vásquez** · Técnica en Informática en formación (IPLACEX) · Profesora y Magíster en Didáctica de la Matemática

[![LinkedIn](https://img.shields.io/badge/LinkedIn-profesoraevelyn-0A66C2?logo=linkedin&logoColor=white)](https://www.linkedin.com/in/profesoraevelyn/)
[![GitHub](https://img.shields.io/badge/GitHub-evelyntec-181717?logo=github&logoColor=white)](https://github.com/evelyntec)
[![Web](https://img.shields.io/badge/Web-profesoraevelyn.com-00B8D9?logo=googlechrome&logoColor=white)](https://profesoraevelyn.com)
