<%@page language="java" import="java.util.*" contentType="text/html; charset=utf-8"%>
<%@page import="co.jp.netwisdom.dto.UserinfoHobbyDto"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<html>
<head>
<title>用户注册画面</title>
<script src="jquery-3.2.1.min.js">
</script>
<script>
function changeActionName(actionName){
	document.getElementById("form").action = actionName;
	document.getElementById("username").disabled = false;
}
function executeAjax(){
	$.ajax({
	    url : 'userNameCheck.do?username=' + document.getElementById("username").value,
	    type : 'post', // 数据发送方式
	    dataType : 'text', // 接受数据格式
	    error : function(flag) {
    	},
	    async : true,// 异步加载
	    success : function(flag) {
	    	if(flag == "0"){
	    		//没有被注册
	    		document.getElementById("flag").innerHTML="";
	    		document.getElementById("regButton").disabled = false;
	    	}else{
	    		//已经被注册
	    		document.getElementById("flag").innerHTML="用户名已经存在!!!";
	    		document.getElementById("regButton").disabled = "disabled";
	    	}
	    }
	});
}
</script>

</head>

<%UserinfoHobbyDto dto = (UserinfoHobbyDto)request.getAttribute("dto"); %>
<%if(dto!=null){ %>
<body>
	<form action="userUpdate.do" id="form">
		<spring:message code="username"/>:<input disabled id="username" name="username" value="<%=dto.getUsername() %>"><br>
		<spring:message code="password"/>:<input type="password" id="password" name="password" value="<%=dto.getPassword() %>"><br>
		<spring:message code="sex"/>:<input type="radio" name="sex" checked  id="sex1" value="0" <% if("0".equals(dto.getSex())){%>checked<% }%>><spring:message code="male"/>
		<input type="radio"  name="sex" id="sex2"  value="1" <% if("1".equals(dto.getSex())){%>checked<% }%>><spring:message code="famale"/><br>
		<spring:message code="hobby"/>:
		<input type="checkbox" name="hobby" value="0" <%if(dto.getHobbys().contains("0")) {%>checked<%}%>><spring:message code="soccer"/>
		<input type="checkbox" name="hobby" value="1" <%if(dto.getHobbys().contains("1")) {%>checked<%}%>><spring:message code="basket"/>
		<input type="checkbox" name="hobby" value="2" <%if(dto.getHobbys().contains("2")) {%>checked<%}%>><spring:message code="tennis"/>
		<br>
		
		<spring:message code="major"/>:<select id="major" name="major">
			<option value="0" <%if("0".equals(dto.getMajor())){ %>selected<% }%>><spring:message code="software"/></option>
			<option value="1" <%if("1".equals(dto.getMajor())){ %>selected<% }%>><spring:message code="english"/></option>
			<option value="2" <%if("2".equals(dto.getMajor())){ %>selected<% }%>><spring:message code="math"/></option>
		</select><br>
		<spring:message code="intro"/>:<br><textarea id="intro" name="intro"><%=dto.getIntro() %></textarea><br>
		
		<input type="submit" value="<spring:message code="userUpdate"/>" onclick="changeActionName('userUpdate.do')">
		<input type="submit" value="<spring:message code="userDel"/>" onclick="changeActionName('userDel.do')">
		<input type="button" value="<spring:message code="reset"/>">
	</form>
</body>
<%}else{%>
<body>
	<form action="userRegister.do">
		<spring:message code="username"/>:<input onblur="executeAjax()" id="username" name="username" value=""><font color="red" id="flag"></font><br>
		<spring:message code="password"/>:<input type="password" id="password" name="password" value=""><br>
		<spring:message code="sex"/>:<input type="radio" name="sex" checked  id="sex1" value="0"><spring:message code="male"/><input type="radio"  name="sex" id="sex2"  value="1"><spring:message code="famale"/><br>
		<spring:message code="hobby"/>:
		<input type="checkbox" name="hobby" value="0" ><spring:message code="soccer"/>
		<input type="checkbox" name="hobby" value="1" ><spring:message code="basket"/>
		<input type="checkbox" name="hobby" value="2" ><spring:message code="tennis"/>
		<br>
		
		<spring:message code="major"/>:<select id="major" name="major">
			<option value="0" ><spring:message code="software"/></option>
			<option value="1" ><spring:message code="english"/></option>
			<option value="2" ><spring:message code="math"/></option>
		</select><br>
		<spring:message code="intro"/>:<br><textarea id="intro" name="intro"></textarea><br>
		
		<input id="regButton" type="submit" value="<spring:message code="userRegister"/>">
		<input type="button" value="<spring:message code="reset"/>">
	</form>
</body>
<%}%>
</html>