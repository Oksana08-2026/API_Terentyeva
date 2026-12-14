public class Main {

    public static void main(String[] args) {

        Post post = new Post();
        post.name = "Иван";
        post.patronymic = "Иванович";
        post.surname = "Иванович";
        post.passport = "444 № 44444444";
        post.phone = "+7 (999)-999-99-99";
        post.subscription = Boolean.valueOf("true");

        post.birthday = new FormDate();
        post.birthday.day = 13;
        post.birthday.month = 06;
        post.birthday.year = 1999;
    }
}
