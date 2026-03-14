package com.ruoyi.biz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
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

    /**
     * 查询分类管理
     * 
     * @param categoryId 分类管理主键
     * @return 分类管理
     */
    @Override
    public BizDocumentCategory selectBizDocumentCategoryByCategoryId(Long categoryId)
    {
        return bizDocumentCategoryMapper.selectBizDocumentCategoryByCategoryId(categoryId);
    }

    /**
     * 查询分类管理列表
     * 
     * @param bizDocumentCategory 分类管理
     * @return 分类管理
     */
    @Override
    public List<BizDocumentCategory> selectBizDocumentCategoryList(BizDocumentCategory bizDocumentCategory)
    {
        return bizDocumentCategoryMapper.selectBizDocumentCategoryList(bizDocumentCategory);
    }

    /**
     * 新增分类管理
     * 
     * @param bizDocumentCategory 分类管理
     * @return 结果
     */
    @Override
    public int insertBizDocumentCategory(BizDocumentCategory bizDocumentCategory)
    {
        bizDocumentCategory.setCreateTime(DateUtils.getNowDate());
        return bizDocumentCategoryMapper.insertBizDocumentCategory(bizDocumentCategory);
    }

    /**
     * 修改分类管理
     * 
     * @param bizDocumentCategory 分类管理
     * @return 结果
     */
    @Override
    public int updateBizDocumentCategory(BizDocumentCategory bizDocumentCategory)
    {
        bizDocumentCategory.setUpdateTime(DateUtils.getNowDate());
        return bizDocumentCategoryMapper.updateBizDocumentCategory(bizDocumentCategory);
    }

    /**
     * 批量删除分类管理
     * 
     * @param categoryIds 需要删除的分类管理主键
     * @return 结果
     */
    @Override
    public int deleteBizDocumentCategoryByCategoryIds(Long[] categoryIds)
    {
        return bizDocumentCategoryMapper.deleteBizDocumentCategoryByCategoryIds(categoryIds);
    }

    /**
     * 删除分类管理信息
     * 
     * @param categoryId 分类管理主键
     * @return 结果
     */
    @Override
    public int deleteBizDocumentCategoryByCategoryId(Long categoryId)
    {
        return bizDocumentCategoryMapper.deleteBizDocumentCategoryByCategoryId(categoryId);
    }
}
