// Admin.java
class Admin {
    private static final String USER = "admin";
    private static final String PASS = "admin123";

    public static boolean login(String u, String p) {
        return USER.equals(u) && PASS.equals(p);
    }
}
