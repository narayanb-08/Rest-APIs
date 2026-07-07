package com.nt.model;

import java.sql.Date;
import java.sql.Time;

import lombok.Data;

@Data
public class Patient {
	private String patientName;
	private String doctorName;
	private String date;
	private String time;
}
