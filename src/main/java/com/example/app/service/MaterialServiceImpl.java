package com.example.app.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.domain.Material;
import com.example.app.domain.MaterialType;
import com.example.app.mapper.MaterialMapper;
import com.example.app.mapper.MaterialTypeMapper;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class MaterialServiceImpl implements MaterialService {

	private final MaterialMapper materialMapper;
	private final MaterialTypeMapper materialTypeMapper;

	@Override
	public List<Material> getMaterialList() throws Exception {
		return materialMapper.selectAll();
	}

	@Override
	public Material getMaterialById(Integer id) throws Exception {
		return materialMapper.selectById(id);
	}

	@Override
	public void deleteMaterialById(Integer id) throws Exception {
		materialMapper.setDeleteById(id);
	}

	@Override
	public void addMaterial(Material material) throws Exception {
		materialMapper.insert(material);
	}

	@Override
	public void editMaterial(Material material) throws Exception {
		materialMapper.update(material);
	}
	
	@Override
	public boolean isExistingMaterial(String name) throws Exception {
		Material material = materialMapper.selectByName(name);
		if(material != null) {
			return true;
		}

		return false;
	}

	@Override
	public List<Material> getMaterialListPerPage(int page, int numPerPage) throws Exception {
		int offset = numPerPage * (page - 1);
		return materialMapper.selectLimited(offset, numPerPage);
	}

	@Override
	public int getTotalPages(int numPerPage) throws Exception {
		long count = materialMapper.countActive();
		return (int) Math.ceil((double) count / numPerPage);
	}
	
	@Override
	public List<Material> getBorrowingMaterialList(int studentId) throws Exception {
		return materialMapper.selectBorrowingByStudentId(studentId);
	}

	@Override
	public List<Material> getBorrowableMaterialListPerPage(int page, int numPerPage) throws Exception {
		if (page < 1) {
			page = 1; // ページ番号が1未満の場合は1に設定する
		}
	
		int offset = numPerPage * (page - 1);
		return materialMapper.selectBorrowableWithOffset(offset, numPerPage);
	}

	

	@Override
	public int getTotalBorrowableMaterialPages(int numPerPage) throws Exception {
		long count = materialMapper.countBorrowable();
		return (int) Math.ceil((double) count / numPerPage);
	}

	@Override
	public boolean isBorrowable(Integer materialId) throws Exception {
		Material material = materialMapper.selectById(materialId);

		if(material == null) {
			return false;
		}
		else if(material.getRentalId() != null) {
			return false;
		}

		return true;
	}

	@Override
	public List<MaterialType> getMaterialTypeList() throws Exception {
		return materialTypeMapper.selectAll();
	}


	// 他のメソッドの実装...

	@Override
	public String getTitle(Integer id) throws Exception {
		// タイトルを取得する処理
		return materialMapper.selectTitleById(id);
	}

	@Override
	public void setTitle(Integer id, String title) throws Exception {
		// タイトルを設定する処理
		materialMapper.updateTitleById(id, title);
	}

	@Override
	public String getDetailById(Integer id) throws Exception {
		// IDによって学生の詳細を取得する処理
		return materialMapper.selectDetailById(id);
	}

	@Override
	public void setDetailById(Integer id, String detail) throws Exception {
		// IDによって学生の詳細を設定する処理
		materialMapper.updateDetailById(id, detail);
	}

	@Override
    public String getTitle1(Integer id) throws Exception {
        // タイトル1を取得する処理
        return materialMapper.selectTitle1ById(id);
    }

    @Override
    public void setTitle1(Integer id, String title1) throws Exception {
        // タイトル1を設定する処理
        materialMapper.updateTitle1ById(id, title1);
    }

    @Override
    public String getDetail1(Integer id) throws Exception {
        // タイトル1に対応する詳細1を取得する処理
        return materialMapper.selectDetail1ById(id);
    }

    @Override
    public void setDetail1(Integer id, String detail1) throws Exception {
        // タイトル1に対応する詳細1を設定する処理
        materialMapper.updateDetail1ById(id, detail1);
    }


	@Override
	public String getTitle2(Integer id) throws Exception {
		// タイトル2を取得する処理
		return materialMapper.selectTitle2ById(id);
	}
	
	@Override
	public void setTitle2(Integer id, String title2) throws Exception {
		// タイトル2を設定する処理
		materialMapper.updateTitle2ById(id, title2);
	}
	
	@Override
	public String getDetail2(Integer id) throws Exception {
		// タイトル2に対応する詳細2を取得する処理
		return materialMapper.selectDetail2ById(id);
	}
	
	@Override
	public void setDetail2(Integer id, String detail2) throws Exception {
		// タイトル2に対応する詳細2を設定する処理
		materialMapper.updateDetail2ById(id, detail2);
	}
	
	@Override
	public String getTitle3(Integer id) throws Exception {
		// タイトル3を取得する処理
		return materialMapper.selectTitle3ById(id);
	}
	
	@Override
	public void setTitle3(Integer id, String title3) throws Exception {
		// タイトル3を設定する処理
		materialMapper.updateTitle3ById(id, title3);
	}
	
	@Override
	public String getDetail3(Integer id) throws Exception {
		// タイトル3に対応する詳細3を取得する処理
		return materialMapper.selectDetail3ById(id);
	}
	
	@Override
	public void setDetail3(Integer id, String detail3) throws Exception {
		// タイトル3に対応する詳細3を設定する処理
		materialMapper.updateDetail3ById(id, detail3);
	}
	
	@Override
	public String getTitle4(Integer id) throws Exception {
		// タイトル4を取得する処理
		return materialMapper.selectTitle4ById(id);
	}
	
	@Override
	public void setTitle4(Integer id, String title4) throws Exception {
		// タイトル4を設定する処理
		materialMapper.updateTitle4ById(id, title4);
	}
	
	@Override
	public String getDetail4(Integer id) throws Exception {
		// タイトル4に対応する詳細4を取得する処理
		return materialMapper.selectDetail4ById(id);
	}
	
	@Override
	public void setDetail4(Integer id, String detail4) throws Exception {
		// タイトル4に対応する詳細4を設定する処理
		materialMapper.updateDetail4ById(id, detail4);
	}
	
	@Override
	public String getTitle5(Integer id) throws Exception {
		// タイトル5を取得する処理
		return materialMapper.selectTitle5ById(id);
	}
	
	@Override
	public void setTitle5(Integer id, String title5) throws Exception {
		// タイトル5を設定する処理
		materialMapper.updateTitle5ById(id, title5);
	}
	
	@Override
	public String getDetail5(Integer id) throws Exception {
		// タイトル5に対応する詳細5を取得する処理
		return materialMapper.selectDetail5ById(id);
	}
	
	@Override
	public void setDetail5(Integer id, String detail5) throws Exception {
		// タイトル5に対応する詳細5を設定する処理
		materialMapper.updateDetail5ById(id, detail5);
	}

}
