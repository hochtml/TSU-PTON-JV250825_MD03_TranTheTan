package Dao;

import Entity.Degrees;
import untils.MySqlConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DegreeDao {
    // 1 Danh sách các bằng cấp
    public List<Degrees> getAll() throws Exception {
        List<Degrees> list = new ArrayList<>();

        Connection conn = MySqlConnect.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM degrees");

        while (rs.next()) {
            Degrees d = new Degrees(
                    rs.getInt("degree_id"),
                    rs.getString("degree_name"),
                    rs.getString("emp_id"),
                    rs.getString("degree_date"),
                    rs.getString("school_name"),
                    rs.getInt("degree_year"),
                    rs.getString("degree_classification")
            );
            list.add(d);
        }
        return list;
    }
    // 2 Thêm mới một bằng cấp
    public void addDegree(Degrees d) throws Exception {
        Connection conn = MySqlConnect.getConnection();
        CallableStatement cs = conn.prepareCall("{call add_degree(?,?,?,?,?,?)}");

        cs.setString(1, d.getDegree_name());
        cs.setString(2, d.getEmp_id());
        cs.setTimestamp(3, Timestamp.valueOf(d.getDegree_date()));
        cs.setString(4, d.getSchool_name());
        cs.setInt(5, d.getDegree_year());
        cs.setString(6, d.getDegree_classification());

        cs.execute();
    }
    //3 cập nhật
    public void updateDegree(Degrees d) throws Exception {
        Connection conn = MySqlConnect.getConnection();
        CallableStatement cs = conn.prepareCall("{call update_degree(?,?,?,?,?,?,?)}");

        cs.setInt(1, d.getDegree_id());
        cs.setString(2, d.getDegree_name());
        cs.setString(3, d.getEmp_id());
        cs.setTimestamp(4, Timestamp.valueOf(d.getDegree_date()));
        cs.setString(5, d.getSchool_name());
        cs.setInt(6, d.getDegree_year());
        cs.setString(7, d.getDegree_classification());

        cs.execute();
    }
    // 4 Xoá
    public void deleteDegree(int id) throws Exception {
        Connection conn = MySqlConnect.getConnection();
        CallableStatement cs = conn.prepareCall("{call delete_degree(?)}");
        cs.setInt(1, id);
        cs.execute();
    }
    // 5
    public List<Degrees> search(String keyword) throws Exception {
        List<Degrees> list = new ArrayList<>();
        Connection conn = MySqlConnect.getConnection();
        CallableStatement cs = conn.prepareCall("{call search_degree(?)}");
        cs.setString(1, keyword);

        ResultSet rs = cs.executeQuery();

        while (rs.next()) {
            Degrees d = new Degrees(
                    rs.getInt("degree_id"),
                    rs.getString("degree_name"),
                    rs.getString("emp_id"),
                    rs.getString("degree_date"),
                    rs.getString("school_name"),
                    rs.getInt("degree_year"),
                    rs.getString("degree_classification")
            );
            list.add(d);
        }
        return list;
    }
}
