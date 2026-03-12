package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RfidModel {

	public String card_number;
	public String entry_gate;
	public String type;
	
	
	@JsonProperty("card_number")
	public String getCard_number() {
		return card_number;
	}

	public void setCard_number(String card_number) {
		this.card_number = card_number;
	}
	
	
	@JsonProperty("entry_gate")
	public String getEntry_gate() {
		return entry_gate;
	}

	public void setEntry_gate(String entry_gate) {
		this.entry_gate = entry_gate;
	}

	@JsonProperty("type")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
}
