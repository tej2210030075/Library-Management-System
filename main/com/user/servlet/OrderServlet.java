package com.user.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.BookOrderimpl;
import com.DAO.CartDAOimpl;
import com.entity.Book_Order;
import com.entity.Cart;
import com.DB.DBConnect;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();

            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("username");
            String email = req.getParameter("email");
            String phno = req.getParameter("phno");
            String address = req.getParameter("address");
            String landmark = req.getParameter("landmark");
            String city = req.getParameter("city");
            String state = req.getParameter("state");
            String pincode = req.getParameter("pincode");
            String paymentType = req.getParameter("payment");
            String fullAdd = address + "," + landmark + "," + city + "," + state + "," + pincode;

            // Redirect if no payment type is selected
            if ("noselect".equals(paymentType)) {
                resp.sendRedirect("checkout.jsp");
                return;
            }

            CartDAOimpl cartDAO = new CartDAOimpl(DBConnect.getConn());
            List<Cart> cartList = cartDAO.getBookByUser(id);

            if(cartList.isEmpty())
            {
            	session.setAttribute("failedMsg", "Add Item");
            	resp.sendRedirect("checkout.jsp");
            }
            else
            {
            	BookOrderimpl orderDAO = new BookOrderimpl(DBConnect.getConn());
                int orderNo = orderDAO.getOrderNo();
                List<Book_Order> orderList = new ArrayList<>();

                for (Cart cart : cartList) {
                    orderNo++;
                    Book_Order order = new Book_Order();
                    order.setOrderId("BOOK-ORD-00" + orderNo);
                    order.setUsername(name);
                    order.setEmail(email);
                    order.setPhno(phno);
                    order.setFulladd(fullAdd);
                    order.setBookName(cart.getBookName());
                    order.setAuthor(cart.getAuthor());
                    order.setPrice(String.valueOf(cart.getPrice()));
                    order.setPaymentType(paymentType);
                    orderList.add(order);
                }

                boolean isOrderSaved = orderDAO.saveOrder(orderList);
                if (isOrderSaved) {
                    System.out.println("Order Success");
                    resp.sendRedirect("order_success.jsp"); // Redirect to order_success.jsp on success
                } else {
                    System.out.println("Order Failed");
                    session.setAttribute("failedMsg", "Please Choose Payment Type");
                    resp.sendRedirect("checkout.jsp");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
