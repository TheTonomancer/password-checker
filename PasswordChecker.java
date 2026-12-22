public class Main {
    
  public static void main(String[] args) {

    boolean passwordValidity = passwordValidChecker("artichoke_H3arts");

    System.out.print(passwordValidity);
  }

  public static boolean passwordValidChecker(String password) {

    String[] caps = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", 
    "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
    String [] lowercase = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m",
    "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
    String [] specials = { "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/",
    ":", ";", "<", "=", ">", "?", "@", "[", "\\", "]", "^", "_", "`", "{", "|", "}", "~"};

    boolean validLength = false;
    boolean containsCaps = false;
    boolean containsLowerCase = false;
    boolean containsSpecialChar = false;

    int i = 0;
    
    // STEP 1: checks length
    if (password.length() >= 8 && password.length() <= 30) {
      validLength = true;
    }
    else {return false;}


    // STEP 2: loop to check for caps
    i = 0;        
    while (i < caps.length) {
      if (password.contains(caps[i])) {containsCaps = true;}
      i++;
    } 
    if (!containsCaps) {return false;}

    // STEP 3: loop that checks for Lower case letters 
    i = 0;
    while (i < lowercase.length ) {
      if( password.contains(lowercase[i]) ) {containsLowerCase = true;}
      i++;
    }
    if (!containsLowerCase) {return false;}


    // STEP 4: loop that checks for Lower case letters
    i = 0;
    while (i < specials.length ) {
      if( password.contains(specials[i]) ) {containsSpecialChar = true;}
      i++;
    }
    if (!containsSpecialChar) {return false;}


    if (validLength && containsCaps && containsLowerCase && containsSpecialChar) 
      {return true;}
    else {return false;}

  }

}
