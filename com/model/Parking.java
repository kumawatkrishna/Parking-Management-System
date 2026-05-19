package com.model;

public class Parking {
	private String vnumber;
	private String vtype;
	private String OwnerName;
	public String getVnumber() {
		return vnumber;
	}
	public String getVtype() {
		return vtype;
	}
	public String getOwnerName() {
		return OwnerName;
	}
	public void setVnumber(String vnumber) {
		this.vnumber = vnumber;
	}
	public void setVtype(String vtype) {
		this.vtype = vtype;
	}
	public void setOwnerName(String ownerName) {
		OwnerName = ownerName;
	}
	@Override
	public String toString() {
		return "Parking [vnumber=" + vnumber + ", vtype=" + vtype + ", OwnerName=" + OwnerName + "]";
	}
	

}
