#include <iostream>
#include <string>
#include <list>

using namespace std;


typedef struct contato{

    string nome;
    string telefone;

}Contato;

int main(){

    list<Contato> agenda;
    int op = 0;


    while(op != 5){

        cout << ("Menu\n");
        cout << ("1. Adicionar contato:\n");
        cout << ("2. Remover contato\n");
        cout << ("3. Buscar contato:\n");
        cout << ("4. Listar contatos:\n");
        cout << ("5. Sair\n");
        cin >> op;

        switch(op){

            case 1: {
                Contato cl;

                cout << ("Digite o nome do contato\n");
                getline(cin >> ws, cl.nome);

                cout << ("Digite o número\n");
                getline(cin >> ws, cl.telefone);

                agenda.push_back(cl);
                break;
            }

            case 2: {

                string nomeRemover;

                cout << ("Digite o nome do contato a ser removido\n");
                getline(cin >> ws, nomeRemover);

                bool removido = false;

                for(auto it = agenda.begin(); it != agenda.end(); it++){
                    if(it -> nome == nomeRemover){

                        agenda.erase(it);

                        cout << "Contato removido\n";
                        removido = true;
                        break;


                    }
                }

                if(!removido){
                    cout << "Contato não encontrado\n";
                }

                break;


            }

            case 3: {
                string nomeBuscar;

                cout << ("Digite o nome do contato que você quer buscar\n");
                cin >> nomeBuscar;

                for(auto it = agenda.begin(); it != agenda.end(); it++){
                    if(it -> nome == nomeBuscar){
                        cout << "Contato encontrado, Nome: " << it-> nome << ", Telefone: " << it->telefone<<"\n";
                    }else {
                        cout << "Contato não encontrado";
                    }
                }

                break;


            }


            case 4: {

                if(agenda.empty()){
                    cout << "A agenda está vazia.\n";
                    

                }
                for(auto it = agenda.begin(); it != agenda.end(); it++){
                    cout << "Nome: " << it -> nome << ", Telefone: " << it -> telefone << "\n";
                }

                break;
            }

            case 5: {

                cout << "Saindo.\n";
            }

        









        }

    }
    return 0;
}