import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/status")
public class StatusServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String codeParam = request.getParameter("code");
        
        if (codeParam != null) {
            try {
                int statusCode = Integer.parseInt(codeParam);
                // Força o envio do código de status [cite: 19]
                response.setStatus(statusCode);
                
                response.setContentType("text/html;charset=UTF-8");
                // Exemplos de tratamento das mensagens [cite: 20, 21, 22]
                if (statusCode == 200) {
                    response.getWriter().println("<h2>Status " + statusCode + " - OK: Resposta normal.</h2>");
                } else if (statusCode == 404) {
                    response.getWriter().println("<h2>Status " + statusCode + " - Not Found: Página não encontrada.</h2>");
                } else if (statusCode == 500) {
                    response.getWriter().println("<h2>Status " + statusCode + " - Internal Server Error: Erro interno.</h2>");
                } else {
                    response.getWriter().println("<h2>Status retornado: " + statusCode + "</h2>");
                }
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parâmetro 'code' deve ser um número inteiro.");
            }
        } else {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<h2>Nenhum código informado. Utilize /status?code=200, /status?code=404 etc.</h2>");
        }
    }
}