
import java.util.ArrayList;

class RetentionBot {

	RetentionBot(ArrayList<SimUnit> rlist) {
		rlist.add(new SimUnit("Retention"));
		System.out.println("Added retentionBot");
		
	}
}

class V3Radiator extends V2Radiator {
        V3Radiator(ArrayList<SimUnit> lglist) {
              //  super(lglist);
                for (int g = 0; g < 10; g++) {
                        lglist.add(new SimUnit("V3Radiatorn"));
			System.out.println("Added v3");

                }
        }
}


class V2Radiator {

	V2Radiator() {}
        V2Radiator(ArrayList<SimUnit> list) {
                for (int x = 0; x < 5; x++) {
                        list.add(new SimUnit("V2Radiator"));
			System.out.println("Added v2");
                }
        }
}
