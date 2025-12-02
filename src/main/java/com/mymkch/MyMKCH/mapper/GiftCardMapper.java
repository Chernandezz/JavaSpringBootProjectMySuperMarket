package com.mymkch.MyMKCH.mapper;

import com.mymkch.MyMKCH.dto.GiftCardDTO;
import com.mymkch.MyMKCH.model.GiftCard;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GiftCardMapper {
    GiftCardDTO toGiftCardDTO(GiftCard giftCard);
    GiftCard toGiftCard(GiftCardDTO giftCardDTO);
}
