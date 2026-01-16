package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Index
 */
@WebServlet("/Index")
public class Index extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Index() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userIP = getRemoteAddr(request);
		String osName = System.getProperty("os.name");
		String osVersion = System.getProperty("os.version");
		System.out.println("アクセスを確認。");
		System.out.println("  OS Name: " + osName);
		System.out.println("  OS Version: " + osVersion);
		System.out.println("  IP: "+ userIP);
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
		RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/jsp/main.jsp");
		dispatcher.forward(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

	 private String getRemoteAddr(HttpServletRequest request) {
	        String xForwardedFor =  request.getHeader("X-Forwarded-For");
	        //ELB等を経由していたらxForwardedForを返す
	        if (xForwardedFor != null) {
	            return xForwardedFor;
	        }
	        return request.getRemoteAddr();
	    }
}
