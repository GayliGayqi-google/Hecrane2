package com.ruoyi.biz.service.impl;

import java.util.ArrayList;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.core.domain.TreeSelect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.biz.mapper.BizDocumentCategoryMapper;
import com.ruoyi.biz.domain.BizDocumentCategory;
import com.ruoyi.biz.service.IBizDocumentCategoryService;

/**
 * 分类管理Service业务层处理
 *
 * @author ruoyi
 * @date 2026-03-14
 */
@Service
public class BizDocumentCategoryServiceImpl implements IBizDocumentCategoryService
{
    @Autowired
    private BizDocumentCategoryMapper bizDocumentCategoryMapper;

    @Override
    public BizDocumentCategory selectBizDocumentCategoryByCategoryId(Long categoryId)
    {
        return bizDocumentCategoryMapper.selectBizDocumentCategoryByCategoryId(categoryId);
    }

    @Override
    public List<BizDocumentCategory> selectBizDocumentCategoryList(BizDocumentCategory bizDocumentCategory)
    {
        return bizDocumentCategoryMapper.selectBizDocumentCategoryList(bizDocumentCategory);
    }

    @Override
    public int insertBizDocumentCategory(BizDocumentCategory bizDocumentCategory)
    {
        bizDocumentCategory.setCreateTime(DateUtils.getNowDate());
        return bizDocumentCategoryMapper.insertBizDocumentCategory(bizDocumentCategory);
    }

    @Override
    public int updateBizDocumentCategory(BizDocumentCategory bizDocumentCategory)
    {
        bizDocumentCategory.setUpdateTime(DateUtils.getNowDate());
        return bizDocumentCategoryMapper.updateBizDocumentCategory(bizDocumentCategory);
    }

    @Override
    public int deleteBizDocumentCategoryByCategoryIds(Long[] categoryIds)
    {
        return bizDocumentCategoryMapper.deleteBizDocumentCategoryByCategoryIds(categoryIds);
    }

    @Override
    public int deleteBizDocumentCategoryByCategoryId(Long categoryId)
    {
        return bizDocumentCategoryMapper.deleteBizDocumentCategoryByCategoryId(categoryId);
    }

    /**
     * 【极度简化版】直接返回原始数据，树形逻辑全交给前端处理
     */
    @Override
    public List<TreeSelect> buildCategoryTreeSelect(List<BizDocumentCategory> categories)
    {
        List<TreeSelect> result = new ArrayList<>();
        for (BizDocumentCategory category : categories)
        {
            TreeSelect ts = new TreeSelect();
            ts.setId(category.getCategoryId());
            ts.setLabel(category.getCategoryName());
            // 不在这里处理 children，避免泛型报错
            result.add(ts);
        }
        return result;
    }
}