package com.loose.coupling.coupling;

public class NewDataBaseProvider implements UserDataProvider {
    @Override
    public String getUserDetails(){
        return "Fetching Details from New DataBase";
    };
}
