
package com.emp.bean;


public class EmpBean {
    private int sid ;
    private String sname;
    public EmpBean(){
        super();
        
    }
    public EmpBean(int sid,String sname)
    {
        super();
        this.sid=sid;
        this.sname=sname;
        
    }
    public int getNo(){
        return sid;
    }
    public void setNo(int sid){
        this.sid=sid;
        
    }
    public String getName(){
        return sname;
        
    }
    public void setName(String sname){
        this.sname=sname;
    }
}
