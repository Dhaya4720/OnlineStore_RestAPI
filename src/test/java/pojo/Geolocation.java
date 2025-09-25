package pojo;

public class Geolocation {

	 private String lat;
     private String _long;

     public Geolocation() {}

     public Geolocation(String lat, String _long) {
         this.lat = lat;
         this._long = _long;
     }

     public String getLat() {
         return lat;
     }

     public void setLat(String lat) {
         this.lat = lat;
     }

     public String getLong() {
         return _long;
     }

     public void setLong(String _long) {
         this._long = _long;
     }
	
}
