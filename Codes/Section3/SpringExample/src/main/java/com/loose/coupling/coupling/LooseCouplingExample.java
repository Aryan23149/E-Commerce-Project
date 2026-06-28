package com.loose.coupling.coupling;

public class LooseCouplingExample {
    public static void main(String[] args) {
        UserDataProvider userDataProvider= new UserDatabase();
        UserManager userManager=new UserManager(userDataProvider);
        System.out.println(userManager.getUserDetails());

        UserDataProvider userDataProvideFromWeb = new WebServiceDataProvider();
        UserManager userManagerOfWeb=new UserManager(userDataProvideFromWeb);
        System.out.println(userManagerOfWeb.getUserDetails());

        UserDataProvider userDataProviderFromNewDB=new NewDataBaseProvider();
        UserManager userManagerofNewDB=new UserManager(userDataProviderFromNewDB);
        System.out.println(userManagerofNewDB.getUserDetails());
    }

}
