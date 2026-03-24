function saveUser() {
	//javascript 
	//var userName = document.getElementById("uname").value;

	// jqury by using ID attribute
	//var userName = $("#uname").val();

	// jquery by usin class attribute
	//var userName = $(".uname2").val();

	var userName = $("#uname").val();
	var address = $("#uaddress").val();
	var phoneNo = $("#phno").val();
	var email = $("#email").val();
	var password = $("#pass").val();

	//alert(userName + "" + address+ "" + phoneNo +" "+ email +" "+ password);

	var settings = {
		"url": "http://localhost:8080/api/user/saveUser",
		"method": "POST",
		"timeout": 0,
		"headers": {
			"Content-Type": "application/json"
		},
		"data": JSON.stringify({
			"name": userName,
			"address": address,
			"phno": phoneNo,
			"email": email,
			"password": password
		}),
	};

	$.ajax(settings).done(function(response) {
		if (response != null) {
			alert("User created sucessfully..");
			window.location.href = "userlogin.html"
		} else {
			alert("User not created sucessfully..");
			window.location.href = "userregister.html"
		}
	});

}

function userlogin() {
	var email = $("#uemail").val();
	var password = $("#upass").val();

	if (validateLoginDetalis(email, password)) {

		var settings = {
			"url": "http://localhost:8080/api/user/login?email=" + email + "&password=" + password,
			"method": "GET",
			"timeout": 0,
		};

		$.ajax(settings).done(function(response) {
			if (response != null) {
				alert("User created sucessfully..");
				window.location.href = "productDashboard.html"
			} else {
				alert("User not created sucessfully..");
				window.location.href = "userlogin.html"
			}
		});
	} else {
		alert("Please check your email and password")
	}

}

function validateLoginDetalis(email, password) {
	var flag = true;
	var emailpattern = "[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$";
	var passwordpattern="(?=.*\d)(?=.*[a-z])(?=.*[A-Z]).{8,}";
	
	if (email == null || email=="" || emailpattern.match(email) ==null) {
		$('#emailerror').css("display", "block");
		flag = false;
	} else {
		$('#emailerror').css("display", "none");
		flag = true;
	}

	if (password == null || password=="" || passwordpattern.match(password) ==null) {
		$('#Passworderror').css("display", "block");
		flag = false;
	} else {
		$('#Passworderror').css("display", "none");
		flag = true;
	}
}