package com.ohgiraffers.section02.provider;

import com.ohgiraffers.common.MenuDTO;
import org.apache.ibatis.annotations.InsertProvider;

public interface SqlBuilderMapper {

    @InsertProvider(type=SqlBuilderProvider.class, method="insertMenu")
    int insertMenu(MenuDTO menuDTO);
}
