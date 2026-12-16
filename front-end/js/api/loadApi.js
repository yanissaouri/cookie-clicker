import { getUsers } from "./userApi.js";

export async function init(){
    try{
        const users = await getUsers();
        console.log(users)
    }
    catch (error){
        console.log("impossible de récupérer les users: ", error);
    }
}