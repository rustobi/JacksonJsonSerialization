public class TestDeserializationClass {
    private String eDeskStatus;
    private String tEstParameter1;
    private String TEstParameter2;
    private String testParameter3;

    public TestDeserializationClass(String eDeskStatus, String tEstParameter1, String TEstParameter2, String testParameter3) {
        this.eDeskStatus = eDeskStatus;
        this.tEstParameter1 = tEstParameter1;
        this.TEstParameter2 = TEstParameter2;
        this.testParameter3 = testParameter3;
    }

    public String getEDeskStatus() {
        return eDeskStatus;
    }

    public void setEDeskStatus(String eDeskStatus) {
        this.eDeskStatus = eDeskStatus;
    }

    public String getTEstParameter1() {
        return tEstParameter1;
    }

    public void setTEstParameter1(String tEstParameter1) {
        this.tEstParameter1 = tEstParameter1;
    }

    public String getTEstParameter2() {
        return TEstParameter2;
    }

    public void setTEstParameter2(String TEstParameter2) {
        this.TEstParameter2 = TEstParameter2;
    }

    public String getTestParameter3() {
        return testParameter3;
    }

    public void setTestParameter3(String testParameter3) {
        this.testParameter3 = testParameter3;
    }
}
