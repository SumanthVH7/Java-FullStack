import java.util.Optional;

public class OptionalDemo {

    public static void main(String[] args) {

        Optional<String> user = Optional.of("Lalit");
        Optional<String> noUser = Optional.empty();

        System.out.println("---- user (value present) ----");
        System.out.println(user.isPresent());
        System.out.println(user.isEmpty());
        user.ifPresent(name -> System.out.println("welcome " + name));
        System.out.println(user.orElseGet(() -> "Default value"));

        System.out.println("\n---- noUser (empty Optional) ----");
        System.out.println(noUser.isPresent());
        System.out.println(noUser.isEmpty());
        noUser.ifPresent(name -> System.out.println("welcome " + name));
        System.out.println(noUser.orElseGet(() -> "Default value"));
    }
}

