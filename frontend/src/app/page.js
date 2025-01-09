import { fetchProducts } from '../utils/api';

export default async function Home() {
  const products = await fetchProducts();

  return (
    <div>
      <h1>Liste des Produits Capillaires</h1>
      <ul>
        {products.map((product) => (
          <li key={product.id}>
            <h2>{product.name}</h2>
            <p>{product.description}</p>
            <span>Catégorie : {product.category}</span>
          </li>
        ))}
      </ul>
      <a href="/products/add">Ajouter un produit</a>
    </div>
  );
}
