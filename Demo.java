public class Demo {

    public static void main(String[] args){

        Company company = new Company();

        company.displayCompany();

        company.bookSeat("Downtown Branch","Screen1","A1");
        company.bookSeat("Uptown Branch","Screen2","B2");
        company.bookSeat("Downtown Branch","Screen1","A1");
    }
}