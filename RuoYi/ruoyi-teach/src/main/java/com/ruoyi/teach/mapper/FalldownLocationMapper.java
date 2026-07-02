package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.FalldownLocation;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface FalldownLocationMapper {
    List<FalldownLocation> findAll();
}
