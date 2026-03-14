package com.ruoyi.biz.controller;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.biz.domain.BizDocumentCategory;
import com.ruoyi.biz.service.IBizDocumentCategoryService;

/**
 * 文档分类Controller
 *
 * @author ruoyi
 * @date 2026-03-14
 */
@RestController
@RequestMapping("/category/documentCategory")
public class BizDocumentCategoryController extends BaseController
{
    @Autowired
    private IBizDocumentCategoryService bizDocumentCategoryService;

    /**
     * 查询文档分类列表（标准分页）
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocumentCategory bizDocumentCategory)
    {
        startPage();
        List<BizDocumentCategory> list = bizDocumentCategoryService.selectBizDocumentCategoryList(bizDocumentCategory);
        return getDataTable(list);
    }

    /**
     * 查询文档分类下拉树结构
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:list')")
    @GetMapping("/treeselect")
    public AjaxResult treeselect(BizDocumentCategory bizDocumentCategory)
    {
        List<BizDocumentCategory> list = bizDocumentCategoryService.selectBizDocumentCategoryList(bizDocumentCategory);
        return AjaxResult.success(bizDocumentCategoryService.buildCategoryTreeSelect(list));
    }

    /**
     * 获取文档分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable("categoryId") Long categoryId)
    {
        return success(bizDocumentCategoryService.selectBizDocumentCategoryByCategoryId(categoryId));
    }

    /**
     * 新增文档分类
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:add')")
    @Log(title = "文档分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocumentCategory bizDocumentCategory)
    {
        return toAjax(bizDocumentCategoryService.insertBizDocumentCategory(bizDocumentCategory));
    }

    /**
     * 修改文档分类
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:edit')")
    @Log(title = "文档分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocumentCategory bizDocumentCategory)
    {
        return toAjax(bizDocumentCategoryService.updateBizDocumentCategory(bizDocumentCategory));
    }

    /**
     * 删除文档分类
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:remove')")
    @Log(title = "文档分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryIds}")
    public AjaxResult remove(@PathVariable Long[] categoryIds)
    {
        return toAjax(bizDocumentCategoryService.deleteBizDocumentCategoryByCategoryIds(categoryIds));
    }
}