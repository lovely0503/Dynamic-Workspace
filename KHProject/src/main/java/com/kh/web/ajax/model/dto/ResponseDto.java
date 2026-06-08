package com.kh.web.ajax.model.dto;

public class ResponseDto {

	private String code;
	private String message;
	private Object data;
	public ResponseDto() {
		super();
	}
	public ResponseDto(String code, String message, Object data) {
		super();
		this.code = code;
		this.message = message;
		this.data = data;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Object getData() {
		return data;
	}
	public void setData(Object data) {
		this.data = data;
	}
	@Override
	public String toString() {
		return "ResponseDto [code=" + code + ", message=" + message + ", data=" + data + "]";
	}
	
}
