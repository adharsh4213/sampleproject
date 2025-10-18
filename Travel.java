package coom;

import java.util.ArrayList;

public class Travel {
     ArrayList<Driver> dri;
    public boolean isCarDriver(Driver d)
    {
    	if(d.getCategory()=="car")
    		  return true;
    	else
    		  return false;
    }
    public String retriveByDriverId(ArrayList<Driver> driver ,int id)
    {
    	for(Driver drivers :driver)
    	{
    		if( drivers.getId()==id)
    		{	
    	      return " driver name is " +drivers.getName()+ " belongings to the category "+drivers.getCategory()+" travelled "+drivers.getDistance()+
    			" km so far";

   
    		} 
    		
    	}
		return "no user found";
	
    }
    public int retriveCountDriver(ArrayList<Driver> driver ,String category)
    {
    	int count=0;
    	for(Driver drivers:driver)
    	{
    		if(drivers.getCategory()==category)
    		{
    			count++;
    		}
    	}
    	return count;
    	
    }
 
	public ArrayList<Driver> retriveDriver(ArrayList<Driver> driver,String category)
    {
    	for(Driver driverss:driver)
    	{
    		if(driverss.getCategory()==category)
    		{
    			dri.add(driverss);
    		}
    	}
    	return dri;
    }
    
    

	}
