public abstract class BaseTreatment {
    protected BaseTreatment nextTratament;

    public BaseTreatment sextNextTratament(BaseTreatment nextTratament) {
        this.nextTratament = nextTratament;
        return nextTratament;
    }

    public Call Treat(Call call){
        if(this.nextTratament != null){
            return this.nextTratament.Treat(call);
        }
        
        return call;
    }

}
