import { useState } from 'react';
import SaludarController from './modules/saludar.controller';


function App() {
  const [saludo, setSaludo] = useState({
    nombre: '',
    apellido: ''
  });
  const [saludar, setSaludar] = useState('');

  const handleChange = ({target}) => {
    const {name, value} = target;
    setSaludo(previous => {
      return {
        ...previous,
        [name]: value
      }
    })
  }

  const doSaludar = async () => {
    setSaludar(await SaludarController.saludar(saludo));
  }

  return (
    <>
      <nav class="navbar bg-body-tertiary">
  <div class="container-fluid">
    <a class="navbar-brand" href="#">Diego Iván Vázquez López 10C IDyGS</a>

  </div>
</nav>

      <div className="container mt-4">
        <h2>Saludo</h2>
        <hr/>
        <div className="row">
          <div className="col-4">
            <input type="text" onChange={(e) => handleChange(e)} name="nombre" className="form-control"/>
          </div>
          <div className="col-4">
            <input type="text" onChange={(e) => handleChange(e)} name="apellido" className="form-control"/>
          </div>
          <div className="col-4">
            <button onClick={() => doSaludar()} className="btn btn-primary">Saludar</button>
          </div>
        </div>
        <br/>
        <h3>{saludar}</h3>
      </div>
    </>
  )
}

export default App
