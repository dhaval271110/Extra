import React from 'react'
import "./style.css"
import Movie_card from './Movie_card'
import Carousel_section from './Carousel_section'

const moviesData = [
    {
        id: 1,
        title: "Aladdin",
        image: "src/Images/Aladdin.png",
        genre: "Fantasy",
        trailerUrl: "https://youtube.com",
        description: "A spectacular musical fantasy filled with romance, magic, and adventure. Guided by a fast-talking Genie and a flying carpet, a charming thief fights to protect his kingdom and prove that true worth comes from within, not a royal title.",
        duration: "2h 08m",
        releaseYear: "2019",
        rating: "⭐ 4.5/5",
        cast: [
            { name: "Mena Massoud", role: "Aladdin" },
            { name: "Will Smith", role: "Genie" },
            { name: "Naomi Scott", role: "Jasmine" }
        ]
    },
    {
        id: 2,
        title: "Spider-Man: Into the Spider-Verse",
        image: "src/Images/Spiderman.png",
        genre: "Super Hero / Action",
        trailerUrl: "https://youtube.com",
        description: "Teen Miles Morales becomes the Spider-Man of his universe and must join with five spider-powered individuals from other dimensions to stop a threat for all realities. A visually stunning masterpiece about heroism and identity.",
        duration: "1h 57m",
        releaseYear: "2018",
        rating: "⭐ 4.7/5",
        cast: [
            { name: "Shameik Moore", role: "Miles Morales" },
            { name: "Jake Johnson", role: "Peter B. Parker" },
            { name: "Hailee Steinfeld", role: "Gwen Stacy" }
        ]
    },
    {
        id: 3,
        title: "The Lion King",
        image: "src/Images/Lionking.png",
        genre: "Animation",
        trailerUrl: "https://youtube.com",
        description: "After the murder of his father, a young lion prince flees his kingdom only to learn the true meaning of responsibility and bravery, eventually returning to claim his rightful throne.",
        duration: "1h 58m",
        releaseYear: "2019",
        rating: "⭐ 4.8/5",
        cast: [
            { name: "Donald Glover", role: "Simba" },
            { name: "Beyoncé", role: "Nala" },
            { name: "James Earl Jones", role: "Mufasa" }
        ]
    },
    {
        id: 4,
        title: "Avengers: Endgame",
        image: "src/Images/Avengers.png",
        trailerUrl: "https://youtube.com",
        genre: "Super Hero / Action",
        description: "After the devastating events of Infinity War, the universe is in ruins. With the help of remaining allies, the Avengers assemble once more in order to reverse Thanos' actions and restore balance to the universe, no matter what consequences may be in store.",
        duration: "3h 02m",
        releaseYear: "2019",
        rating: "⭐ 4.9/5",
        cast: [
            { name: "Robert Downey Jr.", role: "Iron Man" },
            { name: "Chris Evans", role: "Captain America" },
            { name: "Chris Hemsworth", role: "Thor" }
        ]
    }
];

const CarouselData = [
        {
        id: 1,
        title: "Game of Thrones",
        image: "src/Images/Got.png",
        trailerUrl: "https://youtube.com",
        description: "Nine noble families fight for control over the mythical lands of Westeros, while an ancient enemy returns after being dormant for millennia in the frozen north.",
        duration: "8 Seasons",
        releaseYear: "2011",
        rating: "⭐ 4.9/5",
        cast: [
            { name: "Kit Harington", role: "Jon Snow" },
            { name: "Emilia Clarke", role: "Daenerys Targaryen" },
            { name: "Peter Dinklage", role: "Tyrion Lannister" }
        ]
    },
    {
        id: 2,
        title: "Money Heist",
        image: "src/Images/Moneyheist.png",
        trailerUrl: "https://youtube.com",
        description: "An unusual group of robbers led by 'The Professor' attempt to carry out the most perfect heist in Spanish history - stealing billions of euros from the Royal Mint of Spain.",
        duration: "5 Parts",
        releaseYear: "2017",
        rating: "⭐ 4.8/5",
        cast: [
            { name: "Álvaro Morte", role: "The Professor" },
            { name: "Úrsula Corberó", role: "Tokyo" },
            { name: "Pedro Alonso", role: "Berlin" }
        ]
    },
    {
        id: 3,
        title: "Harry Potter and the Philosopher's Stone",
        image: "src/Images/Harrypotter.png",
        trailerUrl: "https://youtube.com",
        description: "An orphaned boy enrolls in Hogwarts School of Wizardry, where he learns the truth about his magical heritage, makes lifelong friends, and faces the dark force that threatens his world.",
        duration: "2h 32m",
        releaseYear: "2001",
        rating: "⭐ 4.7/5",
        cast: [
            { name: "Daniel Radcliffe", role: "Harry Potter" },
            { name: "Rupert Grint", role: "Ron Weasley" },
            { name: "Emma Watson", role: "Hermione Granger" }
        ]
    }
]

function Home() {
    return (
        <div>
            <div className="home-buttons container-fluid">
                <button type="button" className="btn btn-primary">Sci-fi</button>
                <button type="button" className="btn btn-success">Comedy</button>
                <button type="button" className="btn btn-danger">Action</button>
                <button type="button" className="btn btn-warning">Drama</button>
                <button type="button" className="btn btn-dark">Horror</button>
            </div>

            <div className="container-fluid mt-4 mb-4">
                <div id="carouselExampleDark" className="carousel slide shadow" data-bs-ride="carousel">
                    <div className="carousel-indicators">
                        <button type="button" data-bs-target="#carouselExampleDark" data-bs-slide-to="0" className="active" aria-current="true" aria-label="Slide 1"></button>
                        <button type="button" data-bs-target="#carouselExampleDark" data-bs-slide-to="1" aria-label="Slide 2"></button>
                        <button type="button" data-bs-target="#carouselExampleDark" data-bs-slide-to="2" aria-label="Slide 3"></button>
                    </div>

                    <div className="carousel-inner rounded-3">

                        {CarouselData.map((slide, index) => (
                            <Carousel_section
                                key={slide.id}
                                label={slide.title}
                                description={slide.description}
                                image={slide.image}
                                isActive={index === 0}
                            />
                        ))}

                    </div>

                    <button className="carousel-control-prev" type="button" data-bs-target="#carouselExampleDark" data-bs-slide="prev">
                        <span className="carousel-control-prev-icon" aria-hidden="true"></span>
                        <span className="visually-hidden">Previous</span>
                    </button>
                    <button className="carousel-control-next" type="button" data-bs-target="#carouselExampleDark" data-bs-slide="next">
                        <span className="carousel-control-next-icon" aria-hidden="true"></span>
                        <span className="visually-hidden">Next</span>
                    </button>
                </div>
            </div>


            <div className="container-fluid mt-5 mb-4">
                <div className="row row-cols-1 row-cols-md-4 g-4">
                    {
                        moviesData.map((m) => (
                            <Movie_card
                                key={m.id}
                                image={m.image}
                                title={m.title}
                                genre={m.genre}
                                update={m.rating}
                                onCardClick={()=>setSelectedMovie(m)}
                            />
                        ))
                    }
                </div>
            </div>

        </div>
    )
}

export default Home
