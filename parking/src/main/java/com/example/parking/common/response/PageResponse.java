package com.example.parking.common.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {

    private List<T> items;

    private Integer page;

    private Integer size;

    private Long totalItems;

    private Integer totalPages;

    private Boolean isLast;
}