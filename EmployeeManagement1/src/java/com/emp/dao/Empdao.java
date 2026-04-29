
package com.emp.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.emp.bean.EmpBean;

public class Empdao {
   public static List<EmpBean>view(){
    List<EmpBean> list=new ArrayList<EmpBean>();
		try{
			Connection con = DB.getcon();
			PreparedStatement ps=con.prepareStatement("select * from stud");
			ResultSet rs=ps.executeQuery();
			while(rs.next()){
                            
				EmpBean bean=new EmpBean();
				bean.setNo(rs.getInt("sid"));
				bean.setName(rs.getString("sname"));
				list.add(bean);
			}
			con.close();
			
		}
                                    catch(Exception e)
                                    {
                                        System.out.println(e);
                                    }
		
		return list;
	}
    //To update Employee data
  public static int update(EmpBean bean)
    {
	int status=0;
	try{
		Connection con=DB.getcon();
		PreparedStatement ps=con.prepareStatement("update stud set sname=? where sid=?");
		ps.setString(1,bean.getName());
                                    ps.setInt(2,bean.getNo());
            
		
		status=ps.executeUpdate();
                
		con.close();
	}
                    catch(Exception ex)
                    {
                        System.out.println(ex);
                    }
                    return status;
           }	//end of update
  //To delete employee
  public static int delete(int sid){
	int status=0;
	try{
		Connection con=DB.getcon();
		PreparedStatement ps=con.prepareStatement("delete from stud where sid=?");
		ps.setInt(1,sid);
		status=ps.executeUpdate();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}////end of delete
    public static EmpBean getRecordBySid(int sid){
	EmpBean bean=new EmpBean();
	try{
		Connection con=DB.getcon();
		PreparedStatement ps=con.prepareStatement("select * from stud where sid=?");
		ps.setInt(1,sid);
                
		ResultSet rs=ps.executeQuery();
		while(rs.next()){
			bean.setNo(rs.getInt(1));
			bean.setName(rs.getString(2));
			
		}
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	
	return bean;
    }
}


