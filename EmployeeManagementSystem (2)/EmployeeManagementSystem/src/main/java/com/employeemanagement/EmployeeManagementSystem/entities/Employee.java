//package com.employeemanagement.EmployeeManagementSystem.entities;
//
//
//	import java.util.Objects;
//
//	import jakarta.persistence.Entity;
//	import jakarta.persistence.Id;
//
//	@Entity
//	public class Employee {
//		
//		@Id
//		private int id;
//		private String name;
//		private String post;
//		private double salary;
//		
//		
//		public Employee() {
//			super();
//			// TODO Auto-generated constructor stub
//		}
//		public int getId() {
//			return id;
//		}
//		public void setId(int id) {
//			this.id = id;
//		}
//		public String getName() {
//			return name;
//		}
//		public void setName(String name) {
//			this.name = name;
//		}
//		public String getPost() {
//			return post;
//		}
//		public void setPost(String post) {
//			this.post = post;
//		}
//		public double getSalary() {
//			return salary;
//		}
//		public void setSalary(double salary) {
//			this.salary = salary;
//		}
//		@Override
//		public int hashCode() {
//			return Objects.hash(id, name, post, salary);
//		}
//		@Override
//		public boolean equals(Object obj) {
//			if (this == obj)
//				return true;
//			if (obj == null)
//				return false;
//			if (getClass() != obj.getClass())
//				return false;
//			Employee other = (Employee) obj;
//			return id == other.id && Objects.equals(name, other.name) && Objects.equals(post, other.post)
//					&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
//		}
//		@Override
//		public String toString() {
//			return "Employee [id=" + id + ", name=" + name + ", post=" + post + ", salary=" + salary + "]";
//		}	
//	}
//
