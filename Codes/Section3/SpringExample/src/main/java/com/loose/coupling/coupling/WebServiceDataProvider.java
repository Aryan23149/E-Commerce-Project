package com.loose.coupling.coupling;

public class WebServiceDataProvider implements UserDataProvider {
    @Override
    public String getUserDetails(){
        return "Returning User Information from the Web";
    }
}
