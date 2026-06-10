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
import la.dao.DAOException;
import la.dao.ItemDAO;

@WebServlet("/ShowItemServlet")
public class ShowItemServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {

        try {

            String action = request.getParameter("action");

            if (action == null || action.length() == 0 || action.equals("top")) {

                gotoPage(request, response, "/top.jsp");

            } else if (action.equals("list")) {

                int categoryCode = Integer.parseInt(request.getParameter("code"));

                ItemDAO dao = new ItemDAO();

                List<ItemBean> list = dao.findByCategory(categoryCode);
                int count = dao.countByCategory(categoryCode);

                int maxPage = (int)Math.ceil((double)count / 10);

                request.setAttribute("items", list);
                request.setAttribute("count", count);
                request.setAttribute("page", page);
                request.setAttribute("maxPage", maxPage);

                gotoPage(request, response, "/list.jsp");

                int limit = 10;
                int offset = (page - 1) * limit;

            } else if (action.equals("detail")) {

                int code = Integer.parseInt(request.getParameter("code"));

                ItemDAO dao = new ItemDAO();
                ItemBean item = dao.findByPrimaryKey(code);

                request.setAttribute("item", item);

                gotoPage(request, response, "/item.jsp");

            } else if (action.equals("search")) {

            	String keyword = request.getParameter("keyword");
            	if (keyword == null) keyword = "";
            	
                ItemDAO dao = new ItemDAO();
                List<ItemBean> list = dao.findByKeyword(keyword);
                int count = dao.countByName(keyword);
                int maxPage = (int)Math.ceil((double)count / 10);


                request.setAttribute("items", list);
                request.setAttribute("count", count);
                request.setAttribute("page", page);
                request.setAttribute("maxPage", maxPage);


                gotoPage(request, response, "/list.jsp");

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
            HttpServletResponse response, String page)
            throws ServletException, IOException {

        RequestDispatcher rd = request.getRequestDispatcher(page);
        rd.forward(request, response);
    }

    public void init() throws ServletException {
        try {
            ItemDAO dao = new ItemDAO();
            List<CategoryBean> list = dao.findAllCategory();
            getServletContext().setAttribute("categories", list);
        } catch (DAOException e) {
            e.printStackTrace();
            throw new ServletException();
        }
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}