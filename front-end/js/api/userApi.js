
const API_URL = "http://localhost:8080/api/users";

export async function getUsers(){
    try{
        const response = await fetch(API_URL);

        if (!response.ok){
            throw new Error(`erreur HTTP: ${response.status}`)
        }
        return await response.json();
    }
    catch(error){
        console.error("Echec de la requete;", error)
        throw error;
    }
}

