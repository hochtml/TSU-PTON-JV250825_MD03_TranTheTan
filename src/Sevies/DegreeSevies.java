package Sevies;

import Dao.DegreeDao;
import Entity.Degrees;

import java.util.ArrayList;
import java.util.List;

public class DegreeSevies {
    DegreeDao dao = new DegreeDao();

    public void displayList() throws Exception {
        List<Degrees> list = new ArrayList<>();

        if (list.isEmpty()) {
            System.out.println("Không có dữ liệu!");
            return;
        }

        System.out.println("=========== DANH SÁCH BẰNG CẤP ===========");

        System.out.printf("%-5s %-20s %-10s %-20s %-15s %-10s %-15s\n",
                "ID", "Tên bằng", "Mã NV", "Ngày cấp", "Trường", "Năm", "Xếp loại");

        for (Degrees d : list) {
            System.out.printf("%-5d %-20s %-10s %-20s %-15s %-10d %-15s\n",
                    d.getDegree_id(),
                    d.getDegree_name(),
                    d.getEmp_id(),
                    d.getDegree_date(),
                    d.getSchool_name(),
                    d.getDegree_year(),
                    d.getDegree_classification()
            );
        }
    }

    // 2. Thêm mới
    public void add(Degrees d) throws Exception {
        dao.addDegree(d);
        System.out.println("Thêm thành công!");
    }

    // 3. Cập nhật
    public void update(Degrees d) throws Exception {
        dao.updateDegree(d);
        System.out.println("Cập nhật thành công!");
    }

    // 4. Xóa
    public void delete(int id) throws Exception {
        dao.deleteDegree(id);
        System.out.println("Xóa thành công!");
    }

    // 5. Tìm kiếm
    public void search(String keyword) throws Exception {
        List<Degrees> list = dao.search(keyword);

        if (list.isEmpty()) {
            System.out.println("Không tìm thấy!");
            return;
        }

        for (Degrees d : list) {
            System.out.println("ID: " + d.getDegree_id());
            System.out.println("Tên: " + d.getDegree_name());
            System.out.println("-------------------");
        }
    }
}



