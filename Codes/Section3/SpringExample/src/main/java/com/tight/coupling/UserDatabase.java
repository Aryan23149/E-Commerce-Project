package com.tight.coupling;

public class UserDatabase {
    public String getUserDetails(){
        return "User Details from Database";
    }
    // this is just a simple code not needed to be understood in any sort of depth but as an abstraction where it brings details of the user from the database A
    // what if in future we change our database in future like From Web or Monogodb

}
