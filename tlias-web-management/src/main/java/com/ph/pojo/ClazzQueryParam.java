package com.ph.pojo;

import org.springframework.format.annotation.DateTimeFormat;

public class ClazzQueryParam {
    private Integer page=1;
    private Integer pageSize=10;
    private String name;
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private String begin;
    @DateTimeFormat(pattern="yyyy-MM-dd")
    private String end;

    public ClazzQueryParam() {
    }

    public ClazzQueryParam(Integer page, Integer pageSize, String name, String begin, String end) {
        this.page = page;
        this.pageSize = pageSize;
        this.name = name;
        this.begin = begin;
        this.end = end;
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

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return begin
     */
    public String getBegin() {
        return begin;
    }

    /**
     * 设置
     * @param begin
     */
    public void setBegin(String begin) {
        this.begin = begin;
    }

    /**
     * 获取
     * @return end
     */
    public String getEnd() {
        return end;
    }

    /**
     * 设置
     * @param end
     */
    public void setEnd(String end) {
        this.end = end;
    }

    public String toString() {
        return "ClazzQueryParam{page = " + page + ", pageSize = " + pageSize + ", name = " + name + ", begin = " + begin + ", end = " + end + "}";
    }
}
