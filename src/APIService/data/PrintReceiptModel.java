package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PrintReceiptModel {

	public Integer transaction_id;
	public Integer user_id;

	
	@JsonProperty("transaction_id")
	public Integer getTransaction_id() {
		return transaction_id;
	}

	public void setTransaction_id(Integer transaction_id) {
		this.transaction_id = transaction_id;
	}

	@JsonProperty("user_id")
	public Integer getUser_id() {
		return user_id;
	}

	public void setUser_id(Integer user_id) {
		this.user_id = user_id;
	}
}
