package dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class BoardDto {
	private int num;
	private String writer;
	private String title;
	private String content;
	private String regtime;
}
