package la.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import la.bean.CategoryBean;
import la.bean.ItemBean;
import la.dao.ItemDAO;

@WebServlet("/ShowItemServlet")
public class ShowItemServlet extends HttpServlet {

	@Override
	public void init() throws ServletException {
		try {
			ItemDAO dao = new ItemDAO();
			List<CategoryBean> list = dao.findAllCategory();
			getServletContext().setAttribute("categories", list);
		} catch (Exception e) {
			e.printStackTrace();
			throw new ServletException("カテゴリ初期化失敗");
		}
	}

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		try {

			String action = request.getParameter("action");

			int page = 1;
			String pageStr = request.getParameter("page");
			if (pageStr != null && !pageStr.trim().isEmpty()) {
				page = Integer.parseInt(pageStr.trim());
			}

			int limit = 10;
			int offset = (page - 1) * limit;

			if (action == null || action.equals("") || action.equals("top")) {

				forward(request, response, "/top.jsp");

			} else if (action.equals("list")) {

				int categoryCode = 1;
				String codeStr = request.getParameter("code");

				if (codeStr != null && !codeStr.trim().isEmpty()) {
					categoryCode = Integer.parseInt(codeStr.trim());
				}

				ItemDAO dao = new ItemDAO();

				List<ItemBean> list = dao.findByCategoryPaging(categoryCode, limit, offset);

				int count = dao.countByCategory(categoryCode);
				int maxPage = (int) Math.ceil((double) count / limit);

				request.setAttribute("items", list);
				request.setAttribute("count", count);
				request.setAttribute("page", page);
				request.setAttribute("maxPage", maxPage);
				request.setAttribute("code", categoryCode);
				request.setAttribute("action", action);

				forward(request, response, "/list.jsp");

			} else if (action.equals("detail")) {

				int code = Integer.parseInt(request.getParameter("code"));

				ItemDAO dao = new ItemDAO();
				ItemBean item = dao.findByPrimaryKey(code);

				request.setAttribute("item", item);

				forward(request, response, "/item.jsp");

			} else if (action.equals("search")) {

				String keyword = request.getParameter("keyword");
				if (keyword == null)
					keyword = "";

				ItemDAO dao = new ItemDAO();

				List<ItemBean> list = dao.findByKeywordPaging(keyword, limit, offset);

				int count = dao.countByName(keyword);
				int maxPage = (int) Math.ceil((double) count / limit);

				request.setAttribute("items", list);
				request.setAttribute("count", count);
				request.setAttribute("page", page);
				request.setAttribute("maxPage", maxPage);
				request.setAttribute("keyword", keyword);
				request.setAttribute("action", action);

				forward(request, response, "/list.jsp");

			} else {

				request.setAttribute("message", "不正な操作です");
				forward(request, response, "/errInternal.jsp");
			}

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("message", "内部エラー");
			forward(request, response, "/errInternal.jsp");
		}
	}

	private void forward(HttpServletRequest request,
			HttpServletResponse response,
			String page)
			throws ServletException, IOException {

		RequestDispatcher rd = request.getRequestDispatcher(page);
		rd.forward(request, response);
	}
}