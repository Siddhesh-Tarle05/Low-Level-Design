package Design_Patterns.Builder.Fluent_Builder;

// one class will be there which we need to intilaize then there will a vuilder class  which will have all varibles as the class we want to intilaoze with fnc that will set values or say setter  and one woilll be build fn which we retuen nclass that we want to inylaize
class Server {
    private final String serverName;
    private final String os;
    private final int cpuCores;
    private final int RAM;
    private final int storage;
    private final boolean dockerEnabled;
    private final boolean databaseEnabled;
    private final boolean mointoringEnabled;

    private Server(Builder builder) {
        this.serverName = builder.serverName;
        this.os = builder.os;
        this.cpuCores = builder.cpuCores;
        this.RAM = builder.RAM;
        this.storage = builder.storage;
        this.dockerEnabled = builder.dockerEnabled;
        this.databaseEnabled = builder.databaseEnabled;
        this.mointoringEnabled = builder.mointoringEnabled;
    }

    public void displayProperties() {
        System.out.println("Server Name: " + serverName);
        System.out.println("OS: " + os);
        System.out.println("CPU Cores: " + cpuCores);
        System.out.println("RAM: " + RAM);
        System.out.println("Storage: " + storage);
        System.out.println("Docker Enabled: " + dockerEnabled);
        System.out.println("Database Enabled: " + databaseEnabled);
        System.out.println("Monitoring Enabled: " + mointoringEnabled);
    }
    public static class Builder {
    String serverName;
    String os;

    int cpuCores = 2;
    int RAM = 4;
    int storage = 50;
    boolean dockerEnabled = false;
    boolean databaseEnabled = false;
    boolean mointoringEnabled = false;

    public Builder(String serverName, String os) {
        this.serverName = serverName;
        this.os = os;
    }

    public Builder setCPU(int cpuCores) {
        this.cpuCores = cpuCores;
        return this;
    }

    public Builder setRAM(int RAM) {
        this.RAM = RAM;
        return this;
    }

    public Builder setStorage(int storage) {
        this.storage = storage;
        return this;
    }

    public Builder setDocker(boolean val) {
        this.dockerEnabled = val;
        return this;
    }

    public Builder setDatabase(boolean val) {
        this.databaseEnabled = val;
        return this;
    }

    public Builder setMointoring(boolean val) {
        this.mointoringEnabled = val;
        return this;
    }

    public Server build() {
        if (serverName == null || serverName.isBlank()) {
            throw new IllegalArgumentException("Invalid server name");
        }

        if (os == null || os.isBlank()) {
            throw new IllegalArgumentException("Invalid OS");
        }

        if (cpuCores <= 0 || RAM <= 0 || storage <= 0) {
            throw new IllegalArgumentException("Invalid configuration");
        }
        return new Server(this);
    }

}
}



public class Main {
    public static void main(String[] args) {
        Server s = new Server.Builder("project", "linux").setCPU(5).setRAM(32).setStorage(200).setDocker(true).build();
        s.displayProperties();
    }
}
// we can alos make  a seprate bulder class outside anoter class 