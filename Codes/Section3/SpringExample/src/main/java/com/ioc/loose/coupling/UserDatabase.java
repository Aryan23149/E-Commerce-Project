package com.ioc.loose.coupling;

public class UserDatabase implements UserDataProvider {
    public UserDatabase() {

    }

    @Override

    public String getUserDetails(){
        return "User Details from Database";
    }

}
