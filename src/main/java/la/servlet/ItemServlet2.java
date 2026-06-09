package la.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import la.bean.ItemBean;
import la.dao.DAOException;
import la.dao.ItemDAO2;

@WebServlet("/ItemServlet2")
public class ItemServlet2 extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("UTF-8");
			// パラメータの解析
			String action = request.getParameter("action");
			// モデルのDAOを生成
			ItemDAO2 dao = new ItemDAO2();
			// パラメータなしの場合は全レコード表示
			if (action == null || action.length() == 0) {
				List<ItemBean> list = dao.findAll();
				// Listをリクエストスコープに入れてJSPへフォーワードする
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
			} 
			// addは追加
			else if ("add".equals(action)) {
				String name = request.getParameter("name");
				int price = Integer.parseInt(request.getParameter("price"));
				dao.addItem(name, price);
				// 追加後、全レコード表示
				List<ItemBean> list = dao.findAll();
				// Listをリクエストスコープに入れてJSPへフォーワードする
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
			}
			// sortはソート
			else if(action.equals("sort")) {

			    HttpSession session = request.getSession();

			    String name =
			        (String)session.getAttribute("name");

			    String minPrice =
			        (String)session.getAttribute("minPrice");

			    String maxPrice =
			        (String)session.getAttribute("maxPrice");

			    String key = request.getParameter("key");

			    List<ItemBean> list;

			    if(key.equals("price_asc")) {
			        list = dao.findByConditionSort(
			                name,minPrice,maxPrice,true);
			    } else {
			        list = dao.findByConditionSort(
			                name,minPrice,maxPrice,false);
			    }

			    request.setAttribute("items", list);

			    gotoPage(request,response,"/showItem2.jsp");
			}
			// searchは検索
			else if (action.equals("search")) {
			    String name = request.getParameter("name");
			    String minPrice = request.getParameter("minPrice");
			    String maxPrice = request.getParameter("maxPrice");

			    HttpSession session = request.getSession();

			    session.setAttribute("name", name);
			    session.setAttribute("minPrice", minPrice);
			    session.setAttribute("maxPrice", maxPrice);

			    List<ItemBean> list = dao.findByCondition(name, minPrice, maxPrice);

			    request.setAttribute("items", list);

			    request.setAttribute("name", name);
			    request.setAttribute("minPrice", minPrice);
			    request.setAttribute("maxPrice", maxPrice);

			    gotoPage(request, response, "/showItem2.jsp");
			}
			
			else if (action.equals("update")) {

			    String codeStr = request.getParameter("code");
			    String priceStr = request.getParameter("price");


			    int code = Integer.parseInt(codeStr);
			    int price = Integer.parseInt(priceStr);

	

			    List<ItemBean> list = dao.findAll();

			    request.setAttribute("items", list);

			    gotoPage(request, response, "/showItem2.jsp");
			}
			
			
			// deleteは削除
			else if (action.equals("delete")) {
				int code = Integer.parseInt(request.getParameter("code"));
				dao.deleteByPrimaryKey(code);
				// 削除後、全レコード表示
				List<ItemBean> list = dao.findAll();
				// Listをリクエストスコープに入れてJSPへフォーワードする
				request.setAttribute("items", list);
				gotoPage(request, response, "/showItem2.jsp");
			} else {
				request.setAttribute("message", "正しく操作してください。");
				gotoPage(request, response, "/errInternal.jsp");
			}
			
				
			
		} catch (DAOException e) {
			e.printStackTrace();
			request.setAttribute("message", "内部エラーが発生しました。");
			gotoPage(request, response, "/errInternal.jsp");
		}
	}
	private void gotoPage(HttpServletRequest request,
			HttpServletResponse response, String page) throws ServletException,
			IOException {
		RequestDispatcher rd = request.getRequestDispatcher(page);
		rd.forward(request, response);
	}
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}