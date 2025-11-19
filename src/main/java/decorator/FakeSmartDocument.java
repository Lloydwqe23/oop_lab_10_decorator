package decorator;

public class FakeSmartDocument extends SmartDocument {

    private final String fakeOutput;
    public int parseCalls = 0;

    public FakeSmartDocument(String gcsPath, String fakeOutput) {
        super(gcsPath);
        this.fakeOutput = fakeOutput;
    }

    @Override
    public String parse() {
        parseCalls++;
        return fakeOutput;
    }

    @Override
    public String getId() {
        return gcsPath;
    }
}
