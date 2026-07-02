package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.MixingPile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface MixingPileMapper {
    List<MixingPile> findByConditions(@Param("pileCode") String pileCode,
                                      @Param("pileName") String pileName,
                                      @Param("status") String status);
    MixingPile getById(@Param("id") Long id);
    int add(MixingPile pile);
    int update(MixingPile pile);
    int deleteById(@Param("id") Long id);
}
