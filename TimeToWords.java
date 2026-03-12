package time;

public class TimeToWords {
	static int round5(int minute) {
		int rounded = ((minute+2)/5)*5;
		if (rounded ==60) rounded=0;
	return rounded;
	}
	static int hto12(int hour12) {
		int h= (hour12% 12);
		return (h==0)?12 : h;
	}
	static int nexthourto12(int hour12) {
		return (hour12==12)?1:hour12+1;
	}
	static final String[] HOUR_WORDS = {
			  "ZERO","ONE","TWO","THREE","FOUR","FIVE",
			  "SIX","SEVEN","EIGHT","NINE","TEN","ELEVEN","TWELVE"
			};
	static String pastPhrase(int rounded) {
	    switch (rounded) {
	        case 5:  return "FIVE PAST";
	        case 10: return "TEN PAST";
	        case 15: return "QUARTER PAST";
	        case 20: return "TWENTY PAST";
	        case 25: return "TWENTY FIVE PAST";
	        case 30: return "HALF PAST";
	        default: throw new IllegalArgumentException("Unsupported 'past' minute: " + rounded);
	    }
	}

	static String toPhrase(int to) {
	    switch (to) {
	        case 5:  return "FIVE TO";
	        case 10: return "TEN TO";
	        case 15: return "QUARTER TO";
	        case 20: return "TWENTY TO";
	        case 25: return "TWENTY FIVE TO";
	        default: throw new IllegalArgumentException("Unsupported 'to' minute: " + to);
	    }
	}
	/** Convert hour (24h) and minute to an uppercase QLOCKTWO-style phrase. */
	public static String wordsFor(int hour24, int minute) {
	    int rounded = round5(minute);
	    int hour12 = hto12(hour24);

	    
	    if (rounded == 0) {
	        
	        return HOUR_WORDS[hour12] + " O'CLOCK";
	    }

	    // 5..30 => PAST current hour
	    if (rounded <= 30) {
	        return pastPhrase(rounded) + " " + HOUR_WORDS[hour12];
	    }

	    // 35..55 => TO next hour
	    int to = 60 - rounded;          // 35->25, 40->20, ..., 55->5
	    int next = nexthourto12(hour12);  // advance the hour label
	    return toPhrase(to) + " " + HOUR_WORDS[next];
	}


}
