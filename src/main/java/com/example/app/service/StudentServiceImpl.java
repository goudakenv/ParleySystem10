package com.example.app.service;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.domain.Student;

import com.example.app.mapper.StudentMapper;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

	private final StudentMapper studentMapper;

	@Override
	public List<Student> getStudentList() throws Exception {
		return studentMapper.selectAll();
	}

	@Override
	public Student getStudentById(Integer id) throws Exception {
		return studentMapper.selectById(id);
	}

	@Override
	public Student getStudentByLoginId(String logingId) throws Exception {
		return studentMapper.selectByLoginId(logingId);
	}

	@Override
	public void deleteStudentById(Integer id) throws Exception {
		studentMapper.setDeleteById(id);
	}

	@Override
	public void addStudent(Student student) throws Exception {
		String password = student.getLoginPass();
		String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
		student.setLoginPass(hashedPassword);
		studentMapper.insert(student);
	}

	@Override
	public void editStudent(Student student) throws Exception {
		String password = student.getLoginPass();
		String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
		student.setLoginPass(hashedPassword);
		studentMapper.update(student);
	}

	@Override
	public boolean isExsitingStudent(String loginId) throws Exception {
		Student student = studentMapper.selectByLoginId(loginId);
		if (student != null) {
			return true;
		}

		return false;
	}

	@Override
	public List<Student> getStudentListPerPage(int page, int numPerPage) throws Exception {
		int offset = numPerPage * (page - 1);
		return studentMapper.selectLimited(offset, numPerPage);
	}

	@Override
	public int getTotalPages(int numPerPage) throws Exception {
		long count = studentMapper.countActive();
		return (int) Math.ceil((double) count / numPerPage);
	}

	// 他のメソッドの実装...

	@Override
	public String getTitle(Integer id) throws Exception {
		// タイトルを取得する処理
		return studentMapper.selectTitleById(id);
	}

	@Override
	public void setTitle(Integer id, String title) throws Exception {
		// タイトルを設定する処理
		studentMapper.updateTitleById(id, title);
	}

	@Override
	public String getDetailById(Integer id) throws Exception {
		// IDによって学生の詳細を取得する処理
		return studentMapper.selectDetailById(id);
	}

	@Override
	public void setDetailById(Integer id, String detail) throws Exception {
		// IDによって学生の詳細を設定する処理
		studentMapper.updateDetailById(id, detail);
	}

	@Override
    public String getTitle1(Integer id) throws Exception {
        // タイトル1を取得する処理
        return studentMapper.selectTitle1ById(id);
    }

    @Override
    public void setTitle1(Integer id, String title1) throws Exception {
        // タイトル1を設定する処理
        studentMapper.updateTitle1ById(id, title1);
    }

    @Override
    public String getDetail1(Integer id) throws Exception {
        // タイトル1に対応する詳細1を取得する処理
        return studentMapper.selectDetail1ById(id);
    }

    @Override
    public void setDetail1(Integer id, String detail1) throws Exception {
        // タイトル1に対応する詳細1を設定する処理
        studentMapper.updateDetail1ById(id, detail1);
    }

	@Override
public String getTitle2(Integer id) throws Exception {
    // タイトル2を取得する処理
    return studentMapper.selectTitle2ById(id);
}

@Override
public void setTitle2(Integer id, String title2) throws Exception {
    // タイトル2を設定する処理
    studentMapper.updateTitle2ById(id, title2);
}

@Override
public String getDetail2(Integer id) throws Exception {
    // タイトル2に対応する詳細2を取得する処理
    return studentMapper.selectDetail2ById(id);
}

@Override
public void setDetail2(Integer id, String detail2) throws Exception {
    // タイトル2に対応する詳細2を設定する処理
    studentMapper.updateDetail2ById(id, detail2);
}

@Override
public String getTitle3(Integer id) throws Exception {
    // タイトル3を取得する処理
    return studentMapper.selectTitle3ById(id);
}

@Override
public void setTitle3(Integer id, String title3) throws Exception {
    // タイトル3を設定する処理
    studentMapper.updateTitle3ById(id, title3);
}

@Override
public String getDetail3(Integer id) throws Exception {
    // タイトル3に対応する詳細3を取得する処理
    return studentMapper.selectDetail3ById(id);
}

@Override
public void setDetail3(Integer id, String detail3) throws Exception {
    // タイトル3に対応する詳細3を設定する処理
    studentMapper.updateDetail3ById(id, detail3);
}

@Override
public String getTitle4(Integer id) throws Exception {
    // タイトル4を取得する処理
    return studentMapper.selectTitle4ById(id);
}

@Override
public void setTitle4(Integer id, String title4) throws Exception {
    // タイトル4を設定する処理
    studentMapper.updateTitle4ById(id, title4);
}

@Override
public String getDetail4(Integer id) throws Exception {
    // タイトル4に対応する詳細4を取得する処理
    return studentMapper.selectDetail4ById(id);
}

@Override
public void setDetail4(Integer id, String detail4) throws Exception {
    // タイトル4に対応する詳細4を設定する処理
    studentMapper.updateDetail4ById(id, detail4);
}

@Override
public String getTitle5(Integer id) throws Exception {
    // タイトル5を取得する処理
    return studentMapper.selectTitle5ById(id);
}

@Override
public void setTitle5(Integer id, String title5) throws Exception {
    // タイトル5を設定する処理
    studentMapper.updateTitle5ById(id, title5);
}

@Override
public String getDetail5(Integer id) throws Exception {
    // タイトル5に対応する詳細5を取得する処理
    return studentMapper.selectDetail5ById(id);
}

@Override
public void setDetail5(Integer id, String detail5) throws Exception {
    // タイトル5に対応する詳細5を設定する処理
    studentMapper.updateDetail5ById(id, detail5);
}

}
