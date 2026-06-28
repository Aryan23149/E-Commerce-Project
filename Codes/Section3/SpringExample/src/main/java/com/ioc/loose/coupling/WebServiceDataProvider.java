package com.ioc.loose.coupling;

public class WebServiceDataProvider implements UserDataProvider {
    public WebServiceDataProvider() {
    }

    @Override

    public String getUserDetails(){
        return "Returning User Information from the Web";
    }
}
