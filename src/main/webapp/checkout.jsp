<%@ page import="com.DB.DBConnect" %>
<%@ page import="com.DAO.CartDAOimpl" %>
<%@ page import="java.util.List" %>
<%@ page import="com.entity.User" %>
<%@ page import="com.entity.Cart" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cart Page</title>
<%@include file="all_component/allCss.jsp"%>
</head>
<body style="background-color: #f0f1f2;">
<%@include file="all_component/navbar.jsp"%>

<c:if test="${empty userobj}">
<c:redirect url="login.jsp"></c:redirect>
</c:if>

<c:if test="${not empty succMsg}">
<div class="alert alert-success" role="alert">
  ${succMsg}
</div>

<c:remove var="succMsg" scope="session"/>

</c:if>

<c:if test="${not empty failedMsg}">
<div class="alert alert-danger" role="alert">
 ${failedMsg}
</div>

<c:remove var="failedMsg" scope="session"/>

</c:if>




<div class="container">

<div class="row p-2">
<div class="col-md-6">
<div class="card bg-white">
<div class="card-body">
<h3 class="text-center text-success">Your Selected Item</h3>
<table class="table table-striped">
  <thead>
    <tr>
      <th scope="col">Book Name</th>
      <th scope="col">Author</th>
      <th scope="col">Price</th>
      <th scope="col">Action</th>
    </tr>
  </thead>
  <tbody>
  
  <%
  User u=(User)session.getAttribute("userobj");
  CartDAOimpl dao=new CartDAOimpl(DBConnect.getConn());
  List<Cart> cart=dao.getBookByUser(u.getId());
  Double totalPrice=0.00;
  for(Cart c:cart){
    totalPrice=c.getTotal_price();
  %>
    <tr>
      <th scope="row"><%=c.getBookName()%></th>
      <td><%=c.getAuthor() %></td>
      <td><%=c.getPrice() %></td>
      <td>
      
      <a href="remove_book?bid=<%=c.getBid()%>&&uid=<%=c.getUid() %>&&cid=<%=c.getCid()%>" class="btn btn-sm btn-danger">Remove</a>
      
      </td>
    </tr>
  <%
  }
  %>
  <tr>
  <td>Total Price</td>
  <td></td>
  <td></td>
  <td><%=totalPrice %></td>
  
  </tr>
  </tbody>
</table>
</div>
</div>
</div>


<div class="col-md-6">
<div class="card">
<div class="card-body">
<h3 class="text-center text-success">Your Order Details</h3>
<form action="order" method="post">
<input type="hidden" value="${userobj.id}" name="id">
<div class="form-row">
    <div class="form-group col-md-6">
      <label for="inputEmail4">Name</label>
      <input type="text" name="username" class="form-control" id="inputEmail4" value="<%=u.getName()%>" readonly="readonly" required>
    </div>
    <div class="form-group col-md-6">
      <label for="inputPassword4">Email</label>
      <input type="email" name="email" class="form-control" id="inputPassword4" value="<%=u.getEmail()%>" readonly="readonly" required>
    </div>
  </div>
  
  <div class="form-row">
    <div class="form-group col-md-6">
      <label for="inputEmail4">Phone Number</label>
      <input type="number" name="phno" class="form-control" id="inputEmail4" value="<%=u.getPhno()%>" required>
    </div>
    <div class="form-group col-md-6">
      <label for="inputPassword4">Address</label>
      <input type="text" name="address" class="form-control" id="inputPassword4" required>
    </div>
  </div>
  
  <div class="form-row">
    <div class="form-group col-md-6">
      <label for="inputEmail4">LandMark</label>
      <input type="text" name="landmark" class="form-control" id="inputEmail4" required>
    </div>
    <div class="form-group col-md-6">
      <label for="inputPassword4">City</label>
      <input type="text" name="city" class="form-control" id="inputPassword4" required>
    </div>
  </div>
  
  <div class="form-row">
    <div class="form-group col-md-6">
      <label for="inputEmail4">State</label>
      <input type="text" name="state" class="form-control" id="inputEmail4" required>
    </div>
    <div class="form-group col-md-6">
      <label for="inputPassword4">PinCode</label>
      <input type="text" name="pincode" class="form-control" id="inputPassword4" required>
    </div>
  </div>
  
  <div class="form-group">
  <label>Payment Mode</label>
  <select class="form-control" name="payment">
  <option value="noselect">--Select--</option>
  <option value="COD">Cash On Delivery</option>
  </select>
  </div>
  <form>
  <script src="https://checkout.razorpay.com/v1/payment-button.js" data-payment_button_id="pl_PIroyF565PZddJ" async></script>
</form>

<div class="button-container text-center">
  <button class="btn btn-warning order-button">Order Now</button>
  <a href="index.jsp" class="btn btn-success continue-button">Continue Shopping</a>
</div>

<style>
  /* Center and align the buttons */
  .button-container {
    display: flex;
    justify-content: center;
    gap: 15px; /* Spacing between the buttons */
    padding-top: 20px; /* Adjust the padding as desired */
  }

  /* Make both buttons the same height and add padding */
  .button-container .btn {
    padding: 12px 20px; /* Padding to adjust the size of buttons */
    font-size: 16px; /* Make font sizes consistent */
    min-width: 150px; /* Ensure both buttons are at least this width */
  }
</style>

  

</form>

</div>

</div>

</div>



</div>

</div>
</body>
</html>
