package p000X;

/* renamed from: X.47V, reason: invalid class name */
/* loaded from: classes3.dex */
public class C47V extends AbstractC89684Gh implements C48F, C44H {
    public final long A00;

    public C47V(String str, long j) {
        super(str);
        this.A00 = j;
    }

    @Override // p000X.C44H
    public String Ak2(InterfaceC09780Mr interfaceC09780Mr) {
        String strAZB = interfaceC09780Mr.AZB(super.A00);
        return strAZB == null ? AbstractC10760Rg.A0W("", this.A00) : strAZB;
    }

    @Override // p000X.C48F
    public long BMa(InterfaceC09780Mr interfaceC09780Mr) {
        try {
            String strAZB = interfaceC09780Mr.AZB(super.A00);
            return strAZB == null ? this.A00 : Long.parseLong(strAZB);
        } catch (NullPointerException | NumberFormatException unused) {
            return this.A00;
        }
    }
}
