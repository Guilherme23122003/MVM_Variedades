// BOTÃO COMPRAR → WHATSAPP
function comprar(produto) {

  const numero = "5511974419916";

  const mensagem = `Olá, gostaria de solicitar um orçamento referente ao produto:

Produto: ${produto}`;

  const url = `https://wa.me/${numero}?text=${encodeURIComponent(mensagem)}`;

  window.open(url, "_blank");
}


// FORMULÁRIO → BACKEND SPRING
document.addEventListener("DOMContentLoaded", function () {

  const form = document.getElementById("formulario");

  if (!form) {
    console.error("Formulário não encontrado");
    return;
  }

  form.addEventListener("submit", async function (e) {
    e.preventDefault();

    const nome = document.getElementById("nome").value;
    const telefone = document.getElementById("telefone").value;
    const produto = document.getElementById("produto").value;
    const mensagem = document.getElementById("mensagem").value;

    const data = {
      cliente: {
        nomeCompleto: nome,
        cpfCnpj: "00000000000",
        telefone: telefone,
        endereco: "Não informado"
      },
      itens: [
        {
          nomeProduto: produto,
          quantidade: 1,
          precoUnitario: 0
        }
      ]
    };

    try {
      const response = await fetch("http://localhost:8080/cliente/pedidos/orcamento", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify(data)
      });

      if (!response.ok) {
        throw new Error("Erro HTTP: " + response.status);
      }

      const result = await response.json();

      alert(result.mensagem || "Pedido enviado com sucesso!");

      // só abre WhatsApp se backend devolver link
      if (result.linkWhatsapp) {
        window.open(result.linkWhatsapp, "_blank");
      }

      form.reset();

    } catch (error) {
      console.error(error);
      alert("Erro ao enviar pedido. Verifique o backend.");
    }
  });

});