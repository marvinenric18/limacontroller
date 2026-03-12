package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ZReadingModel {

	public Integer cash_in_drawer;
    //public String name;
	public String user_id;
	
	@JsonProperty("cash_in_drawer")
	public Integer getCash_in_drawer() {
		return cash_in_drawer;
	}
	public void setCash_in_drawer(Integer cash_in_drawer) {
		this.cash_in_drawer = cash_in_drawer;
	}
	
	@JsonProperty("user_id")
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	
	
	
}
