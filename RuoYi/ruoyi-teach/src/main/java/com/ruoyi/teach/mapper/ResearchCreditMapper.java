package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.ResearchCredit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ResearchCreditMapper {
    List<ResearchCredit> findByConditions(@Param("studentNo") String studentNo,
                                          @Param("studentName") String studentName,
                                          @Param("year") String year);
    ResearchCredit getById(@Param("id") Long id);
    int add(ResearchCredit credit);
    int update(ResearchCredit credit);
    int deleteById(@Param("id") Long id);
}
