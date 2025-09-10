import React, { useContext } from 'react';
import Modal from 'react-modal';
import { Button, Carousel } from 'react-bootstrap';
import { ProductContext } from '../context/ProductContext';

Modal.setAppElement('#root'); // For accessibility

const ProductModal = () => {
  const { selectedProduct, setSelectedProduct } = useContext(ProductContext);

  if (!selectedProduct) return null;

  return (
    <Modal
      isOpen={!!selectedProduct}
      onRequestClose={() => setSelectedProduct(null)}
      contentLabel="Product Details"
      className="modal-dialog modal-lg"
    >
      <Modal.Header closeButton>
        <Modal.Title>{selectedProduct.title}</Modal.Title>
      </Modal.Header>
      <Modal.Body>
        <p>{selectedProduct.description}</p>
        <p><strong>Price:</strong> ${selectedProduct.price}</p>
        <p><strong>Discount:</strong> {selectedProduct.discountPercentage}%</p>
        <p><strong>Rating:</strong> {selectedProduct.rating}</p>
        <p><strong>Stock:</strong> {selectedProduct.stock}</p>
        <p><strong>Brand:</strong> {selectedProduct.brand}</p>
        <p><strong>Category:</strong> {selectedProduct.category}</p>
        {selectedProduct.images && (
          <Carousel>
            {selectedProduct.images.map((img, index) => (
              <Carousel.Item key={index}>
                <img className="d-block w-100" src={img} alt={`Product image ${index + 1}`} />
              </Carousel.Item>
            ))}
          </Carousel>
        )}
      </Modal.Body>
      <Modal.Footer>
        <Button variant="secondary" onClick={() => setSelectedProduct(null)}>
          Close
        </Button>
      </Modal.Footer>
    </Modal>
  );
};

export default ProductModal;