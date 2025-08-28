package mvc.member;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.BoardDao;
import dto.BoardDto;
import mvc.command.CommandHandler;

public class LoginHandler implements CommandHandler{

	@Override
	public String process(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		
		if ((String)session.getAttribute("userId") != null) {
			BoardDao dao = new BoardDao();
			List<BoardDto> list = dao.selectList();
			request.setAttribute("list", list);
			return "/WEB-INF/view/list.jsp";
		} else {
			return "/WEB-INF/view/logmain.jsp";
		}
	}

}
