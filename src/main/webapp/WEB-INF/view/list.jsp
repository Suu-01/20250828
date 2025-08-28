<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="navbar.jspf" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<style>
  .board-table     { width:680px; text-align:center; margin-top: 10px; }
  .board-table th  { background-color:cyan; }
  .board-table .num      { width: 80px; }
  .board-table .title    { width:230px; }
  .board-table .writer   { width:100px; }
  .board-table .regtime  { width:180px; }
  .board-table a:link    { text-decoration:none; color:blue; }
  .board-table a:visited { text-decoration:none; color:gray; }
  .board-table a:hover   { text-decoration:none; color:red;  }
  
  .user-info {
      position: absolute;
      top: 60px;
      right: 20px;
      font-size: 14px;
      color: #000000;
  }
  .user-actions {
      margin-top: 5px;
      text-align: right;
  }
  .user-actions input[type="submit"], .user-actions input[type="button"] {
      margin-left: 5px;
      padding: 3px 8px;
      border: 1px solid #ccc;
      border-radius: 3px;
      cursor: pointer;
      background-color: #f8f9fa;
      font-size: 12px;
  }
  .user-actions input[type="submit"]:hover, .user-actions input[type="button"]:hover {
      background-color: #e9ecef;
  }
</style>

<div class="user-info">
    ${sessionScope.member.name}님 로그인
    <div class="user-actions">
        <form action="logout" method="post" style="display: inline;">
            <input type="submit" value="로그아웃">
        </form>
        <input type="button" value="회원정보 수정" 
               onclick="window.open('memberupdateform', 'popup', 
                                    'width=400, height=200')">
    </div>
</div>
<table class="board-table">
    <tr>
        <th class="num"    >게시번호    </th>
        <th class="title"  >제목    </th>
        <th class="writer" >작성자  </th>
        <th class="regtime">작성시간  </th>
    </tr>
<c:forEach var="dto" items="${list}">
	<tr>
        <td><a href="look?num=${dto.num}">${dto.num}</a></td>
        <td>${dto.title}</td>
        <td>${dto.writer}</td>
        <td>${dto.regtime}</td>
        <c:if test="${sessionScope.member.name == dto.writer}">
        <td><button type="button" onclick="location.href='update?num=${dto.num}' ">수정</button></td>
        <td><button type="button" onclick="location.href='delete?num=${dto.num}' ">삭제</button></td>
        </c:if>
    </tr>
</c:forEach>
</table>
<button type="button" onclick="location.href='insert'">등록</button>
</body>
</html>