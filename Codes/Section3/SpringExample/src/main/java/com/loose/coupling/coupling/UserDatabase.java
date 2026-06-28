package com.loose.coupling.coupling;

import com.tight.coupling.UserManager;

public class UserDatabase implements UserDataProvider {
    @Override
    public String getUserDetails(){
        return "User Details from Database";
    }

}
