import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    HashMap<Character,Character>map1=new HashMap();
	    HashMap<Character,Character>map2=new HashMap();
		String s="add";
		String t="egg";
		boolean result=true;
		for(int i=0;i<s.length();i++){
		    char ch1=s.charAt(i);
		    char ch2=t.charAt(i);
		    if(map1.containsKey(ch1)&&map1.get(ch1)!=ch2){
		        result=false;
		        break;
		    }
		    if(map2.containsKey(ch2)&&map2.get(ch2)!=ch1){
		        result=false;
		        break;
		    }
		    map1.put(ch1,ch2);
		    map2.put(ch2,ch1);
	}
	System.out.print(result);
}
}
