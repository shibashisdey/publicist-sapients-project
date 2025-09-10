import { render, screen } from '@testing-library/react';
import ProductList from './ProductList';
import { ProductProvider } from '../context/ProductContext';

test('renders loading spinner when loading', () => {
  render(
    <ProductProvider>
      <ProductList />
    </ProductProvider>
  );
  // Assuming initial loading state is true, but we can mock it if needed
  // For simplicity, test for text or elements
  expect(screen.getByText(/Loading/i)).toBeInTheDocument(); // Adjust based on actual render
});