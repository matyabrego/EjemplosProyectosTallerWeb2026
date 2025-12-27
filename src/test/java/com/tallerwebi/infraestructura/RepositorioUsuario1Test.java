package com.tallerwebi.infraestructura;

import com.tallerwebi.dominio.RepositorioUsuario1;
import com.tallerwebi.dominio.Usuario;
import com.tallerwebi.integracion.config.HibernateTestConfig;
import com.tallerwebi.integracion.config.SpringWebTestConfig;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.IsNull.notNullValue;
import static org.hamcrest.text.IsEqualIgnoringCase.equalToIgnoringCase;

@ExtendWith(SpringExtension.class)
@WebAppConfiguration
@ContextConfiguration(classes = {SpringWebTestConfig.class, HibernateTestConfig.class})
public class RepositorioUsuario1Test {

    @Autowired
    SessionFactory sessionFactory;

    @Autowired
    RepositorioUsuario1 repositorioUsuario1;

    @Test
    @Transactional
    @Rollback
    public void puedoGuardarUnUsuario() {

        Usuario usuario = new Usuario();
        usuario.setEmail("matias@gmail.com");
        usuario.setPassword("12345");

        repositorioUsuario1.guardar(usuario);

        assertThat(usuario.getId(), notNullValue());
    }

    @Test
    @Transactional
    @Rollback
    public void puedoBuscarUnUsuarioPorEmail() {

        Usuario usuario1 = new Usuario();
        usuario1.setEmail("matias1@gmail.com");
        usuario1.setPassword("12345");

        sessionFactory.getCurrentSession().save(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("matias2@gmail.com");
        usuario2.setPassword("5678");

        sessionFactory.getCurrentSession().save(usuario2);

        Usuario usuarioBuscado = repositorioUsuario1.buscar("matias2@gmail.com");

        assertThat(usuarioBuscado, notNullValue());
        assertThat(usuarioBuscado.getPassword(), equalToIgnoringCase("5678"));
    }
}