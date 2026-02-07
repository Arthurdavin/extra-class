package collection_framworks;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.time.Year;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class App {
    public static void main(String[] args) {

        List<User> users = new ArrayList<>();

// 1. Lionel Messi (Existing)
        users.add(new User("Lionel", "Messi", "goat", User.Gender.MALE, "messi@gmail.com", "099778855", "Goat!@#$", LocalDate.of(1987, 6, 24), new Address("Rosario", "Santa Fe", "Argentina")));

// 2. Serena Williams
        users.add(new User("Serena", "Williams", "queen_ace", User.Gender.FEMALE, "serena.w@outlook.com", "011223344", "SlamWinner23", LocalDate.of(1981, 9, 26), new Address("Saginaw", "Michigan", "USA")));

// 3. Marcus Rashford
        users.add(new User("Marcus", "Rashford", "mr10_official", User.Gender.MALE, "marcus.rash@manutd.com", "077889900", "OldTrafford!", LocalDate.of(1997, 10, 31), new Address("Manchester", "Greater Manchester", "UK")));

// 4. Aitana Bonmatí
        users.add(new User("Aitana", "Bonmati", "aitana_gold", User.Gender.FEMALE, "aitana.b@barca.es", "066554433", "BalonDor2023", LocalDate.of(1998, 1, 18), new Address("Sant Pere de Ribes", "Catalonia", "Spain")));

// 5. Lewis Hamilton
        users.add(new User("Lewis", "Hamilton", "sir_lewis", User.Gender.MALE, "lewis.44@mercedes.com", "044556677", "StillWeRise44", LocalDate.of(1985, 1, 7), new Address("Stevenage", "Hertfordshire", "UK")));

// 6. Naomi Osaka
        users.add(new User("Naomi", "Osaka", "naomi_tennis", User.Gender.FEMALE, "osaka.n@global.jp", "088990011", "PeaceLoveTennis", LocalDate.of(1997, 10, 16), new Address("Osaka", "Chūō-ku", "Japan")));

// 7. Kylian Mbappé
        users.add(new User("Kylian", "Mbappe", "k_mbappe", User.Gender.MALE, "kylian.m@psg.fr", "033445566", "SpeedDemon7", LocalDate.of(1998, 12, 20), new Address("Paris", "Île-de-France", "France")));

// 8. Sam Kerr
        users.add(new User("Sam", "Kerr", "kerr_goalie", User.Gender.FEMALE, "sam.kerr@chelsea.uk", "055667788", "MatildasCapt", LocalDate.of(1993, 9, 10), new Address("East Fremantle", "Western Australia", "Australia")));

// 9. Erling Haaland
        users.add(new User("Erling", "Haaland", "the_viking", User.Gender.MALE, "haaland.e@mancity.com", "022334455", "GoalMachine9", LocalDate.of(2000, 7, 21), new Address("Bryne", "Rogaland", "Norway")));

// 10. Simone Biles
        users.add(new User("Simone", "Biles", "gold_gymnast", User.Gender.FEMALE, "simone.biles@teamusa.org", "099112233", "FlipMaster97", LocalDate.of(1997, 3, 14), new Address("Columbus", "Ohio", "USA")));

// 11. Luka Modrić
        users.add(new User("Luka", "Modric", "luka_m10", User.Gender.MALE, "modric.l@realmadrid.com", "011447788", "MagicMidfield", LocalDate.of(1985, 9, 9), new Address("Zadar", "Dalmatia", "Croatia")));

// 12. Alex Morgan
        users.add(new User("Alex", "Morgan", "alex_m13", User.Gender.FEMALE, "amorgan@wave.com", "066778899", "Pride13Goal", LocalDate.of(1989, 7, 2), new Address("San Dimas", "California", "USA")));

// 13. Giannis Antetokounmpo
        users.add(new User("Giannis", "Antetokounmpo", "greek_freak", User.Gender.MALE, "giannis.a@bucks.com", "044998877", "FearTheDeer34", LocalDate.of(1994, 12, 6), new Address("Athens", "Attica", "Greece")));

// 14. Marta Vieira
        users.add(new User("Marta", "Vieira", "marta_10", User.Gender.FEMALE, "marta.v@selecao.br", "077112244", "RainhaDoFut", LocalDate.of(1986, 2, 19), new Address("Dois Riachos", "Alagoas", "Brazil")));

// 15. Shohei Ohtani
        users.add(new User("Shohei", "Ohtani", "shotime_17", User.Gender.MALE, "ohtani.s@dodgers.com", "055331122", "TwoWayStar", LocalDate.of(1994, 7, 5), new Address("Oshu", "Iwate", "Japan")));

// 16. Chloe Kelly
        users.add(new User("Chloe", "Kelly", "ck_winner", User.Gender.FEMALE, "chloe.kelly@mancity.uk", "033998811", "EurosWinner22", LocalDate.of(1998, 1, 15), new Address("London", "Greater London", "UK")));

// 17. Virat Kohli
        users.add(new User("Virat", "Kohli", "king_kohli", User.Gender.MALE, "vkohli@cricket.in", "088223344", "CenturyKing18", LocalDate.of(1988, 11, 5), new Address("New Delhi", "Delhi", "India")));

// 18. Shelly-Ann Fraser-Pryce
        users.add(new User("Shelly", "FraserPryce", "pocket_rocket", User.Gender.FEMALE, "shelly.ann@fast.jm", "099665544", "SpeedMommy9", LocalDate.of(1986, 12, 27), new Address("Kingston", "Surrey", "Jamaica")));

// 19. Novak Djokovic
        users.add(new User("Novak", "Djokovic", "nole_joker", User.Gender.MALE, "novak.d@tennis.rs", "011556633", "GrandSlamKing", LocalDate.of(1987, 5, 22), new Address("Belgrade", "Central Serbia", "Serbia")));

// 20. Megan Rapinoe
        users.add(new User("Megan", "Rapinoe", "m_rapinoe", User.Gender.FEMALE, "megan.r@reign.com", "044332211", "EqualityNow!", LocalDate.of(1985, 7, 5), new Address("Redding", "California", "USA")));

        Table table = new Table(7, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);

//        List<User> filteredUser = users
//                .stream()
//                .filter(user -> user.getGender().toString().equals("male".toUpperCase()))
//                .toList();

//        List<User> filteredUser = users
//                .stream()
//                .filter(user -> user.getIsActive().equals(true))
//                .sorted(Comparator.comparing(User::getId))
//                .toList();

        List<User> filteredUser = users.stream()
                .filter(user ->
                        user.getDateOfBirth().isAfter(LocalDate.of(1979, 12, 31))
                        && user.getDateOfBirth().isBefore(LocalDate.of(1991, 1, 1))
                )
                .toList();


        String[] columns = {
                "ID",
                "Full Name",
                "UserName",
                "Email",
                "Gender",
                "Date of Birth",
                "Status"
        };

        for (String col : columns) {
            table.addCell(col);
        }

        for (User user : filteredUser) {
            table.addCell(String.valueOf(user.getId())); // id
            table.addCell(user.getFirstName() + " " + user.getLastName()); //full name
            table.addCell(user.getUserName()); //username
            table.addCell(user.getEmail()); // email
            table.addCell(user.getGender().toString()); //gender
            table.addCell(user.getDateOfBirth().toString()); // date of birth
            table.addCell(user.getIsActive() ? "Active" : "Inactive"); // active
        }


        System.out.println(table.render());
        System.out.println("Total user: " + users.size());

    }

}
