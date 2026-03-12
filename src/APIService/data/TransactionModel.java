package APIService.data;


import com.fasterxml.jackson.annotation.JsonProperty;

public class TransactionModel {

	public Integer transaction_id;
	public String date_start;
	public String date_end;
	public String sorting;
	public String filter_data;
	public int data_counts;
	public int page_number;
	public String fullname;
	public String type;
	
	
	@JsonProperty("transaction_id")
	public Integer getTransaction_id() {
		return transaction_id;
	}
	public void setTransaction_id(Integer transaction_id) {
		this.transaction_id = transaction_id;
	}
	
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
	@JsonProperty("sorting")
	public String getSorting() {
		return sorting;
	}
	public void setSorting(String sorting) {
		this.sorting = sorting;
	}
	
	@JsonProperty("filter_data")
	public String getFilter_data() {
		return filter_data;
	}
	public void setFilter_data(String filter_data) {
		this.filter_data = filter_data;
	}
	
	@JsonProperty("data_counts")
	public int getData_counts() {
		return data_counts;
	}
	public void setData_counts(int data_counts) {
		this.data_counts = data_counts;
	}
	
	@JsonProperty("page_number")
	public int getPage_number() {
		return page_number;
	}
	
	public void setPage_number(int page_number) {
		this.page_number = page_number;
	}
	
	@JsonProperty("fullname")
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	
	@JsonProperty("type")
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	

	
	
	
}