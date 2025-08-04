package com.example.app.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.app.domain.Student;

import java.util.List;

@Mapper
public interface StudentMapper {

	// すべての学生を取得
	List<Student> selectAll() throws Exception;

	// IDによって学生を取得
	Student selectById(@Param("id") Integer id) throws Exception;

	// ログインIDによって学生を取得
	Student selectByLoginId(@Param("loginId") String loginId) throws Exception;

	// IDによって学生を削除
	void deleteById(@Param("id") Integer id) throws Exception;

	// 学生を挿入
	void insert(Student student) throws Exception;

	// 学生を更新
	void update(Student student) throws Exception;

	// オフセットと数を指定して学生を取得
	List<Student> selectLimited(@Param("offset") int offset, @Param("num") int num) throws Exception;

	// アクティブな学生の数を取得
	long countActive() throws Exception;

	void setDeleteById(Integer id) throws Exception;

	// タイトルを取得するメソッド
	String selectTitleById(Integer id);

	// タイトルを設定するメソッド
	void updateTitleById(@Param("id") Integer id, @Param("title") String title);

	// detailを取得するメソッド
	String selectDetailById(@Param("id") Integer id);

	// detailを設定するメソッド
	void updateDetailById(@Param("id") Integer id, @Param("detail") String detail);


	// タイトル1を取得するメソッド
    String selectTitle1ById(@Param("id") Integer id);

    // タイトル1を設定するメソッド
    void updateTitle1ById(@Param("id") Integer id, @Param("title1") String title1);

    // detail1を取得するメソッド
    String selectDetail1ById(@Param("id") Integer id);

    // detail1を設定するメソッド
    void updateDetail1ById(@Param("id") Integer id, @Param("detail1") String detail1);

	// タイトル2を取得するメソッド
String selectTitle2ById(@Param("id") Integer id);

// タイトル2を設定するメソッド
void updateTitle2ById(@Param("id") Integer id, @Param("title2") String title2);

// detail2を取得するメソッド
String selectDetail2ById(@Param("id") Integer id);

// detail2を設定するメソッド
void updateDetail2ById(@Param("id") Integer id, @Param("detail2") String detail2);

// タイトル3を取得するメソッド
String selectTitle3ById(@Param("id") Integer id);

// タイトル3を設定するメソッド
void updateTitle3ById(@Param("id") Integer id, @Param("title3") String title3);

// detail3を取得するメソッド
String selectDetail3ById(@Param("id") Integer id);

// detail3を設定するメソッド
void updateDetail3ById(@Param("id") Integer id, @Param("detail3") String detail3);

// タイトル4を取得するメソッド
String selectTitle4ById(@Param("id") Integer id);

// タイトル4を設定するメソッド
void updateTitle4ById(@Param("id") Integer id, @Param("title4") String title4);

// detail4を取得するメソッド
String selectDetail4ById(@Param("id") Integer id);

// detail4を設定するメソッド
void updateDetail4ById(@Param("id") Integer id, @Param("detail4") String detail4);

// タイトル5を取得するメソッド
String selectTitle5ById(@Param("id") Integer id);

// タイトル5を設定するメソッド
void updateTitle5ById(@Param("id") Integer id, @Param("title5") String title5);

// detail5を取得するメソッド
String selectDetail5ById(@Param("id") Integer id);

// detail5を設定するメソッド
void updateDetail5ById(@Param("id") Integer id, @Param("detail5") String detail5);


}
