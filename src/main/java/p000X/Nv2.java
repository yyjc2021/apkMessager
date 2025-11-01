package p000X;

/* loaded from: classes9.dex */
public final class Nv2 implements InterfaceC50513OWf {
    public final NEj A00;
    public final MGn A01;
    public final String A02;

    public Nv2(NEj nEj) {
        this.A00 = nEj;
        this.A01 = N6B.A01(nEj.A00);
        String str = nEj.A01;
        C24750yX.A0C(str);
        this.A02 = str;
    }

    public static Nv2 A00(NEj nEj) {
        C24750yX.A0G(nEj, 0);
        return new Nv2(nEj);
    }

    @Override // p000X.InterfaceC50513OWf
    public String Aip() {
        return this.A02;
    }

    @Override // p000X.InterfaceC50513OWf
    public MGn BAn() {
        return this.A01;
    }
}
