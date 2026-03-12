package APIService.data;


import com.fasterxml.jackson.annotation.JsonProperty;

public class XReadingModel {

	
	public Integer user_id;
	public Integer cash_in_drawer;
	public Integer is_reset_fund;
	//public String name;
	
	
	@JsonProperty("user_id")
	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
	
	@JsonProperty("cash_in_drawer")
	public Integer getCash_in_drawer() {
		return cash_in_drawer;
	}

	public void setCash_in_drawer(Integer cash_in_drawer) {
		this.cash_in_drawer = cash_in_drawer;
	}

	@JsonProperty("is_reset_fund")
	public Integer getIs_reset_fund() {
		return is_reset_fund;
	}

	public void setIs_reset_fund(Integer is_reset_fund) {
		this.is_reset_fund = is_reset_fund;
	}

	/*
	@JsonProperty("name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	*/

}
