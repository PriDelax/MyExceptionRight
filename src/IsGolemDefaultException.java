public class IsGolemDefaultException {
    private static final String wronggolem = "ледяной голем";

    public static void checkTrueGolem(String golem) throws GolemException {
        if (golem.equals(wronggolem)) {
            throw new GolemException("Это был не сники голем...");
        }
    }
}
