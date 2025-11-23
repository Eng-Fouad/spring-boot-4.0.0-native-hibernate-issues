package io.fouad.backend;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

public record PageContainer<T>(
	List<T> elements,
	int currentPageIndex, // 0 based
	int totalPages
) {
	public static <T1> PageContainer<T1> ofPage(Page<T1> page) {
		return new PageContainer<>(page.getContent(), page.getNumber(), page.getTotalPages());
	}
	
	public static <T1, T2> PageContainer<T2> ofPage(Page<T1> page, Function<T1, T2> mapper) {
		return new PageContainer<>(page.getContent()
									   .stream()
									   .map(mapper)
									   .toList(),
								   page.getNumber(), page.getTotalPages());
	}
}