<%@page import="java.util.ArrayList"%>
<table border="1">
   <% ArrayList<String> fruits = (ArrayList<String>)request.getAttribute("fruitsList"); 
       for(String fruit: fruits){%>
       		<tr><td><%=fruit %></td></tr>
   <% } %>
   		
</table>
