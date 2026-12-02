document.addEventListener("DOMContentLoaded", () => {
  const formulario = document.querySelector("form");

  formulario.addEventListener("submit", async function (evento) {
    evento.preventDefault();

    const estaciones = [
      // Línea 1 (Amarilla)
      "Talleres", "San Bernabé", "Unidad Modelo", "Aztlán", "Penitenciaría",
      "Alfonso Reyes", "Mitras", "Simón Bolívar", "Hospital", "Edison",
      "Central", "Cuauhtémoc", "Del Golfo", "Félix U. Gómez",
      "Parque Fundidora", "Y Griega", "Eloy Cavazos", "Lerdo de Tejada", "Exposición",

      // Línea 2 (Verde)
      "Sendero", "Santiago Tapia", "San Nicolás", "Anáhuac", "Universidad",
      "Niños Héroes", "Regina", "Gral. Anaya", "Alameda",
      "Fundadores", "Padre Mier", "Gral. I. Zaragoza",

      // Línea 3 (Naranja/Roja)
      "Hospital Metropolitano", "Los Ángeles", "Ruiz Cortines", "Col. Moderna",
      "Metalúrgicos", "Col. Obrera", "Santa Lucía"
    ];

    const origen = document.getElementById("forigen").value.trim();
    const destino = document.getElementById("fdestino").value.trim();
    const tiempo = document.getElementById("textoTema").textContent.trim();

    if (!estaciones.includes(origen) || !estaciones.includes(destino)) {
      window.alert("El origen o el destino introducido no está en el mapa");
      return;
    }

    if (origen === destino) {
      window.alert("Has puesto la misma dirección");
      return;
    }

    const url = `http://localhost:8080/api/ruta?origen=${encodeURIComponent(origen)}&destino=${encodeURIComponent(destino)}&tiempo=${encodeURIComponent(tiempo)}`;

    try {
      const response = await fetch(url);
      if (!response.ok) {
        throw new Error(`Error HTTP: ${response.status}`);
      }
      const n = await response.json();
      console.log("Respuesta de Java:", n);

      const listaCompleta = Array.isArray(n) ? n : (n.estaciones || []);

      // Separar el tiempo total (último elemento) de la lista de estaciones
      const tiempoTotal = listaCompleta[listaCompleta.length - 1];
      const listaEstaciones = listaCompleta.slice(0, -1);

      const lineaInfo = n.linea
        ? `Recorrido por: ${n.linea} · Tiempo: ${tiempoTotal} min`
        : `Total de paradas: ${listaEstaciones.length - 1} · Tiempo: ${tiempoTotal} min`;

      mostrarVentanillaRuta(origen, destino, lineaInfo, listaEstaciones);
    } catch (error) {
      console.error("Error al conectar con Java:", error);
      window.alert("Error al conectar con el servidor Java.");
    }
  });
});

function obtenerEstiloLinea(estacion) {
  const nombre = estacion.trim().toLowerCase();

  const linea1 = [
    "talleres", "san bernabé", "unidad modelo", "aztlán", "penitenciaría",
    "alfonso reyes", "mitras", "simón bolívar", "hospital", "edison",
    "central", "cuauhtémoc", "del golfo", "félix u. gómez",
    "parque fundidora", "y griega", "eloy cavazos", "lerdo de tejada", "exposición"
  ];

  const linea2 = [
    "sendero", "santiago tapia", "san nicolás", "anáhuac", "universidad",
    "niños héroes", "regina", "gral. anaya", "cuauhtémoc", "alameda",
    "fundadores", "padre mier", "gral. i. zaragoza"
  ];

  const linea3 = [
    "hospital metropolitano", "los ángeles", "ruiz cortines", "col. moderna",
    "metalúrgicos", "félix u. gómez", "col. obrera", "santa lucía", "gral. i. zaragoza"
  ];

  const enL1 = linea1.some(e => nombre.includes(e));
  const enL2 = linea2.some(e => nombre.includes(e));
  const enL3 = linea3.some(e => nombre.includes(e));

  // Transbordos (punto bicolor)
  if (enL1 && enL2) return "background: linear-gradient(135deg, #FFD700 50%, #1AAB8A 50%); border-color: #333;";
  if (enL1 && enL3) return "background: linear-gradient(135deg, #FFD700 50%, #fc4108 50%); border-color: #333;";
  if (enL2 && enL3) return "background: linear-gradient(135deg, #1AAB8A 50%, #fc4108 50%); border-color: #333;";

  // Líneas individuales
  if (enL1) return "background-color: #FFD700; border-color: #B8860B;"; // Línea 1: Amarilla
  if (enL2) return "background-color: #1AAB8A; border-color: #0e6b56;"; // Línea 2: Verde
  if (enL3) return "background-color: #fc4108; border-color: #a82800;"; // Línea 3: Naranja/Roja

  return "";
}

function mostrarVentanillaRuta(origen, destino, lineaInfo, estaciones) {
  const modal = document.getElementById("modalRuta");
  const titulo = document.getElementById("tituloRuta");
  const subtitulo = document.getElementById("lineaRuta");
  const contenedor = document.getElementById("contenedorEstaciones");

  titulo.textContent = `De ${origen} a ${destino}`;
  subtitulo.innerHTML = lineaInfo;
  contenedor.innerHTML = "";

  estaciones.forEach((estacion, index) => {
    const paso = document.createElement("div");
    paso.className = "estacion-item";

    const estiloPunto = obtenerEstiloLinea(estacion);
    paso.innerHTML = `<span class="punto" style="${estiloPunto}"></span><span>${estacion}</span>`;

    if (index < estaciones.length - 1) {
      paso.innerHTML += `<span class="linea-conectora"></span>`;
    }

    contenedor.appendChild(paso);
  });

  modal.style.display = "flex";
}

document.addEventListener("click", (e) => {
  const modal = document.getElementById("modalRuta");
  if (e.target.id === "cerrarModal" || e.target === modal) {
    modal.style.display = "none";
  }
});

function cambiarTema() {
  var icono = document.getElementById("iconoTema");
  var texto = document.getElementById("textoTema");

  if (texto.innerText === "Soleado") {
    icono.className = "fas fa-cloud-rain";
    texto.textContent = "LLuvia";
  } else {
    icono.className = "fas fa-sun";
    texto.textContent = "Soleado";
  }
}