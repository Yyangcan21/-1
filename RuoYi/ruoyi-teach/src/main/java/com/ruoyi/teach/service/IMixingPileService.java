package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.MixingPile;
import java.util.List;

public interface IMixingPileService {
    List<MixingPile> findByConditions(String pileCode, String pileName, String status);
    MixingPile getById(Long id);
    int add(MixingPile pile);
    int update(MixingPile pile);
    int deleteById(Long id);
}
