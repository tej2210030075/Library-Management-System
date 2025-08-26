package com.admin.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.BookDAOimpl;
import com.DB.DBConnect;
import com.entity.BookDtls;

@WebServlet("/editbooks")
public class EditBooksServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		try {
			int id=Integer.parseInt(req.getParameter("id"));
			String BookName=req.getParameter("bname");
			String Author=req.getParameter("author");
			String Price=(req.getParameter("price"));
			String Status=req.getParameter("status");
			
			BookDtls b=new BookDtls();
			b.setBookId(id);
			b.setBookName(BookName);
			b.setAuthor(Author);
			b.setPrice(Price);
			b.setStatus(Status);
			
			
			BookDAOimpl dao=new BookDAOimpl(DBConnect.getConn());
			boolean f=dao.updateEditBooks(b);
			HttpSession session=req.getSession();
			if(f)
			{
				session.setAttribute("succMsg", "Book Updated Successfully..");
				resp.sendRedirect("admin/all_books.jsp");
			}
			else
			{
				session.setAttribute("failedMsg", "Some thing went wrong on server..");
				resp.sendRedirect("admin/all_books.jsp");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	
}
