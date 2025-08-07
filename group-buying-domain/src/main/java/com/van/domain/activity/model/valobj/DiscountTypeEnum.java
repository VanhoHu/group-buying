package com.van.domain.activity.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum  DiscountTypeEnum {

    ALL_USERS(0, "基础优惠"),
    TAG_USERS(1, "人群标签"),
    ;

    private Integer code;
    private String info;

    public static DiscountTypeEnum get(Integer code) {
        switch (code) {
            case 0:
                return ALL_USERS;
            case 1:
                return TAG_USERS;
            default:
                throw new RuntimeException("err code!");
        }
    }

}
