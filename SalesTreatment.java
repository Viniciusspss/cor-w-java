public class SalesTreatment extends BaseTreatment{

    @Override
    public Call Treat(Call call ) {
        if (call.option == 1) {
            System.out.println("Sales treatment");
            call.solved = true;
            return call;
        }

        return super.Treat(call);
    }
}
