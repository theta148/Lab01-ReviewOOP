/**
 * @author 6316704
 */
public class ZipCode {
    private int Zip;
    private String barCode;

    /**
     * Inputs the zip code as an integer.
     * @param Zip
     */
    public ZipCode(int Zip) {
        if (Zip < 99999 && Zip > 0) {
            String ZipStr = String.format("%05d", Zip);
        } if (Zip > 99999) {
            System.out.println("more than 5 digits.");
        }
        return this.Zip = Zip;
    }

    /**
     * Inputs the zip code as a bar code string.
     * @param barCode
     */
    public ZipCode(String barCode) {
        if (25 != barCode.length()) {
            System.out.println("It should be 25 charcters long");
        }

        return this.barCode = barCode;
    }

    /**
     * Turns the Zip code into a Bar code.
     */
    public String GetBarCode() {
        String str1 = String.format("%5d", Zip);
        String str2 = "bar code is " ;

        for (int i = 0; i < 5; i++) {
            switch (str1.charAt(i)) {
                case 0 -> str2 += "11000";
                case 1 -> str2 += "00011";
                case 2 -> str2 += "00101";
                case 3 -> str2 += "00110";
                case 4 -> str2 += "01001";
                case 5 -> str2 += "01010";
                case 6 -> str2 += "01100";
                case 7 -> str2 += "10001";
                case 8 -> str2 += "10010";
                case 9 -> str2 += "10100";
            }

            return str2;
        }

        /**
         * Turns the bar code into a zip code.
         */
        private int parseBarCode() {

        }


    }
