package myBuddy.Utility;

import java.security.SecureRandom;

public class Utils {

	public static StringBuilder generateOtp() {
		SecureRandom sr=new SecureRandom();
		StringBuilder otp=new StringBuilder();
		for(int i=0;i<6;i++)
			otp.append(sr.nextInt(10));
		return otp;
	}
	
	public static String otpText(String otp) {
	String otpText="<!DOCTYPE html>\r\n"
			+ "<html lang=\"en\">\r\n"
			+ "<head>\r\n"
			+ "    <meta charset=\"UTF-8\">\r\n"
			+ "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\r\n"
			+ "    <title>Your OTP Code</title>\r\n"
			+ "    <style>\r\n"
			+ "        body {\r\n"
			+ "            font-family: Arial, sans-serif;\r\n"
			+ "            background-color: #f8f8f8;\r\n"
			+ "            margin: 0;\r\n"
			+ "            padding: 0;\r\n"
			+ "        }\r\n"
			+ "        .email-container {\r\n"
			+ "            width: 100%;\r\n"
			+ "            max-width: 600px;\r\n"
			+ "            margin: 0 auto;\r\n"
			+ "            background-color: #ffffff;\r\n"
			+ "            padding: 20px;\r\n"
			+ "            border-radius: 10px;\r\n"
			+ "            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);\r\n"
			+ "        }\r\n"
			+ "        .header {\r\n"
			+ "            text-align: center;\r\n"
			+ "            margin-bottom: 20px;\r\n"
			+ "        }\r\n"
			+ "        .otp-code {\r\n"
			+ "            font-size: 36px;\r\n"
			+ "            font-weight: bold;\r\n"
			+ "            color: #4CAF50;\r\n"
			+ "            text-align: center;\r\n"
			+ "            margin: 20px 0;\r\n"
			+ "        }\r\n"
			+ "        .footer {\r\n"
			+ "            text-align: center;\r\n"
			+ "            font-size: 12px;\r\n"
			+ "            color: #888888;\r\n"
			+ "            margin-top: 30px;\r\n"
			+ "        }\r\n"
			+ "        .button {\r\n"
			+ "            display: inline-block;\r\n"
			+ "            background-color: #4CAF50;\r\n"
			+ "            color: white;\r\n"
			+ "            padding: 12px 25px;\r\n"
			+ "            text-align: center;\r\n"
			+ "            border-radius: 5px;\r\n"
			+ "            text-decoration: none;\r\n"
			+ "            font-weight: bold;\r\n"
			+ "        }\r\n"
			+ "        .button:hover {\r\n"
			+ "            background-color: #45a049;\r\n"
			+ "        }\r\n"
			+ "    </style>\r\n"
			+ "</head>\r\n"
			+ "<body>\r\n"
			+ "\r\n"
			+ "    <div class=\"email-container\">\r\n"
			+ "        <div class=\"header\">\r\n"
			+ "            <h2>OTP Verification</h2>\r\n"
			+ "            <p>We received a request to verify your account.</p>\r\n"
			+ "        </div>\r\n"
			+ "\r\n"
			+ "        <div class=\"otp-code\">\r\n"
			+ "            <p>"+otp+"</p>\r\n"
			+ "        </div>\r\n"
			+ "\r\n"
			+ "        <p>Enter this code in the required field to verify your identity. The code will expire in 10 minutes.</p>\r\n"
			+ "\r\n"
			+ "        <p>If you didn't request this, please ignore this email.</p>\r\n"
			+ "\r\n"
			+ "        <p class=\"footer\">\r\n"
			+ "            <a href=\"#\" class=\"button\">Verify Now</a>\r\n"
			+ "        </p>\r\n"
			+ "\r\n"
			+ "        <p class=\"footer\">This is an automated message. Please do not reply to this email.</p>\r\n"
			+ "    </div>\r\n"
			+ "\r\n"
			+ "</body>\r\n"
			+ "</html>\r\n"
			+ "";
	return otpText;
	}
}
