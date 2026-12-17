public class TwelveDays {
	public static void main (String[] args) {
	  String[] gifts = {
	    "a partridge in a pear tree",
	     "two turtle doves",
	     "three French hens",
	     "four calling birds",
	     "five gold rings",
	     "six geese a-laying",
	     "seven swans a-swimming",
	     "eight maids a-milking",
	      "nine ladies dancing",
	      "ten lords a-leaping",
	      "eleven pipers piping",
	      "twelve drummers drumming"
	  };
	  String[] days = {
	    "first", "second", "third", "fourth",
	    "fifth", "sixth", "seventh", "eighth",
	    "ninth", "tenth", "eleventh", "twelfth"
	  };
	  for (int day = 1; day <= 12; day++) {
	    System.out.println("On the " + days[day - 1] + "day of Christmas, my true love gave to me: ");
	    switch (day) {
	      case 12: System.out.println(gifts[11]);
	      case 11: System.out.println(gifts[10]);
	      case 10: System.out.println(gifts[9]);
	      case 9: System.out.println(gifts[8]);
	      case 8: System.out.println(gifts[7]);
	      case 7: System.out.println(gifts[6]);
	      case 6: System.out.println(gifts[5]);
	      case 5: System.out.println(gifts[4]);
	      case 4: System.out.println(gifts[3]);
	      case 3: System.out.println(gifts[2]);
	      case 2: System.out.println(gifts[1]);
	      case 1: System.out.println(gifts[0]);
	    }
	    System.out.println();
	  }
	}
}
