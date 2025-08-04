package com.example.app.service;

import java.util.List;

import com.example.app.domain.Material;
import com.example.app.domain.MaterialType;

public interface MaterialService {

	List<Material> getMaterialList() throws Exception;
	Material getMaterialById(Integer id) throws Exception;
	void deleteMaterialById(Integer id) throws Exception;
	void addMaterial(Material material) throws Exception;
	void editMaterial(Material material) throws Exception;
	boolean isExistingMaterial(String name) throws Exception;
	List<Material> getMaterialListPerPage(int page, int numPerPage) throws Exception;
    int getTotalPages(int numPerPage) throws Exception;
    
    // ある生徒が現在借りている教材の取得
    List<Material> getBorrowingMaterialList(int studentId) throws Exception;
    // 貸し出し可能な教材のリスト(ページごと)
    List<Material> getBorrowableMaterialListPerPage(int page, int numPerPage) throws Exception;
    // 教材が貸し出し可能な教材のページ数
    int getTotalBorrowableMaterialPages(int numPerPage) throws Exception;
    // 教材が貸し出し可能か否か判別
    boolean isBorrowable(Integer materialId) throws Exception;

	List<MaterialType> getMaterialTypeList() throws Exception;

    // タイトルを取得するメソッド
	String getTitle(Integer id) throws Exception;

	// タイトルを設定するメソッド
	void setTitle(Integer id, String title) throws Exception;

	// IDによって学生の詳細を取得
	String getDetailById(Integer id) throws Exception;

	// IDによって学生の詳細を設定
	void setDetailById(Integer id, String detail) throws Exception;


	// タイトル1を取得するメソッド
    String getTitle1(Integer id) throws Exception;

    // タイトル1を設定するメソッド
    void setTitle1(Integer id, String title1) throws Exception;

    // detail1を取得するメソッド
    String getDetail1(Integer id) throws Exception;

    // detail1を設定するメソッド
    void setDetail1(Integer id, String detail1) throws Exception;


	// タイトル2を取得するメソッド
String getTitle2(Integer id) throws Exception;

// タイトル2を設定するメソッド
void setTitle2(Integer id, String title2) throws Exception;

// detail2を取得するメソッド
String getDetail2(Integer id) throws Exception;

// detail2を設定するメソッド
void setDetail2(Integer id, String detail2) throws Exception;

// タイトル3を取得するメソッド
String getTitle3(Integer id) throws Exception;

// タイトル3を設定するメソッド
void setTitle3(Integer id, String title3) throws Exception;

// detail3を取得するメソッド
String getDetail3(Integer id) throws Exception;

// detail3を設定するメソッド
void setDetail3(Integer id, String detail3) throws Exception;

// タイトル4を取得するメソッド
String getTitle4(Integer id) throws Exception;

// タイトル4を設定するメソッド
void setTitle4(Integer id, String title4) throws Exception;

// detail4を取得するメソッド
String getDetail4(Integer id) throws Exception;

// detail4を設定するメソッド
void setDetail4(Integer id, String detail4) throws Exception;

// タイトル5を取得するメソッド
String getTitle5(Integer id) throws Exception;

// タイトル5を設定するメソッド
void setTitle5(Integer id, String title5) throws Exception;

// detail5を取得するメソッド
String getDetail5(Integer id) throws Exception;

// detail5を設定するメソッド
void setDetail5(Integer id, String detail5) throws Exception;

}
