const SaludarController = {};

SaludarController.saludar = async saludo => {
    return await fetch('http://localhost:8086/api/saludo/saludar', {
        method: 'POST',
        headers: {
            "Accept": "application/json",
            "Content-Type": "application/json"
        },
        body: JSON.stringify(saludo)
    }).then(response => response.json()).then(({data}) => {
        return data;
    }).catch(console.log)
}

export default SaludarController;