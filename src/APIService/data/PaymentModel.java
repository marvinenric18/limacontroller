package APIService.data;


import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentModel {

	public Integer user_id;
	public Integer rfid_classification_type_id;
	public String card_number;
	public Integer amount;
	public Integer paid_amount;
	public Integer change;
	public String gate;

	
	
	@JsonProperty("user_id")
	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}

	@JsonProperty("rfid_classification_type_id")
	public Integer getRfid_classification_type_id() {
		return rfid_classification_type_id;
	}

	public void setRfid_classification_type_id(Integer rfid_classification_type_id) {
		this.rfid_classification_type_id = rfid_classification_type_id;
	}
	

	@JsonProperty("card_number")
	public String getCard_number() {
		return card_number;
	}
	
	public void setCard_number(String card_number) {
		this.card_number = card_number;
	}
	
	@JsonProperty("amount")
	public Integer getAmount() {
		return amount;
	}
	
	public void setAmount(Integer amount) {
		this.amount = amount;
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

	@JsonProperty("gate")
	public String getGate() {
		return gate;
	}
	public void setGate(String gate) {
		this.gate = gate;
	}
	
	
}

