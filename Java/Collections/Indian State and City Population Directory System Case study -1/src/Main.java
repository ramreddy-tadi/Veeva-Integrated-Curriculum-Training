import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    static HashMap<String,HashMap<String ,Integer>> st = new HashMap<>();
    static  void filldata()
    {
        HashMap<String, Integer> c1 = new HashMap<>();
        c1.put("tadepalligudem", 10000);
        c1.put("kaikaram", 20000);
        st.put("andhrapradesh", c1);

        HashMap<String, Integer> c2 = new HashMap<>();
        c2.put("hyderabad", 30000);
        c2.put("warangal", 25000);
        st.put("telangana", c2);

        HashMap<String, Integer> c3 = new HashMap<>();
        c3.put("chennai", 40000);
        c3.put("coimbatore", 35000);
        st.put("tamilnadu", c3);

        HashMap<String, Integer> c4 = new HashMap<>();
        c4.put("bengaluru", 50000);
        c4.put("mysuru", 30000);
        st.put("karnataka", c4);

        HashMap<String, Integer> c5 = new HashMap<>();
        c5.put("kochi", 45000);
        c5.put("thiruvananthapuram", 35000);
        st.put("kerala", c5);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        filldata();
        while(true)
        {
            System.out.println("1.add state");
            System.out.println("2.add cities to state");
            System.out.println("3.update pop of existing city");
            System.out.println("4.given state name,cityname retrive the population");
            System.out.println("5.given statename retrive all cities in that state along with the individual populations and give total population of cities");
            System.out.println("6.retrive all cities whose population exceed the given population");
            System.out.println("7.given a city name now find the state and return its population");
            System.out.println("8.exit");
            int ch = sc.nextInt();
            switch(ch)
            {
                case 1:
                {
                    System.out.println("enter state name");
                    String s1=sc.next();
                    if(st.containsKey(s1))
                    {
                        System.out.println("already exist");
                    }
                    else{
                        st.put(s1,new HashMap<>());
                    }
                    break;
                }
                case 2:
                {
                    System.out.println("enter state name");
                    String s1=sc.next();
                    System.out.println("enter city name");
                    String c1 = sc.next();
                    if(st.get(s1).containsKey(c1))
                    {
                        System.out.println("city already exist");
                    }
                    else{
                        System.out.println("enter population");
                        int pop = sc.nextInt();
                        st.get(s1).put(c1,pop);
                    }
                    break;
                }
                case 3:
                {
                    System.out.println("enter state name");
                    String s1=sc.next();
                    System.out.println("enter city name");
                    String c1 = sc.next();
                    System.out.println("enter population");
                    int pop = sc.nextInt();
                    if(st.get(s1).containsKey(c1))
                    {
                        st.get(s1).put(c1,pop);
                    }
                    else{
                        System.out.println("not exist");
                    }
                    break;
                }
                case 4:
                {
                    System.out.println("enter state name");
                    String s1=sc.next();
                    System.out.println("enter city name");
                    String c1 = sc.next();
                    if(st.get(s1).containsKey(c1))
                    {
                        System.out.println("population is "+st.get(s1).get(c1));
                    }
                    else{
                        System.out.println("invalid state or city");
                    }
                    break;
                }
                case 5:
                {
                    System.out.println("enter state name");
                    String s1=sc.next();
                    if(st.containsKey(s1))
                    {
                        System.out.println(st.get(s1));
                        int totpop =0;
                        for(Map.Entry<String,Integer>al:st.get(s1).entrySet())
                        {
                            totpop+=al.getValue();
                        }
                        System.out.println("total population is "+totpop);
                    }
                    else{
                        System.out.println("invalid state");
                    }
                    break;
                }
                case 6:
                {
                    System.out.println("enter population");
                    int p1 = sc.nextInt();

                        for(Map.Entry<String,HashMap<String,Integer>>al:st.entrySet())
                        {
                            for(Map.Entry<String,Integer>al1:al.getValue().entrySet())
                            {
                                if(al1.getValue()>p1)
                                {
                                    System.out.println(al1.getKey()+" ");
                                }
                            }
                        }
                    break;
                }
                case 7:
                {
                    System.out.println("enter city");
                    String c2 = sc.next();
                    for(Map.Entry<String,HashMap<String,Integer>>al:st.entrySet())
                    {
                        if(al.getValue().containsKey(c2))
                        {
                            System.out.println("this city belong to "+al.getKey()+"population is"+st.get(al.getKey()).get(c2));
                        }
                    }
                    break;
                }
                case 8: return;
                default :
                    System.out.println("invalid choice");
            }
        }
    }
}