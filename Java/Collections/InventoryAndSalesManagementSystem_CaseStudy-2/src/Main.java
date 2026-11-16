import java.util.*;

class InsufficientQuantityException extends  Exception
{
    InsufficientQuantityException(String msg)
    {
        super(msg);
    }
}
class OutOfStockException extends  Exception
{
    OutOfStockException(String msg)
    {
        super(msg);
    }
}
class  Transcation
{
    int id;
    HashMap<String,Integer>pq;
    long totalAmount;
    Date dd;

    public Transcation(int id, HashMap<String, Integer> pq, long totalAmount, Date dd) {
        this.id = id;
        this.pq = pq;
        this.totalAmount = totalAmount;
        this.dd = dd;
    }
}
class Company
{
    int id;
    String name;
    long phoneno;
    String location;
    public Company(int id,String name,long phoneno,String location)
    {
        this.id=id;
        this.name=name;
        this.phoneno=phoneno;
        this.location=location;
    }
}
class Product
{
    int id;
    String name;
    int price;
    String category;
    int company_id;
    int stock;

    public Product(int id, String name, int price, String category, int company_id,int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.company_id = company_id;
        this.stock=stock;
    }
}
public class Main {
    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer,Company> cd = new HashMap<>();
    static HashMap<Integer,Product> pd = new HashMap<>();
    static ArrayList<Transcation>trans = new ArrayList<>();
    static int trid =1;
    static void fillcompanydata()
    {
        cd.put(1,new Company(1,"boat",9005678945L,"pune,india"));
        cd.put(2,new Company(2,"samsung",9876543210L,"bangalore,india"));
        cd.put(3,new Company(3,"dell",9123456780L,"hyderabad,india"));
        cd.put(4,new Company(4,"infosys",9988776655L,"mysore,india"));
        cd.put(5,new Company(5,"tcs",9098765432L,"mumbai,india"));
        cd.put(6,new Company(6,"wipro",9345678901L,"chennai,india"));
    }
    static void fillproductdata()
    {
        pd.put(101,new Product(101,"earbuds",3000,"electronics",1,25));
        pd.put(102,new Product(102,"smartphone",15000,"electronics",2,40));
        pd.put(103,new Product(103,"laptop",55000,"electronics",3,15));
        pd.put(104,new Product(104,"smartwatch",5000,"electronics",4,30));
        pd.put(105,new Product(105,"keyboard",1200,"accessories",5,50));
        pd.put(106,new Product(106,"mouse",800,"accessories",6,60));
        pd.put(107,new Product(107,"headphones",2500,"electronics",1,35));
        pd.put(108,new Product(108,"tablet",22000,"electronics",2,20));
        pd.put(109,new Product(109,"monitor",12000,"electronics",3,18));
        pd.put(110,new Product(110,"charger",700,"accessories",4,100));
        pd.put(111,new Product(111,"powerbank",1800,"electronics",5,45));
        pd.put(112,new Product(112,"speaker",3500,"electronics",6,25));
        pd.put(113,new Product(113,"USB cable",300,"accessories",1,80));
        pd.put(114,new Product(114,"printer",9000,"electronics",2,12));
        pd.put(115,new Product(115,"external hard disk",4500,"electronics",3,22));
    }
    static void buyitems() throws InsufficientQuantityException,OutOfStockException
    {
        HashMap<Integer,Integer>cart=new HashMap<>();
        System.out.println("products");
        for(Map.Entry<Integer,Product>cc:pd.entrySet())
        {
            Product pp1 = cc.getValue();
            System.out.println(pp1.id+" "+pp1.name+" "+pp1.price+" "+pp1.category+" "+pp1.company_id+" "+pp1.stock);
        }
        Boolean an;
        do
        {
            System.out.println("enter product id");
            int pp1id = sc.nextInt();
            System.out.println("enter quantity");
            int quan= sc.nextInt();
            if(quan<=0)
            {
                System.out.println("invalid input");
            }
            else{
                if(pd.containsKey(pp1id)&& pd.get(pp1id).stock>=quan)
                {
                    cart.put(pp1id,quan);
                    pd.get(pp1id).stock-=quan;
                } else if (!pd.containsKey(pp1id)) {
                    System.out.println("product not exist");
                } else if (pd.get(pp1id).stock>0 && pd.get(pp1id).stock<quan) {
                    throw new InsufficientQuantityException("Transaction failed only "+pd.get(pp1id).stock+" units of "+pd.get(pp1id).name+" are available");
                }
                else {
                    throw new OutOfStockException(pd.get(pp1id).name+" is currently out of stock");
                }
            }


            System.out.println("buy another item if yes =1 or no = 0");
            int v= sc.nextInt();
            if(v==1)
            {
                an=true;
            }
            else{
                an=false;
            }
        }while (an);
        HashMap<String,Integer>te = new HashMap<>();
        System.out.println("Transaction Successfull");
        long tp =0;
        for(Map.Entry<Integer,Integer>cart1:cart.entrySet())
        {
            long ppr=pd.get(cart1.getKey()).price*cart1.getValue();
            te.put(pd.get(cart1.getKey()).name,cart1.getValue());
            tp+=ppr;
        }
        System.out.println("total bill is : "+tp);
        for(Map.Entry<Integer,Integer>cart1:cart.entrySet())
        {
            System.out.println("Updated stock for "+pd.get(cart1.getKey()).name+" - "+pd.get(cart1.getKey()).stock);
        }
        trans.add(new Transcation(trid,te,tp,new Date()));
        trid++;
    }
    public static void main(String[] args) {
        fillcompanydata();
        fillproductdata();
        while(true)
        {
            System.out.println("1.Admin");
            System.out.println("2.user");
            System.out.println("3.exit");
            System.out.println("enter your choice");
            int ch = sc.nextInt();
            if(ch==1)
            {
                System.out.println("1.add company");
                System.out.println("2.add product");
                System.out.println("3.update company");
                System.out.println("4.update product");
                System.out.println("5.display companies");
                System.out.println("6.display products");
                System.out.println("enter your choice");
                int ch2 = sc.nextInt();
                switch (ch2)
                {
                    case 1:
                    {
                        System.out.println("enter company id");
                        int cid = sc.nextInt();
                        System.out.println("enter company name");
                        String cname = sc.next();
                        System.out.println("enter contact number");
                        long pno = sc.nextLong();
                        System.out.println("enter location");
                        sc.nextLine();
                        String loca = sc.nextLine();
                        if(cd.containsKey(cid))
                        {
                            System.out.println("company already exist");
                        }
                        else{
                            cd.put(cid,new Company(cid,cname,pno,loca));
                        }
                        break;
                    }
                    case 2:
                    {
                        System.out.println("enter product id");
                        int pid = sc.nextInt();
                        System.out.println("enter product name");
                        String pname = sc.next();
                        System.out.println("enter price");
                        int pprice = sc.nextInt();
                        System.out.println("enter category");
                        String cate = sc.next();
                        System.out.println("enter company id");
                        int cid = sc.nextInt();
                        System.out.println("enter stock");
                        int sto= sc.nextInt();
                        if(pd.containsKey(pid))
                        {
                            System.out.println("product already exist");
                        }
                        else{
                            pd.put(pid,new Product(pid,pname,pprice,cate,cid,sto));
                        }
                        break;
                    }
                    case 3:
                    {
                        System.out.println("1.update company contact number");
                        System.out.println("2.update company location");
                        System.out.println("enter your choice");
                        int ch3 = sc.nextInt();
                        System.out.println("enter company id");
                        int cid = sc.nextInt();
                        if(cd.containsKey(cid))
                        {
                            if(ch3==1)
                            {
                                System.out.println("enter contact number");
                                long pno = sc.nextLong();
                                cd.get(cid).phoneno=pno;
                                System.out.println("Company contact updated");
                            } else if (ch3==2) {
                                System.out.println("enter location");
                                sc.nextLine();
                                String loca = sc.nextLine();
                                cd.get(cid).location=loca;
                                System.out.println("Company location updated");
                            }
                            else{
                                System.out.println("invalid");
                            }

                        }
                        else{
                            System.out.println("company not exist");
                        }
                        break;

                    }
                    case 4:
                    {
                        System.out.println("1.update product price");
                        System.out.println("2.update supplier");
                        System.out.println("3.update Stock");
                        System.out.println("enter your choice");
                        int ch4 = sc.nextInt();
                        System.out.println("enter product id");
                        int pid = sc.nextInt();
                        if(pd.containsKey(pid))
                        {
                            if(ch4==1)
                            {
                                System.out.println("enter price");
                                int pprice = sc.nextInt();
                                pd.get(pid).price=pprice;
                                System.out.println("product price updated");
                            } else if (ch4==2) {
                                System.out.println("enter company id");
                                int cid = sc.nextInt();
                                pd.get(pid).company_id=cid;
                                System.out.println("product supplier updated");
                            } else if (ch4==3) {
                                System.out.println("enter stock");
                                int sto= sc.nextInt();
                                pd.get(pid).stock=sto;
                                System.out.println("product stock updated");
                            }
                            else{
                                System.out.println("invalid");
                            }
                        }
                        else{
                            System.out.println("product not exist");
                        }
                        break;
                    }
                    case 5:{
                        for(Map.Entry<Integer,Company>cc:cd.entrySet())
                        {
                            Company cc1 = cc.getValue();
                            System.out.println(cc1.id+" "+cc1.name+" "+cc1.phoneno+" "+cc1.location);
                        }
                        break;
                    }
                    case 6:{
                        for(Map.Entry<Integer,Product>cc:pd.entrySet())
                        {
                            Product pp1 = cc.getValue();
                            System.out.println(pp1.id+" "+pp1.name+" "+pp1.price+" "+pp1.category+" "+pp1.company_id+" "+pp1.stock);
                        }
                        break;
                    }
                    default:
                        System.out.println("invalid choice");
                }

            } else if (ch==2)
            {
                System.out.println("1.buy items");
                System.out.println("2.get product details by id");
                System.out.println("3.display transactions");
                System.out.println("enter your choice");
                int ch5= sc.nextInt();
                switch (ch5)
                {
                    case 1:
                    {
                        try{
                            buyitems();
                        }
                        catch(InsufficientQuantityException e1)
                        {
                            System.out.println(e1.getMessage());
                        }
                        catch (OutOfStockException e2)
                        {
                            System.out.println(e2.getMessage());
                        }
                        break;
                    }
                    case 2:
                    {
                        System.out.println("enter product id");
                        int pid1= sc.nextInt();
                        if(pd.containsKey(pid1))
                        {
                            System.out.println("product price is"+pd.get(pid1).price);
                            int ccid=pd.get(pid1).company_id;
                            System.out.println("suppliers are "+ccid+" "+cd.get(ccid).name);
                        }
                        else {
                            System.out.println("product not exist");
                        }
                        break;
                    }
                    case 3:
                    {
                        System.out.println("Transactions are :");
                        for(Transcation tty:trans)
                        {
                            System.out.println(tty.id+" "+tty.pq+" "+tty.totalAmount+" "+tty.dd);
                        }
                        break;
                    }
                    default:
                        System.out.println("invalid choice");
                }
            } else if (ch==3) {
                return;
            } else{
                System.out.println("invalid choice");
            }
        }
    }
}