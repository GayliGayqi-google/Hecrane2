package com.ruoyi.biz.service;

import java.util.List;
import com.ruoyi.common.core.domain.TreeSelect;
import com.ruoyi.biz.domain.BizDocumentCategory;

/**
 * 分类管理Service接口
 *
 * @author ruoyi
 * @date 2026-03-14
 */
public interface IBizDocumentCategoryService
{
    /**
     * 查询分类管理
     *
     * @param categoryId 分类管理主键
     * @return 分类管理
     */
    public BizDocumentCategory selectBizDocumentCategoryByCategoryId(Long categoryId);

    /**
     * 查询分类管理列表
     *
     * @param bizDocumentCategory 分类管理
     * @return 分类管理集合
     */
    public List<BizDocumentCategory> selectBizDocumentCategoryList(BizDocumentCategory bizDocumentCategory);

    /**
     * 新增分类管理
     *
     * @param bizDocumentCategory 分类管理
     * @return 结果
     */
    public int insertBizDocumentCategory(BizDocumentCategory bizDocumentCategory);

    /**
     * 修改分类管理
     *
     * @param bizDocumentCategory 分类管理
     * @return 结果
     */
    public int updateBizDocumentCategory(BizDocumentCategory bizDocumentCategory);

    /**
     * 批量删除分类管理
     *
     * @param categoryIds 需要删除的分类管理主键集合
     * @return 结果
     */
    public int deleteBizDocumentCategoryByCategoryIds(Long[] categoryIds);

    /**
     * 删除分类管理信息
     *
     * @param categoryId 分类管理主键
     * @return 结果
     */
    public int deleteBizDocumentCategoryByCategoryId(Long categoryId);

    /**
     * 构建分类下拉树结构
     *
     * @param categories 分类列表
     * @return 下拉树结构列表
     */
    public List<TreeSelect> buildCategoryTreeSelect(List<BizDocumentCategory> categories);
}