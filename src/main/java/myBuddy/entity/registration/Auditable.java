package myBuddy.entity.registration;

import java.util.Date;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

	@MappedSuperclass
	@EntityListeners(AuditingEntityListener.class)
	public abstract class Auditable<U>{
	
		@CreatedBy
		@Column(name="created_by")
		protected U createdBy;
		@LastModifiedBy
		@Column(name="updated_by")
		protected U updatedBy;
		@CreatedDate
		@Column(name="created_dt")
		 @Temporal(TemporalType.TIMESTAMP)
		protected Date createdDt;
		@LastModifiedDate
		@Column(name="updated_dt")
		 @Temporal(TemporalType.TIMESTAMP)
		protected Date updatedDt;
		public U getCreatedBy() {
			return createdBy;
		}
		public void setCreatedBy(U createdBy) {
			this.createdBy = createdBy;
		}
		public U getUpdatedBy() {
			return updatedBy;
		}
		public void setUpdatedBy(U updatedBy) {
			this.updatedBy = updatedBy;
		}
		public Date getCreatedDt() {
			return createdDt;
		}
		public void setCreatedDt(Date createdDt) {
			this.createdDt = createdDt;
		}
		public Date getUpdatedDt() {
			return updatedDt;
		}
		public void setUpdatedDt(Date updatedDt) {
			this.updatedDt = updatedDt;
		}
		
		
	
}
