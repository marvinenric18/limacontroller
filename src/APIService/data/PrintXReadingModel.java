package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PrintXReadingModel {

	public Integer x_report_id;

	public Integer user_id;
	
	@JsonProperty("x_report_id")
	public Integer getX_report_id() {
		return x_report_id;
	}

	public void setX_report_id(Integer x_report_id) {
		this.x_report_id = x_report_id;
	}

	@JsonProperty("user_id")
	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
	
}
