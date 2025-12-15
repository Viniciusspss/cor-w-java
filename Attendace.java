public class Attendace {
    public void Treat(int option) {
       SalesTreatment treat = new SalesTreatment();

       treat.sextNextTratament(new RefoundTreatment())
            .sextNextTratament(new OthersTreatment());

        treat.Treat(new Call(option));
    }
}
