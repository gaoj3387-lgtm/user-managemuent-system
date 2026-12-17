<%@page language="java" import="java.util.*" contentType="text/html; charset=utf-8"%>
<%@page import="co.jp.netwisdom.dto.UserinfoHobbyDto"%>
<%@page import="co.jp.netwisdom.dto.HobbyDto"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>


<html>
<head>
<script src="jquery-3.2.1.min.js">
</script>
<script>
function executeAjax(){
	var sex;
	if(document.getElementsByName("sex")[0].checked){
		sex = 0;
	}else{
		sex = 1;
	}
	var major = document.getElementById("major").value;
	$.ajax({
	    url : 'searchUsers.do?sex=' + sex + '&major=' + major + '&username=' + document.getElementById("username").value,
	    type : 'post', // 数据发送方式
	    dataType : 'json', // 接受数据格式
	    error : function(users) {
	    	alert("ajax请求失败!!!");
    	},
	    async : true,// 异步加载
	    success : function(users) {
	    	//将数据反应到前台表单
    		while($("#userTable tr").length>1){
    			$("#userTable tr").eq(1).remove();
    		}
	    	for(var i=0;i<users.datas.length;i++){
	    		username = users.datas[i].username;
				password = users.datas[i].password;
				sex = users.datas[i].sex;
				if(sex == 0){
					sex = "男";
				}else{
					sex = "女";
				}
				hobbys = users.datas[i].hobbys;
				major = users.datas[i].major;
				if(major == 0){
					major = "软件工程";
				}else if(major == 1){
					major = "英语";
				}else{
                    major = "数学";
				}
				intro = users.datas[i].intro;
				//颜色控制
				var bgcolor;
				if(i%2==0){
					bgcolor="#A4D3EE";
				}else{
					bgcolor="#7FFFD4";
				}
				var userTr = '<tr bgcolor="'+ bgcolor + '">'+
						'<td><input type="checkbox"></td>'+
						'<td>'  + '<a href="userUpdateInit.do?username=' + username + '">' + username + '</a>' +  '</td>'+
						'<td>' + password  + '</td>'+
						'<td>' + sex  + '</td>'+
						'<td>' + hobbys  + '</td>'+
						'<td>' + major  + '</td>'+
						'<td>' + intro  + '</td>'+ 
						'<td style="width:20"><input type="button" value="更新"' + " onClick=changeToUpdatePage('" + username + "')" +'></td>' +
						'<td style="width:20"><input type="button" value="删除"' + " onClick=delUser('" + username + "')" +'></td>' +
						'</tr>';
                $("#userTable").append(userTr);
            }
	    	$("#userTable").append('<tr bgcolor="#A4D3EE" align="center"><td colspan="9"><input onclick="delAction()" type="submit" value="<spring:message code="allDel"/>"></td></tr>');
	    	
	    }
	});
}

function changeToUpdatePage(username){
	window.location="userUpdateInit.do?username=" + username;
}
function delUser(username){
	window.location="userDel.do?username=" + username;
}

function delAll(){
	if(document.getElementById("allCheckBox").checked){
		var checkboxs = document.getElementsByName("check");
		for(var i=0;i<checkboxs.length;i++){
			checkboxs[i].checked = true;
		}
	}else{
		var checkboxs = document.getElementsByName("check");
		for(var i=0;i<checkboxs.length;i++){
			checkboxs[i].checked = false;
		}
	}
}

function delAction(){
	document.getElementById("form").action = 'delAll.do';
}

</script>

<title>课后练习题</title>
</head>


<body>
	<form action="userSearch.do" id="form">
		姓名:<input id="username" name="username" onblur="executeAjax()"><br>
		<spring:message  code="sex"/>:
		<input type="radio" name="sex" checked  id="sex1" value="0" onblur="executeAjax()">
		<spring:message  code="male"/>
		<input type="radio"  name="sex" id="sex2"  value="1" onblur="executeAjax()">
		<spring:message  code="famale"/><br>
		<spring:message  code="major"/>:
		<select id="major" name="major" onblur="executeAjax()">
		    <option value="" onblur="executeAjax()"></option>
			<option value="0" onblur="executeAjax()"><spring:message  code="software"/></option>
			<option value="1" onblur="executeAjax()"><spring:message  code="english"/></option>
			<option value="2" onblur="executeAjax()"><spring:message  code="math"/></option>
		</select><br>
		<input id="search" type="submit" value="<spring:message  code="search"/>"><br><br>
		<spring:message  code="searchList"/>
		<hr>
		
		<% List<UserinfoHobbyDto> dtos = (List<UserinfoHobbyDto>)request.getAttribute("dtos");%>
			<% if(dtos != null){%>
			<table border="1" align="center" width="90%" id="userTable">
			<tr bgcolor="grey">
			<td style="width:5"><input type="checkbox" id="allCheckBox" onclick="delAll()"></td>
			<td><spring:message  code="username"/></td>
			<td><spring:message  code="password"/></td>
			<td><spring:message  code="sex"/></td>
			<td><spring:message  code="hobby"/></td>
			<td><spring:message  code="major"/></td>
			<td><spring:message  code="intro"/></td>
			<td style="width:20"><spring:message  code="update"/></td>
			<td style="width:20"><spring:message  code="delete" /></td>
			</tr>
				<% int line=0; %>	
				<% for(UserinfoHobbyDto dto : dtos){ 
				    line++;%>	
					<% if(line%2 == 0 ){%><tr bgcolor="#A4D3EE">
					<%}else {%> <tr bgcolor="#7FFFD4"><%}%>
					<td style="width:5"><input type="checkbox" name="check" value="<%=dto.getUsername()%>"></td>
					<td><a href="userUpdateInit.do?username=<%=dto.getUsername()%>"><%=dto.getUsername()%></a></td>
					<td><%=dto.getPassword()%></td>
					<td>
					<%if("0".equals(dto.getSex())){%>
						<spring:message  code="male"/>
					<%}else{%>
						<spring:message  code="famale"/>
					<%}%>
					</td>
					<td>
					<%=dto.getHobbys()%>
					</td>
					<td>
					<%if("0".equals(dto.getMajor())){%>
						<spring:message  code="software"/>
					<%}%>
					<%if("1".equals(dto.getMajor())){%>
						<spring:message  code="english"/>
					<%}%>
					<%if("2".equals(dto.getMajor())){%>
						<spring:message  code="math"/>
					<%}%>
					</td>
					<td><%=dto.getIntro()%></td>
					<td style="width:20"><input type="button" onClick="changeToUpdatePage('<%=dto.getUsername()%>')" value="<spring:message  code="update"/>"></td>
					<td style="width:20"><input type="button" onClick="delUser('<%=dto.getUsername()%>')" value="<spring:message  code="delete"/>"></td>
					
					</tr>
				<%}%>	
				<tr bgcolor="#A4D3EE" align="center"><td colspan="9"><input onclick="delAction()" type="submit" value="<spring:message  code="allDel"/>"></td></tr>
				</table>
			<% }%>
	</form>
</body>
</html>