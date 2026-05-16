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
        boolean usuarioEncontrado = false;
        
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("usuario".equals(cookie.getName()) && "X".equals(cookie.getValue())) {
                    usuarioEncontrado = true;
                    break;
                }
            }
        }
        
        out.println("<html><body>");
        if (usuarioEncontrado) {
            // Em requisições futuras, exibe mensagem de retorno [cite: 17]
            out.println("<h2>Bem-vindo de volta, usuário 'X'</h2>");
        } else {
            // Armazena o cookie identificando o usuário [cite: 17]
            Cookie novoCookie = new Cookie("usuario", "X");
            novoCookie.setMaxAge(60 * 60 * 24); // 1 dia
            response.addCookie(novoCookie);
            out.println("<h2>Cookie de usuário 'X' criado!</h2>");
            out.println("<p>Atualize a página para ver a mensagem de boas-vindas.</p>");
        }
        out.println("</body></html>");
    }
}