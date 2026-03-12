package APIService.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExportBookSaleReportModel {

	public String date_start;
	public String date_end;
	
	@JsonProperty("date_start")
	public String getDate_start() {
		return date_start;
	}
	public void setDate_start(String date_start) {
		this.date_start = date_start;
	}
	
	@JsonProperty("date_end")
	public String getDate_end() {
		return date_end;
	}
	public void setDate_end(String date_end) {
		this.date_end = date_end;
	}
	
	
}
