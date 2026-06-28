package com.ioc.loose.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LooseCouplingExample {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("applicationloosecoupling.xml");
        UserDataProvider userDataBase=(UserDataProvider) context.getBean("userdb");
        UserManager userManager=(UserManager) context.getBean("userdbManager");
        System.out.println(userManager.getUserDetails());

        UserDataProvider webDataBase= (UserDataProvider) context.getBean("webdb");
        UserManager webManager=(UserManager) context.getBean("webdbManager");
        System.out.println(webManager.getUserDetails());

        UserDataProvider newDataBase=(UserDataProvider) context.getBean("newdb");
        UserManager newManager=(UserManager) context.getBean("newdbManager");
        System.out.println(newManager.getUserDetails());;

//        UserDataProvider userDataProvider= new UserDatabase();
//        UserManager userManager=new UserManager(userDataProvider);
//        System.out.println(userManager.getUserDetails());
//
//        UserDataProvider userDataProvideFromWeb = new WebServiceDataProvider();
//        UserManager userManagerOfWeb=new UserManager(userDataProvideFromWeb);
//        System.out.println(userManagerOfWeb.getUserDetails());
//
//        UserDataProvider userDataProviderFromNewDB=new NewDataBaseProvider();
//        UserManager userManagerofNewDB=new UserManager(userDataProviderFromNewDB);
//        System.out.println(userManagerofNewDB.getUserDetails());
    }

}
