function Carousel_section({ label, description, image, isActive }) {
    return (
        <div className={`carousel-item ${isActive ? 'active' : ''}`} data-bs-interval="5000">
            <img 
                src={image} 
                className="d-block w-100" 
                style={{ height: '450px', objectFit: 'cover' }} 
                alt={label} 
            />
            <div className="carousel-caption d-none d-md-block">
                <h5>{label}</h5>
                <p>{description}</p>
            </div>
        </div>
    )
}

export default Carousel_section