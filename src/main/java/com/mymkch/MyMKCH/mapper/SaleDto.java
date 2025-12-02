package com.mymkch.MyMKCH.mapper;

import com.mymkch.MyMKCH.model.Sale;
import com.mymkch.MyMKCH.model.SaleDetail;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SaleDto {
    SaleDto toSaleDto(Sale sale);
    Sale toSale(SaleDto saleDto);
}
