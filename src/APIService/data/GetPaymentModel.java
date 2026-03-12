package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GetPaymentModel {

	String payment_intent;
	String client_key;
	
	@JsonProperty("payment_intent")
	public String getPayment_intent() {
		return payment_intent;
	}
	public void setPayment_intent(String payment_intent) {
		this.payment_intent = payment_intent;
	}
	
	@JsonProperty("client_key")
	public String getClient_key() {
		return client_key;
	}
	public void setClient_key(String client_key) {
		this.client_key = client_key;
	}
	
	
	
	
}
