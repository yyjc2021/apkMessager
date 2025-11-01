package p000X;

/* renamed from: X.8YV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8YV {
    public final C120135lR A00;
    public final C478428q A01;

    public C8YV(C478428q c478428q, int i) {
        this.A01 = c478428q;
        C120135lR c120135lR = new C120135lR();
        c120135lR.A00 = i;
        this.A00 = c120135lR;
    }

    public final C8YU A00() {
        C8YU c8yu = C8YU.A02;
        return new C8YU(this.A01.A00(), this.A00.hashCode());
    }

    public final void A01(InterfaceC21954AdD interfaceC21954AdD) {
        this.A01.A03(interfaceC21954AdD);
        C120135lR c120135lR = this.A00;
        c120135lR.A00 = (c120135lR.A00 * 31) + interfaceC21954AdD.BS6();
    }

    public final void A02(String str, String str2) {
        C24750yX.A0G(str, 0);
        this.A01.A04(str, str2);
        C120135lR c120135lR = this.A00;
        c120135lR.A00(str);
        c120135lR.A00(str2);
    }

    public final void A03(String str, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        this.A01.A04(boolValueOf, str);
        C120135lR c120135lR = this.A00;
        c120135lR.A00(boolValueOf);
        c120135lR.A00(str);
    }

    public C8YV() {
        this.A01 = new C478428q();
        this.A00 = new C120135lR();
    }
}
