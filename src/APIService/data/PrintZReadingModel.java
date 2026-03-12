package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PrintZReadingModel {

	public Integer z_report_id;

	public Integer user_id;
	//String cashier_name;

	@JsonProperty("z_report_id")
	public Integer getZ_report_id() {
		return z_report_id;
	}

	public void setZ_report_id(Integer z_report_id) {
		this.z_report_id = z_report_id;
	}

	@JsonProperty("user_id")
	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
}
