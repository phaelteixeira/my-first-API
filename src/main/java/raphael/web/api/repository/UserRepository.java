package raphael.web.api.repository;

import org.springframework.stereotype.Repository;
import raphael.web.api.handler.BusinessException;
import raphael.web.api.model.User;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    public void save(User user){
        if (user.getLogin()==null)
            throw new BusinessException("O campo login é obrigatório");

        if(user.getId()==null)
            System.out.println("SAVE - Recebendo o usuário na camada de repositório");
        else
            System.out.println();

        System.out.println(user);
    }

    public void deleteById(Integer id){
        System.out.printf("DELETE/id - Recebendo o id: %d para excluir um usuário.%n",id);
        System.out.println(id);
    }

    public List<User> findAll(){
        System.out.println("LIST - Listando os usuários do sistema");
        List<User> users = new ArrayList<>();
        users.add(new User("Raphael","password"));
        users.add(new User("Zé","teste123"));
        return users;
    }

    public User findById(Integer id){
        System.out.printf("FIND/id - Recebendo o id: %d para localizar um usuário.%n",id);
        return new User("Raphael","password");
    }

    public User findByUsername(String name){
        System.out.printf("FIND/username - Recebendo o username: %s para retornar um usuário.%n",name);
        return new User("Raphael","password");
    }
}
