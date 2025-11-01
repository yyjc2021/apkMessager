package p000X;

/* loaded from: classes9.dex */
public class OKO extends RuntimeException {
    public final int errorCode;
    public final String errorDescription;
    public final String errorTitle;

    public OKO(int i, String str, String str2) {
        super(str2);
        this.errorCode = i;
        this.errorTitle = str;
        this.errorDescription = str2;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("Code: ");
        sbA0o.append(this.errorCode);
        sbA0o.append("Title: ");
        sbA0o.append(this.errorTitle);
        sbA0o.append("Description: ");
        sbA0o.append(this.errorDescription);
        return C24750yX.A03(sbA0o);
    }
}
