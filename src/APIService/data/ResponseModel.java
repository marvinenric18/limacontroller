package APIService.data;

public class ResponseModel {
	public String statusConnection = null;
	public Integer count = null;
	public String getStatusConnection() {
		return statusConnection;
	}
	public void setStatusConnection(String statusConnection) {
		this.statusConnection = statusConnection;
	}
	public int getCount() {
		return count;
	}
	public void setCount(Integer count) {
		this.count = count;
	}
}