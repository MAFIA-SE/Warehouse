public class GeneratorId {
    private static int count = 0;
    public static int generator(){
        return ++count;
    }

    private static int idUser = 0;
    public static int generateUserId(){
        return ++idUser;
    }
}
