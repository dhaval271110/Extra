import React from 'react'
import "./style.css";

function Navbar() {
    return (
        <div>
            <nav className="navbar  row navbar-light bg-light">
                <div className="navbar-logo container-fluid col-2">
                    {/* <a className="navbar-brand" href="#">
                        <img src="src\Images\Logo.png" alt="" width="100" height="100" className="d-inline-block align-text-top" />
                    </a> */}
                    LOGO
                </div>

                <div className="navbar-links col-6">
                    <a href="#">Movies</a>
                    <a href="#">Web series</a>
                    <a href="#">Shows</a>
                    <a href="#">Trending</a>
                </div>

                <form className="navbar-serach d-flex col">
                    <input className="form-control me-2" type="search" placeholder="Search" aria-label="Search" />
                    <button className="btn btn-outline-success" type="submit">Search</button>
                </form>
            </nav>
        </div>
    )
}

export default Navbar
