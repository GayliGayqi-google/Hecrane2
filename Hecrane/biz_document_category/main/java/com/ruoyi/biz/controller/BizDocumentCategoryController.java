package com.ruoyi.biz.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.ruoyi.biz.domain.BizDocumentCategory;
import com.ruoyi.biz.service.IBizDocumentCategoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;

/**
 * 分类管理Controller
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
     * 查询分类管理列表
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:list')")
    @GetMapping("/list")
    public AjaxResult list(BizDocumentCategory bizDocumentCategory)
    {
        List<BizDocumentCategory> list = bizDocumentCategoryService.selectBizDocumentCategoryList(bizDocumentCategory);
        return success(list);
    }

    /**
     * 导出分类管理列表
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:export')")
    @Log(title = "分类管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocumentCategory bizDocumentCategory)
    {
        List<BizDocumentCategory> list = bizDocumentCategoryService.selectBizDocumentCategoryList(bizDocumentCategory);
        ExcelUtil<BizDocumentCategory> util = new ExcelUtil<BizDocumentCategory>(BizDocumentCategory.class);
        util.exportExcel(response, list, "分类管理数据");
    }

    /**
     * 获取分类管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable("categoryId") Long categoryId)
    {
        return success(bizDocumentCategoryService.selectBizDocumentCategoryByCategoryId(categoryId));
    }

    /**
     * 新增分类管理
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:add')")
    @Log(title = "分类管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocumentCategory bizDocumentCategory)
    {
        return toAjax(bizDocumentCategoryService.insertBizDocumentCategory(bizDocumentCategory));
    }

    /**
     * 修改分类管理
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:edit')")
    @Log(title = "分类管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocumentCategory bizDocumentCategory)
    {
        return toAjax(bizDocumentCategoryService.updateBizDocumentCategory(bizDocumentCategory));
    }

    /**
     * 删除分类管理
     */
    @PreAuthorize("@ss.hasPermi('category:documentCategory:remove')")
    @Log(title = "分类管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{categoryIds}")
    public AjaxResult remove(@PathVariable Long[] categoryIds)
    {
        return toAjax(bizDocumentCategoryService.deleteBizDocumentCategoryByCategoryIds(categoryIds));
    }
}
