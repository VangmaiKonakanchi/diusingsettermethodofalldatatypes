package com.klu;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student
{
 //primitive
  int sid;
  String sname;
  String sgender;
  //wrapper Classes 
  Integer sage;
  Float smarks;
  //Array Data 
  String[] fsubjects;
  //collection 
  List<String> sheronames;
  Set<String> sfriends;
  Map<String, Integer> semmarks;
  //non primitive
  Course c1;
  public Student() 
  {
   
  }
  public int getSid()
  {
   return sid;
  }
  public void setSid(int sid)
  {
   this.sid = sid;
  }
  public String getSname() 
  {
   return sname;
  }
  public void setSname(String sname)
  {
   this.sname = sname;
  }
  public String getSgender()
  {
   return sgender;
  }
  public void setSgender(String sgender) 
  {
   this.sgender = sgender;
  }
  public Integer getSage()
  {
   return sage;
  }
  public void setSage(Integer sage)
  {
   this.sage = sage;
  }
  public Float getSmarks()
  {
   return smarks;
  }
  public void setSmarks(Float smarks) 
  {
   this.smarks = smarks;
  }
  public String[] getFsubjects()
  {
   return fsubjects;
  }
  public void setFsubjects(String[] fsubjects) 
  {
   this.fsubjects = fsubjects;
  }
  public List<String> getSheronames() 
  {
   return sheronames;
  }
  public void setSheronames(List<String> sheronames)
  {
   this.sheronames = sheronames;
  }
  public Set<String> getSfriends() 
  {
   return sfriends;
  }
  public void setSfriends(Set<String> sfriends) 
  {
   this.sfriends = sfriends;
  }
  public Map<String, Integer> getSemmarks()
  {
   return semmarks;
  }
  public void setSemmarks(Map<String, Integer> semmarks)
  {
   this.semmarks = semmarks;
  }
  public Course getC1()
  {
   return c1;
  }
  public void setC1(Course c1) 
  {
   this.c1 = c1;
  }
  public void display()
  {
   System.out.println("Student Details are:");
   System.out.println("student id is:"+sid);
   System.out.println("Student Name is:"+sname);
   System.out.println("Student gender is:"+sgender);
   System.out.println("Student age is:"+sage);
   System.out.println("Student Marks are:"+smarks);
   System.out.println("Student Intrested Subjects");
   for(String s1:fsubjects)
   {
    System.out.println(s1);
   }
   System.out.println("Student favourate Hero Names are:"+sheronames);
   System.out.println("Student Close Friends are:"+sfriends);
   System.out.println("Student Sem wise Marks Are:"+semmarks);
   System.out.println("Student Course is:"+c1.getCoursename()+"\t"+"Duration to complete course is:"+c1.getDuration()+"\t"+"months");    
   }
}