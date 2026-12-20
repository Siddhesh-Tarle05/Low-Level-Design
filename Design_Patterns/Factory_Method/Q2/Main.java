package Design_Patterns.Factory_Method.Q2;

abstract class Environment{
    int idcount=0;
    private int EnvironmentID;
    private int CPUAllocation;
    private int RAMAllocation;
    private String runningStatus;
    public void setEnvironmentID(int EnvironmentID){
        this.EnvironmentID=EnvironmentID;
    }
    public void setCPUAllocation(int CPUAllocation){
        this.CPUAllocation=CPUAllocation;
    }
    public void setRAMAllocation(int RAMAllocation){
        this.RAMAllocation=RAMAllocation;
    }
    public int getEnvironmentID(){
        return EnvironmentID;
    }
    public int getRAMAllocation(){
        return RAMAllocation;
    }
    public int getCPUAllocation(){
        return CPUAllocation;
    }
    public String getRunningStatus(){
        return runningStatus;
    }
    abstract void InstallRuntime();
}
class Java extends Environment{
    public Java() {
        setCPUAllocation(2);
        setRAMAllocation(4);
        setEnvironmentID(idcount+1);
    }
    @Override
    void InstallRuntime() {
        System.out.println("Installing JDK");
    }
}
abstract class Provisioner{
    abstract public Environment CreateEnvironment();
    public Environment Workflow(){
        Environment e = CreateEnvironment();
        e.InstallRuntime();
        System.out.println(e.getEnvironmentID());
        System.out.println(e.getRAMAllocation());
        System.out.println(e.getCPUAllocation());
        return e ;
    }

}
class JavaProvisioner extends Provisioner{
    @Override
    public Environment CreateEnvironment() {
       Environment e = new Java();
       return e;
    }
}

public class Main {
    public static void main(String[] args) {
        Provisioner p = new JavaProvisioner();
        Environment e =p.Workflow();
        Environment e2 =p.Workflow();
        
    }
}
