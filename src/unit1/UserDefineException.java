package unit1;

public class UserDefineException {
    public void  validate (int age) throws InvalidAgeException
    {
        if(age < 18)
            throw new InvalidAgeException("Cannot caste vote");
        else
            System.out.println("Eligible to vote");
    }
}
