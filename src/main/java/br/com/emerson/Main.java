package br.com.emerson;

import br.com.emerson.domain.Usuario;
import br.com.emerson.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();
        em.persist(new Usuario("Usuario1", "Usuario1@email.com"));
        em.persist(new Usuario("Usuario2", "Usuario2@email.com"));
        em.getTransaction().commit();

        List<Usuario> usuarios =
                em.createQuery("FROM Usuario", Usuario.class).getResultList();

        usuarios.forEach(u ->
                System.out.println(u.getId() + " - " + u.getNome())
        );

        em.close();
    }
}
