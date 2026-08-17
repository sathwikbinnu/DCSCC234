class facebook
{
String username;
int followers;
facebook(String u,int f)
{
username=u;
followers=f;
}
facebook(facebook fb)
{
username=fb.username;
followers=fb.followers;
}
void display()
{
System.out.println("username:"+username);
System.out.println("followers:"+followers);
}
public static void main(String [] args)
{
facebook fb=new facebook("ravi",23500);
facebook insta=new facebook(fb);
System.out.println("facebook account");
fb.display();
System.out.println("\n instagram acccount(copied data):");
insta.display();
}
}