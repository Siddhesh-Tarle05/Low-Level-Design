package Design_Patterns.Decorator_Pattern.Q2;

interface Storage {
    void upload(String fileName);
    void download(String fileName);
}

// Concrete Components

class AWSStorage implements Storage {

    @Override
    public void upload(String fileName) {
        System.out.println("Uploading " + fileName + " to AWS S3");
    }

    @Override
    public void download(String fileName) {
        System.out.println("Downloading " + fileName + " from AWS S3");
    }
}

class GCPStorage implements Storage {

    @Override
    public void upload(String fileName) {
        System.out.println("Uploading " + fileName + " to GCP");
    }

    @Override
    public void download(String fileName) {
        System.out.println("Downloading " + fileName + " from GCP");
    }
}

// Abstract Decorator

abstract class StorageDecorator implements Storage {

    protected final Storage storage;

    StorageDecorator(Storage storage) {
        this.storage = storage;
    }
}

// Concrete Decorator 1

class EncryptionDecorator extends StorageDecorator {

    EncryptionDecorator(Storage storage) {
        super(storage);
    }

    @Override
    public void upload(String fileName) {
        System.out.println("Encrypting " + fileName);
        storage.upload(fileName);
    }

    @Override
    public void download(String fileName) {
        storage.download(fileName);
        System.out.println("Decrypting " + fileName);
    }
}

// Concrete Decorator 2

class CompressionDecorator extends StorageDecorator {

    CompressionDecorator(Storage storage) {
        super(storage);
    }

    @Override
    public void upload(String fileName) {
        System.out.println("Compressing " + fileName);
        storage.upload(fileName);
    }

    @Override
    public void download(String fileName) {
        storage.download(fileName);
        System.out.println("Decompressing " + fileName);
    }
}

// Concrete Decorator 3

class LoggingDecorator extends StorageDecorator {

    LoggingDecorator(Storage storage) {
        super(storage);
    }

    @Override
    public void upload(String fileName) {
        System.out.println("Upload started: " + fileName);
        storage.upload(fileName);
        System.out.println("Upload completed: " + fileName);
    }

    @Override
    public void download(String fileName) {
        System.out.println("Download started: " + fileName);
        storage.download(fileName);
        System.out.println("Download completed: " + fileName);
    }
}

public class Main {
    public static void main(String[] args) {

        Storage s = new AWSStorage();

        s = new EncryptionDecorator(s);
        s = new CompressionDecorator(s);
        s = new LoggingDecorator(s);

        s.upload("resume.pdf");

        System.out.println("--------------------");

        s.download("resume.pdf");
    }
}