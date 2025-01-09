import { NextResponse } from "next/server";

let products = []; // Remplacez par une interaction avec votre base de données

export async function POST(request) {
  const body = await request.json();

  // Validation des données
  if (!body.name || !body.description || !body.category) {
    return NextResponse.json(
      { error: "Tous les champs sont requis." },
      { status: 400 }
    );
  }

  // Ajoutez le produit (remplacez par une logique de base de données)
  const newProduct = {
    id: products.length + 1, // Remplacez par un ID généré par la DB
    ...body,
  };
  products.push(newProduct);

  return NextResponse.json(newProduct, { status: 201 });
}
