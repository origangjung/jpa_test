<%@page import="java.io.*,java.util.*,jsy.jpa.service.*,jsy.jpa.model.*"
				contentType="text/html; charset=utf8"%>	
<%
	Long publisherId = Long.parseLong(request.getParameter("publisherId"));
	PublisherService ps = new PublisherService();
	Publisher publisher = ps.selectPublisherByPrimaryKey(publisherId);
%>
출판사아이디: <%= publisher.getPublisherId() %> <br>
책이름: <%= publisher.getName() %> <br>