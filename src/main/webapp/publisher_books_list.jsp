<%@page import="java.io.*,java.util.*,jsy.jpa.service.*,jsy.jpa.model.*"
        contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>출판사 및 전체 도서 목록 조회</title>
</head>
<body>

<%
    // URL에서 publisherId 파라미터를 읽습니다. (예: ?publisherId=1)
    String publisherIdParam = request.getParameter("publisherId");
    Publisher publisher = null;
    
    // ID 값이 유효한지 확인합니다.
    if (publisherIdParam != null && !publisherIdParam.isEmpty()) {
        try {
            Long publisherId = Long.parseLong(publisherIdParam);
            // Service 객체를 생성하고 데이터를 조회합니다.
            PublisherService ps = new PublisherService();
            publisher = ps.selectPublisherByPrimaryKey(publisherId);
            
        } catch (NumberFormatException e) {
            // 숫자 형식 오류 처리
            out.println("<p style='color:red;'>오류: 출판사 ID가 올바른 숫자 형식이 아닙니다.</p>");
        } catch (Exception e) {
            // 기타 데이터베이스 또는 서비스 오류 처리
            out.println("<p style='color:red;'>오류: 데이터를 조회하는 중 서버 오류가 발생했습니다.</p>");
            // 디버깅을 위해 스택 트레이스를 출력 (실제 서비스에서는 보안상 제외)
            // e.printStackTrace(); 
        }
    }
%>

<% if (publisher != null) { %>

    <h2>🏢 출판사 정보</h2>
    <p>
        **ID:** <%= publisher.getPublisherId() %><br>
        **이름:** <%= publisher.getName() %><br>
    </p>

    <hr>

    <h2>📚 소속 도서 목록 (<%= publisher.getBooks().size() %>권)</h2>

    <% if (!publisher.getBooks().isEmpty()) { %>
        <table border="1" style="width:50%;">
            <thead>
                <tr>
                    <th>Book ID</th>
                    <th>도서 제목</th>
                </tr>
            </thead>
            <tbody>
            <% 
                // Publisher 객체의 books 리스트에 접근 (JPA가 관계를 통해 자동으로 조회)
                for (Book book : publisher.getBooks()) { 
            %>
                <tr>
                    <td><%= book.getBookId() %></td>
                    <td><%= book.getTitle() %></td>
                </tr>
            <% } %>
            </tbody>
        </table>
    <% } else { %>
        <p>이 출판사에 등록된 도서가 없습니다.</p>
    <% } %>

<% } else { %>
    <h2>⚠️ 조회 결과 없음</h2>
    <p>조회하려는 출판사 ID(<%= publisherIdParam %>)에 해당하는 정보를 찾을 수 없거나 ID가 입력되지 않았습니다.</p>
<% } %>

</body>
</html>