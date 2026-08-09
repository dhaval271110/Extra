import React from 'react'

function Movie_card({ image, title, genre, update }) {
    return (
        <div className="col">
            <div className="card movie-card shadow-sm h-100">
                <img src={image} className="card-img-top w-100" style={{ height: '300px', objectFit: 'cover' }} alt="Aladdin" />
                <div className="card-body">
                    <h5 className="card-title">{title}</h5>
                    <h6 className='card-genre'>{genre}</h6>
                </div>
                <div className="card-footer bg-transparent border-top-0">
                    <small className="text-muted">{update}</small>
                </div>
            </div>
        </div>
    )
}

export default Movie_card
