public class OOPSBANNERAPP {

    public static void main(String[] args) {

        // Store banner lines in a String array
        String[] banner = {
            " **    **    **    ** ",
            "*     *  *     *  *     *  *      ",
            "*     *  *     *  *     *  *      ",
            "*     *  *     *  **    *** ",
            "*     *  *     *  *               *",
            "*     *  *     *  *               *",
            " **    **    *         *** "
        };

        // Print using enhanced for-loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}