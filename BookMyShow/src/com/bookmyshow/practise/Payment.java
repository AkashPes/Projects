package com.bookmyshow.practise;

public class Payment {

		/*
		 * 	paymentId
			userId
			amount
			status (enum → SUCCESS, FAILED, PENDING, CANCELLED)
		 **/
		private int paymentId; 
		private int userId; 
		private int amount; 
		private Status status;
		public Payment(int paymentId, int userId, int amount, Status status) {
			super();
			this.paymentId = paymentId;
			this.userId = userId;
			this.amount = amount;
			this.status = status;
		}
		
		public int getPaymentId() {
			return paymentId;
		}
		public void setPaymentId(int paymentId) {
			this.paymentId = paymentId;
		}
		public int getUserId() {
			return userId;
		}
		public void setUserId(int userId) {
			this.userId = userId;
		}
		public int getAmount() {
			return amount;
		}
		public void setAmount(int amount) {
			this.amount = amount;
		}
		public Status getStatus() {
			return status;
		}
		public void setStatus(Status status) {
			this.status = status;
		} 
		
}
