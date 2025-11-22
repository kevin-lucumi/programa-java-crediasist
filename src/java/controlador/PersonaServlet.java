package controlador;

import modelo.Persona;
import modelo.PersonaDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "PersonaServlet", urlPatterns = {"/PersonaServlet"})
public class PersonaServlet extends HttpServlet {

    private PersonaDAO personaDAO = new PersonaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {
            case "nuevo":
                request.setAttribute("persona", new Persona());
                request.setAttribute("accionForm", "insertar");
                request.getRequestDispatcher("personaForm.jsp").forward(request, response);
                break;

            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                Persona pEditar = personaDAO.obtenerPorId(idEditar);
                request.setAttribute("persona", pEditar);
                request.setAttribute("accionForm", "actualizar");
                request.getRequestDispatcher("personaForm.jsp").forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                personaDAO.eliminar(idEliminar);
                response.sendRedirect("PersonaServlet?accion=listar");
                break;

            case "listar":
            default:
                List<Persona> lista = personaDAO.listar();
                request.setAttribute("listaPersonas", lista);
                request.getRequestDispatcher("personas.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accionForm = request.getParameter("accionForm");

        String nombre = request.getParameter("nombre");
        String apellidos = request.getParameter("apellidos");
        String tipoDocumento = request.getParameter("tipoDocumento");
        String numeroDocumento = request.getParameter("numeroDocumento");
        String celular = request.getParameter("celular");
        String correo = request.getParameter("correo");
        String ciudad = request.getParameter("ciudad");
        String direccion = request.getParameter("direccion");

        Persona p = new Persona();
        p.setNombre(nombre);
        p.setApellidos(apellidos);
        p.setTipoDocumento(tipoDocumento);
        p.setNumeroDocumento(numeroDocumento);
        p.setCelular(celular);
        p.setCorreoElectronico(correo);
        p.setCiudad(ciudad);
        p.setDireccion(direccion);

        if ("insertar".equals(accionForm)) {
            personaDAO.insertar(p);
        } else if ("actualizar".equals(accionForm)) {
            int id = Integer.parseInt(request.getParameter("id"));
            p.setId(id);
            personaDAO.actualizar(p);
        }

        response.sendRedirect("PersonaServlet?accion=listar");
   }
}
