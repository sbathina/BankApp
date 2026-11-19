package com.coding.exercise.bankapp.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransferDetails {

	@NotNull
	private Long fromAccountNumber;
	@NotNull
	private Long toAccountNumber;
	@NotNull
	@Positive
	private Double transferAmount;
}
