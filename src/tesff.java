
public class tesff {
public static void main(String[] args) {
	String data = "jkshdfdsacapgkjhsdkfcapgskfhsdcapgsfscapg";
	int totalLen = data.length();
	System.out.println(totalLen);
	String target = "capg";
	data = data.replaceAll(target, "");
	int aftelen = data.length();
	System.out.println(aftelen);
	int myTotal = totalLen - aftelen;
	System.out.println(myTotal);
	int totalCAPG = myTotal/target.length();
	System.out.println(totalCAPG);
}
}
