// Lista de palabras prohibidas
const forbiddenWords = [
    "sexo","sexual","coger","follar","chingar","verga","pito","pene","vagina",
    "ano","culo","trasero","tetas","chichis","senos","pechos","nalgas",
    "polla","cabrón","puto","puta"
  ];
  
  // Función que valida si un texto contiene palabras prohibidas
  function containsForbiddenWords(text) {
    const lowerText = text.toLowerCase();
    return forbiddenWords.some(word => lowerText.includes(word));
  }
  
  // Esperar a que el DOM esté completamente cargado
  document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("surveyForm");
    const errorMsg = document.getElementById("errorMsg");
  
    form.addEventListener("submit", async function(e) {
      e.preventDefault(); // evita que se envíe automáticamente
  
      let inputs = form.querySelectorAll("input[type=text], textarea");
      errorMsg.textContent = "";
  
      // Validar cada campo de texto
      for (let input of inputs) {
        if (containsForbiddenWords(input.value)) {
          errorMsg.textContent = "⚠️ Tu respuesta contiene palabras no permitidas.";
          input.focus();
          return; // se corta el envío
        }
      }
  
      // Si pasa la validación, enviar los datos al backend
      const data = {
        p1: document.getElementById("p1").value,
        p2: document.getElementById("p2").value,
        p3: document.getElementById("p3").value,
        p4: parseInt(document.getElementById("p4").value),
        p5: document.getElementById("p5").value,
        p6: document.getElementById("p6").value,
        p7: document.getElementById("p7").value,
        p8: document.getElementById("p8").value,
        p9: document.getElementById("p9").value,
        p10: parseInt(document.getElementById("p10").value),
      };
  
      try {
        const response = await fetch("https://api.saboreswierd1.com/guardarEncuesta", { 
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(data)
        });
  
        const result = await response.json();
        alert(result.message);
        form.reset();
      } catch (error) {
        errorMsg.textContent = "❌ Error al enviar la encuesta. Intenta de nuevo.";
        console.error(error);
      }
    });
  });
  