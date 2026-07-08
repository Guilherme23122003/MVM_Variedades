const API_URL = "http://localhost:8080/admin/pedidos";

async function carregarPedidos() {

  try {
    const response = await fetch(API_URL);

    if (!response.ok) {
      throw new Error("Erro HTTP: " + response.status);
    }

    const pedidos = await response.json();

    const tabela = document.getElementById("tabelaPedidos");
    tabela.innerHTML = "";

    if (!pedidos || pedidos.length === 0) {
      tabela.innerHTML = `
        <tr>
          <td colspan="6" class="text-center">Nenhum pedido encontrado</td>
        </tr>
      `;
      return;
    }

    pedidos.forEach(p => {
      tabela.innerHTML += `
        <tr>
          <td>${p.id}</td>
          <td>${p.nomeCliente}</td>
          <td>${p.telefoneCliente}</td>
          <td>${p.status}</td>
          <td>${p.valorTotal ?? "-"}</td>
          <td>${p.dataCriacao ?? "-"}</td>
        </tr>
      `;
    });

  } catch (error) {
    console.error(error);
    alert("Erro ao carregar pedidos");
  }
}

document.addEventListener("DOMContentLoaded", carregarPedidos);