public class DrillingFailedException extends Exception{
    public DrillingFailedException(String reason){
        super(reason);
    }
    @Override
    public String getMessage(){
        return "Бурение не вышло: " + super.getMessage();
    }


}
