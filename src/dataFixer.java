public class dataFixer {

    public static String fixName(String name) {


        // remove prefixes from all names
        name = removePrefix(name);

        //lowercase entire name
        name = name.toLowerCase();

        //capitalize beginings
        String[] firstLast = name.split(" ");
        String newName = "";

        for (String part : firstLast) {
            if (part.length() > 0) {

                newName += Character.toUpperCase(part.charAt(0)) + part.substring(1) + " ";

            }
        }
        return newName.trim();
    }

    //prefix removal

    private static String removePrefix(String name) {


        String [] prefixes = {
                "mr.", "mrs.", "ms.", "miss.","dr."
        };

        for (String prefix : prefixes) {
            if (name.startsWith(prefix)) {
                return name.substring(prefix.length()).trim();

            }
        }
        return name;
    }
}