const formulaire = document.querySelector('#formulaire')
const message = document.querySelector('#message')

formulaire.addEventListener('submit', async function (evenement){
    evenement.preventDefault()

    const demande = Object.fromEntries(new FormData(formulaire))

    const reponse = await fetch('/api/comptes',{
        method: 'POST',
        headers:{'content-type': 'application/json'},
        body: JSON.stringify(demande)
    })

    if (reponse.ok){
        message.textContent = 'Compte crée '
        formulaire.reset()
        window.location.href = '/user/acceuil.html'
    }else{
        message.textContent ='Creation echoué verifier vos information'
    }
})