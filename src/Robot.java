import java.util.ArrayList;
import java.util.List;
import java.util.Date;
public abstract class Robot {
	
	private String id;
	private int x;
	private int y;
	private int energie;
	private int heuresUtilisation;
	private boolean enMarche;
	private List<String> historiqueActions;
	
	public Robot(String id,int x,int y) {
		this.id=id;
		this.x=x;
		this.y=y;
		this.energie=100;
		this.heuresUtilisation=0;
		this.enMarche=false;
		this.historiqueActions=new ArrayList<>();
		//!!!!!!!"ajouterHistorique("Robot créé")".		
	}
	
	
	public void ajouterHistorique(String action) {
		String ch=new Date()+action;
		historiqueActions.add(ch);	
	}
	
	
	public void verifierEnergie(int energieRequise) throws EnergieInsuffisanteException{
		if(energie<energieRequise)
			throw new EnergieInsuffisanteException("Energie insuffisante. Veuillez charger le robot!");		
	}
	
	
	public void verifierMaintenance() throws MaintenanceRequiseException{
		if(heuresUtilisation>=100) {
			String msg="Le robot est en utilisation depuis "+String.valueOf(heuresUtilisation)+" heures. Une Maintenance est requise!";
			throw new MaintenanceRequiseException(msg);
		}
	}
	
	
	public void demarrer() throws RobotException{
		if(energie>=10) {
			enMarche=true;
			ajouterHistorique("Démarrage du robot");
		}
		else
			throw new RobotException("Batterie faible!");
	}
	
	
	public void arreter() {
		enMarche=false;
		ajouterHistorique("robot arreté");
	}
	
	
	public void consommerEnergie(int quantite) throws EnergieInsuffisanteException{
		verifierEnergie(quantite);
		energie -= quantite;
	}
	
	public void recharger(int quantite) {
		energie += quantite;
		if(energie>100)
			energie=100;
	}
	
	public abstract void deplacer(int x, int y) throws RobotException;
    public abstract void effectuerTache() throws RobotException;
		
	
    public String getHistorique(){
        String his = "";
        for (String s : historiqueActions) 
            his+= s+ "\n";
        return his;
    }
    
    
    @Override
    public String toString(){
        return "Robot [ID : "+id+", Position : ("+ x+","+y+"), Energie : "+ energie +"%, Heures : "+ heuresUtilisation+"]";
    }










}
