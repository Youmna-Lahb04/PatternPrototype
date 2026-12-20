package ma.ensaa;

import java.util.HashMap;

public class Reglement extends Document{

    private String version;
    private Boolean luEtApprouve;
    public Reglement(String version,Boolean luEtApprouve,String titre)
    {
       super(titre);
       this.version=version;
       this.luEtApprouve=luEtApprouve;
    }
    public Reglement(Reglement reglement) {
        super(reglement);
        this.version=reglement.version;
        this.luEtApprouve=reglement.luEtApprouve;
    }

    public void approuver(){
        super.signe=true;
    }

    @Override
    public Document cloner()
    {
        return new Reglement(this);
    }
}
