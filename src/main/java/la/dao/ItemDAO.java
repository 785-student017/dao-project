package la.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import la.bean.CategoryBean;
import la.bean.ItemBean;

public class ItemDAO {

	private String url = "jdbc:postgresql:sample";
	private String user = "student";
	private String pass = "himitu";

	public ItemDAO() throws DAOException {
		try {
			Class.forName("org.postgresql.Driver");
		} catch (ClassNotFoundException e) {
			throw new DAOException("JDBCドライバの登録に失敗しました。");
		}
	}

	public List<CategoryBean> findAllCategory() throws DAOException {

		String sql = "SELECT * FROM category ORDER BY code";

		try (Connection con = DriverManager.getConnection(url, user, pass);
				PreparedStatement st = con.prepareStatement(sql);
				ResultSet rs = st.executeQuery()) {

			List<CategoryBean> list = new ArrayList<>();

			while (rs.next()) {
				list.add(new CategoryBean(
						rs.getInt("code"),
						rs.getString("name")));
			}

			return list;

		} catch (SQLException e) {
			throw new DAOException("カテゴリ取得失敗", e);
		}
	}

	public List<ItemBean> findByCategory(int categoryCode) throws DAOException {

		String sql = "SELECT * FROM item WHERE category_code = ? ORDER BY code";

		try (Connection con = DriverManager.getConnection(url, user, pass);
				PreparedStatement st = con.prepareStatement(sql)) {

			st.setInt(1, categoryCode);

			try (ResultSet rs = st.executeQuery()) {

				List<ItemBean> list = new ArrayList<>();

				while (rs.next()) {
					list.add(new ItemBean(
							rs.getInt("code"),
							rs.getString("name"),
							rs.getInt("price")));
				}

				return list;
			}

		} catch (SQLException e) {
			throw new DAOException("商品一覧取得失敗", e);
		}
	}


	public List<ItemBean> findByCategoryPaging(int categoryCode, int limit, int offset) throws DAOException {

	    String sql = "SELECT * FROM item WHERE category_code = ? ORDER BY code LIMIT ? OFFSET ?";

	    try (Connection con = DriverManager.getConnection(url, user, pass);
	         PreparedStatement st = con.prepareStatement(sql)) {

	        st.setInt(1, categoryCode);
	        st.setInt(2, limit);
	        st.setInt(3, offset);

	        try (ResultSet rs = st.executeQuery()) {

	            List<ItemBean> list = new ArrayList<>();

	            while (rs.next()) {
	                list.add(new ItemBean(
	                        rs.getInt("code"),
	                        rs.getString("name"),
	                        rs.getInt("price")));
	            }

	            return list;
	        }

	    } catch (SQLException e) {
	        throw new DAOException("商品一覧取得失敗（ページング）", e);
	    }
	}
	
	public List<ItemBean> findByKeywordPaging(String keyword, int limit, int offset) throws DAOException {

	    String sql = "SELECT * FROM item WHERE name LIKE ? ORDER BY code LIMIT ? OFFSET ?";

	    try (Connection con = DriverManager.getConnection(url, user, pass);
	         PreparedStatement st = con.prepareStatement(sql)) {

	        st.setString(1, "%" + keyword + "%");
	        st.setInt(2, limit);
	        st.setInt(3, offset);

	        try (ResultSet rs = st.executeQuery()) {

	            List<ItemBean> list = new ArrayList<>();

	            while (rs.next()) {
	                list.add(new ItemBean(
	                        rs.getInt("code"),
	                        rs.getString("name"),
	                        rs.getInt("price")));
	            }

	            return list;
	        }

	    } catch (SQLException e) {
	        throw new DAOException("検索ページング失敗", e);
	    }
	}

	
	public ItemBean findByPrimaryKey(int key) throws DAOException {

		String sql = "SELECT * FROM item WHERE code = ?";

		try (Connection con = DriverManager.getConnection(url, user, pass);
				PreparedStatement st = con.prepareStatement(sql)) {

			st.setInt(1, key);

			try (ResultSet rs = st.executeQuery()) {

				if (rs.next()) {
					return new ItemBean(
							rs.getInt("code"),
							rs.getString("name"),
							rs.getInt("price"));
				}
				return null;
			}

		} catch (SQLException e) {
			throw new DAOException("商品詳細取得失敗", e);
		}
	}
	
	public int countByName(String keyword) throws DAOException {

	    String sql = "SELECT COUNT(*) FROM item WHERE name LIKE ?";

	    try (Connection con = DriverManager.getConnection(url, user, pass);
	         PreparedStatement st = con.prepareStatement(sql)) {

	        st.setString(1, "%" + keyword + "%");

	        try (ResultSet rs = st.executeQuery()) {
	            rs.next();
	            return rs.getInt(1);
	        }

	    } catch (SQLException e) {
	        throw new DAOException("件数取得失敗（検索）", e);
	    }
	}
	public int countByCategory(int categoryCode) throws DAOException {

	    String sql = "SELECT COUNT(*) FROM item WHERE category_code = ?";

	    try (Connection con = DriverManager.getConnection(url, user, pass);
	         PreparedStatement st = con.prepareStatement(sql)) {

	        st.setInt(1, categoryCode);

	        try (ResultSet rs = st.executeQuery()) {
	            rs.next();
	            return rs.getInt(1);
	        }

	    } catch (SQLException e) {
	        throw new DAOException("件数取得失敗（カテゴリ）", e);
	    }
	}
	
	public List<ItemBean> findByKeyword(String keyword) throws DAOException {

	    String sql = "SELECT * FROM item WHERE name LIKE ? ORDER BY code";

	    try (Connection con = DriverManager.getConnection(url, user, pass);
	         PreparedStatement st = con.prepareStatement(sql)) {

	        st.setString(1, "%" + keyword + "%");

	        try (ResultSet rs = st.executeQuery()) {

	            List<ItemBean> list = new ArrayList<>();

	            while (rs.next()) {
	                list.add(new ItemBean(
	                        rs.getInt("code"),
	                        rs.getString("name"),
	                        rs.getInt("price")));
	            }

	            return list;
	        }

	    } catch (SQLException e) {
	        throw new DAOException("検索失敗", e);
	    }
	}
}
