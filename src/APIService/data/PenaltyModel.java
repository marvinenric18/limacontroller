package APIService.data;


import com.fasterxml.jackson.annotation.JsonProperty;

public class PenaltyModel {

	public Integer user_id;
	public Integer transaction_id;
	public String card_number;
	public String exit_gate; 
	public Integer penalty_amount;
	public Integer paid_amount;
	public Integer change;
	
	
	@JsonProperty("user_id")
    public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}

	@JsonProperty("transaction_id")
	public Integer getTransaction_id() {
		return transaction_id;
	}

	public void setTransaction_id(Integer transaction_id) {
		this.transaction_id = transaction_id;
	}

	
	@JsonProperty("card_number")
	 public String getCard_number() {
		return card_number;
	}

	public void setCard_number(String card_number) {
		this.card_number = card_number;
	}
	

	@JsonProperty("exit_gate")
	public String getExit_gate() {
		return exit_gate;
	}

	public void setExit_gate(String exit_gate) {
		this.exit_gate = exit_gate;
	}

	@JsonProperty("penalty_amount")
	public Integer getPenalty_amount() {
		return penalty_amount;
	}

	public void setPenalty_amount(Integer penalty_amount) {
		this.penalty_amount = penalty_amount;
	}

	@JsonProperty("paid_amount")
	public Integer getPaid_amount() {
		return paid_amount;
	}

	public void setPaid_amount(Integer paid_amount) {
		this.paid_amount = paid_amount;
	}
	
	@JsonProperty("change")
	public Integer getChange() {
		return change;
	}

	public void setChange(Integer change) {
		this.change = change;
	}	
}