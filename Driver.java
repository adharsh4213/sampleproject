package coom;

public class Driver {

	 private int id;
	 private String name;
	 private String category;
	 private long distance;
	 public Driver(int id,String name,String category,long distance)
	 {
		 this.id=id;
		 this.name=name;
		 this.category=category;
		 this.distance=distance;
	 }
	 public void setId(int id)
	 {
		 this.id=id;
	 }
	 public void setName(String name) {
		 this.name=name;
	 }
	 public void setCategory(String category)
	 {
		 this.category=category;
	 }
	 public void  setDistance(long distance)
	 {
		 this.distance=distance;
	 }
	 public int getId()
	 {
		 return id;
	 }
	 public String getName()
	 {
		 return name;
	 }
	 public String getCategory()
	 {
		 return category;
	 }
	 public long getDistance()
	 {
		 return distance;
	 }
	 public String toString()
	 {
		 return " driver id " + this.id+" driver name "+this.name+" belongs to category "+
	     this.category+" total distance travelled "+this.distance
	          ;
	 }
	 
	 
	 
	 
	 
	 
	 
	 
}
