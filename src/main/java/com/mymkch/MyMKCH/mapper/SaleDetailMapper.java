package com.mymkch.MyMKCH.mapper;

import com.mymkch.MyMKCH.dto.SaleDetailDTO;
import com.mymkch.MyMKCH.model.SaleDetail;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SaleDetailMapper {
    SaleDetailDTO toSaleDetailDTO(SaleDetail saleDetail);
    SaleDetail toSaleDetail(SaleDetailDTO saleDetailDTO);
}
