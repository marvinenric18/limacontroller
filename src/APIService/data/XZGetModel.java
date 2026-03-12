package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class XZGetModel {

	public String filter_type;

	@JsonProperty("filter_type")
	public String getFilter_type() {
		return filter_type;
	}

	public void setFilter_type(String filter_type) {
		this.filter_type = filter_type;
	}
	
	
}
