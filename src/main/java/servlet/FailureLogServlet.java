package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.FailureLogDAO;
import dao.MemoDAO;
import model.FailureLog;
import model.Memo;

@WebServlet("/failureLog")
public class FailureLogServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String action = request.getParameter("action");

	    if ("create".equals(action)) {
	        int memoId = Integer.parseInt(request.getParameter("memoId"));

	        MemoDAO memoDao = new MemoDAO();
	        Memo memo = memoDao.findMemoById(memoId);

	        request.setAttribute("memo", memo);
	        request.getRequestDispatcher("failureLogForm.jsp").forward(request, response);
	        return;
	    }

	    FailureLogDAO logDao = new FailureLogDAO();
	    List<FailureLog> logList = logDao.findAll();

	    request.setAttribute("logList", logList);
	    request.getRequestDispatcher("failureLogList.jsp").forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    request.setCharacterEncoding("UTF-8");

	    int memoId = Integer.parseInt(request.getParameter("memoId"));
	    String title = request.getParameter("title");
	    String cause = request.getParameter("cause");
	    String solution = request.getParameter("solution");
	    String category = request.getParameter("category");

	    FailureLog log = new FailureLog();
	    log.setUserId(1);
	    log.setMemoId(memoId);
	    log.setTitle(title);
	    log.setCause(cause);
	    log.setSolution(solution);
	    log.setCategory(category);

	    FailureLogDAO dao = new FailureLogDAO();
	    dao.insert(log);

	    response.sendRedirect("memo");
	}
}