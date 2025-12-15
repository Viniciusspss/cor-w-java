public class RefoundTreatment extends BaseTreatment{
    
    @Override
    public Call Treat(Call call ) {
        if (call.option == 2) {
            System.out.println("Refound treatment");
            call.solved = true;
            return call;
        }

        return super.Treat(call);
    }
}