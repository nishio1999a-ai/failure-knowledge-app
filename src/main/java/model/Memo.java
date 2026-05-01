package model;

import java.sql.Timestamp;

public class Memo {
	private int memoId;
	private int userId;
	private String content;
	private Timestamp createdAt;
	
	public int getMemoId() {
		return memoId;
	}
	
	public void setMemoId(int memoId) {
		this.memoId = memoId;
	}
	
	public int getUserId() {
		return userId;
	}
	
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public String getContent() {
		return content;
	}
	
	public void setContent(String content) {
		this.content = content;
	}
	
	public Timestamp getCreatedAt() {
		return createdAt;
	}
	
	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
}
