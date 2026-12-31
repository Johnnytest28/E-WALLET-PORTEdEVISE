async function afficherSolde(){
    const zone = document.querySelector('#solde')
    const reponse = await fetch('/api/portefeuilles/1')
    if (!reponse.ok){
        zone.textContent = 'solde introuvable'
        return
    }

    const portefeuille = await reponse.json()
    zone.textContent = portefeuille.solde+ ' '+ portefeuille.devise
}

afficherSolde()