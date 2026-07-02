package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.MixingPile;
import com.ruoyi.teach.mapper.MixingPileMapper;
import com.ruoyi.teach.service.IMixingPileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MixingPileServiceImpl implements IMixingPileService {
    private final MixingPileMapper mapper;

    @Override public List<MixingPile> findByConditions(String pileCode, String pileName, String status) {
        return mapper.findByConditions(pileCode, pileName, status);
    }
    @Override public MixingPile getById(Long id) { return mapper.getById(id); }
    @Override public int add(MixingPile pile) { pile.setCreateTime(new Date()); return mapper.add(pile); }
    @Override public int update(MixingPile pile) { pile.setUpdateTime(new Date()); return mapper.update(pile); }
    @Override public int deleteById(Long id) { return mapper.deleteById(id); }
}
