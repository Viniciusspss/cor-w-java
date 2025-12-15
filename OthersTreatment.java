public class OthersTreatment extends BaseTreatment {
    
    @Override
    public Call Treat(Call call ) {
            System.out.println("Others treatment");
            call.solved = true;
            return call;

    }
}
