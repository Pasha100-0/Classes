package servise.impl;

public final class ContactPr {
    private ContactPr(){}
    public static boolean valEmail(String mail){
        return mail!=null && mail.contains("@") && mail.contains(".");
    }
    public static boolean valPhone(String phone){
        return phone!=null && (phone.contains("+7") || phone.contains("8")) && (phone.length()==11 || (phone.length()==12));
    }
}