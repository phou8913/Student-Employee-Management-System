package com.ph.pojo;

public class LogQueryParam {
    private Integer page=1;
    private Integer pageSize=10;


    public LogQueryParam() {
    }

    public LogQueryParam(Integer page, Integer pageSize) {
        this.page = page;
        this.pageSize = pageSize;
    }

    /**
     * 获取
     * @return page
     */
    public Integer getPage() {
        return page;
    }

    /**
     * 设置
     * @param page
     */
    public void setPage(Integer page) {
        this.page = page;
    }

    /**
     * 获取
     * @return pageSize
     */
    public Integer getPageSize() {
        return pageSize;
    }

    /**
     * 设置
     * @param pageSize
     */
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String toString() {
        return "LogQueryParam{page = " + page + ", pageSize = " + pageSize + "}";
    }
}
