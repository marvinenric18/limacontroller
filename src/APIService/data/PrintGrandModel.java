package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PrintGrandModel {

	public Integer user_id;

	@JsonProperty("user_id")
	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
	
	
}
