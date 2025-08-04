package com.example.app.service;

import java.util.List;

import com.example.app.domain.Student;

public interface StudentService {

	List<Student> getStudentList() throws Exception;

	Student getStudentById(Integer id) throws Exception;

	Student getStudentByLoginId(String logingId) throws Exception;

	void deleteStudentById(Integer id) throws Exception;

	void addStudent(Student student) throws Exception;

	void editStudent(Student student) throws Exception;

	boolean isExsitingStudent(String loginId) throws Exception;

	List<Student> getStudentListPerPage(int page, int numPerPage) throws Exception;

	int getTotalPages(int numPerPage) throws Exception;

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
