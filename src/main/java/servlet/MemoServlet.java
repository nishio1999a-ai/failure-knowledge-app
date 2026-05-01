 package servlet;
 
import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.MemoDAO;
import model.Memo;

@WebServlet("/memo")//「＠」は意味づけ・設定を追加する印　URLとこのクラスの対応を決める
public class MemoServlet extends HttpServlet {//サーブレットとしてWebリクエストを処理する
	private static final long serialVersionUID = 1L;//クラスのバージョン管理用

	@Override//親クラスのメソッドを上書きしていますという印
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");//リクエストパラメータの文字コードを指定
		
		String action = request.getParameter("action");//actionの値を受け取る。

		if ("delete".equals(action)) {//deleteとなら削除処理に入る
		    int memoId = Integer.parseInt(request.getParameter("memoId"));//memoIdを受け取る

		    MemoDAO dao = new MemoDAO();
		    dao.delete(memoId);//dao.delete(memoId)でDBから削除

		    response.sendRedirect("memo");
		    return;//削除が終わったら、この下の処理に進ませない
		}
		
		if ("update".equals(action)) {//updateなら処理に入る
		    int memoId = Integer.parseInt(request.getParameter("memoId"));
		    String content = request.getParameter("content");

		    MemoDAO dao = new MemoDAO();
		    dao.update(memoId, content);

		    response.sendRedirect("memo");
		    return;
		}
		
		String content = request.getParameter("content");//リクエストパラメータの取得（フォームに入力された値を取り出している）

		if (content == null || content.isEmpty()) {//空入力を防ぐ
		    response.sendRedirect("memo");
		    return;
		}
		
		Memo memo = new Memo(); // Memo型の箱を作る
		memo.setUserId(1); // 仮のuserIdをセットする
		memo.setContent(content); // 受け取ったcontentをMemoに入れる

		MemoDAO dao = new MemoDAO(); // DB保存を担当するDAOを使えるようにする
		dao.insert(memo); // Memoの中身をDBに保存する
		
		response.sendRedirect("memo?success=true");//リダイレクト
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

		String action = request.getParameter("action");//actionの値を受け取る。

		if ("edit".equals(action)) {//editなら編集処理に入る
		    int memoId = Integer.parseInt(request.getParameter("memoId"));//memoIdを取得

		    // 一旦確認用
		    request.setAttribute("editId", memoId);
		}
		
	    MemoDAO dao = new MemoDAO();
	    List<Memo> memoList = dao.findAll();
	    
	    request.setAttribute("memoList", memoList);//取得したメモ一覧を保存
	    //フォワード：処理を別のサーブレットクラスやJSPファイルに転送できる
	    request.getRequestDispatcher("memoForm.jsp").forward(request, response);
	}
}
