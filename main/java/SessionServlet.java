import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/session")
public class SessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();
        String usuarioValor = null;

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("usuario".equals(c.getName())) {
                    usuarioValor = c.getValue();
                    break;
                }
            }
        }

        out.println("<html>");
        out.println("<head><title>Controle de Sessão - Servlet 3</title></head>");
        out.println("<body style='font-family: Arial, sans-serif; margin: 40px;'>");
        out.println("<h2>Servlet 3 - Controle de Sessão e Cookies</h2>");

        if (usuarioValor != null) {
           
            out.println("<h3 style='color: #2b6cb0;'>Bem-vindo de volta, usuário '" + usuarioValor + "'</h3>");
            out.println("<p>O cookie de identificação foi lido com sucesso do teu navegador.</p>");
        } else {

            String novoUsuario = "X";
            Cookie usuarioCookie = new Cookie("usuario", novoUsuario);
            
            usuarioCookie.setPath(request.getContextPath());
            
            usuarioCookie.setMaxAge(60 * 60 * 24); 
            
            response.addCookie(usuarioCookie);

            out.println("<h3 style='color: #c53030;'>Cookie não encontrado!</h3>");
            out.println("<p>Um novo cookie de sessão foi criado e guardado no teu navegador com o valor: <b>" + novoUsuario + "</b>.</p>");
            out.println("<p><i>Atualiza a página (F5) para veres a mensagem de boas-vindas.</i></p>");
        }

        out.println("</body></html>");
    }
}