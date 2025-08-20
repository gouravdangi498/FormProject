

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/Register")
public class Register extends HttpServlet {
	
	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String username=request.getParameter("username");
		String usercity=request.getParameter("usercity");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		Model model=new Model();
		model.setUsername(username);
		model.setUsercity(usercity);
		model.setEmail(email);
		model.setPassword(password);
		
		
		int row=model.register();
		
		HttpSession session=request.getSession();
		session.setAttribute("name", username);
		
		if(row==0) {
			response.sendRedirect("/MVCproject/failure.jsp");
		}else {
			response.sendRedirect("/MVCproject/success.jsp");
		}
	}

}
