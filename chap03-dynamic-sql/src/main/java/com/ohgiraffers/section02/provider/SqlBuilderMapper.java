package com.ohgiraffers.section02.provider;

import com.ohgiraffers.common.MenuDTO;
import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.UpdateProvider;

public interface SqlBuilderMapper {

    @InsertProvider(type=SqlBuilderProvider.class, method="insertMenu")
    int insertMenu(MenuDTO menuDTO);

    @UpdateProvider(type=SqlBuilderProvider.class, method="updateMenu")
    int updateMenu(MenuDTO menuDTO);

    /* @Param 어노테이션을 통해 전달 파라미터의 이름을 설정할 수 있다. */
    @DeleteProvider(type=SqlBuilderProvider.class, method="deleteMenu")
    int deleteMenu(@Param("menuCode") int menuCode);
}
