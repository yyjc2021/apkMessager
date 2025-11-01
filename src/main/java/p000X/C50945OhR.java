package p000X;

/* renamed from: X.OhR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50945OhR implements InterfaceC55596RlJ {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final C53223Q7w A05;
    public final C53711QYs A06;

    public C50945OhR(C53223Q7w c53223Q7w, C53711QYs c53711QYs, int i, int i2, int i3, int i4, int i5) {
        C24750yX.A0G(c53711QYs, 1);
        this.A06 = c53711QYs;
        this.A05 = c53223Q7w;
        this.A02 = i;
        this.A01 = i2;
        this.A03 = i3;
        this.A04 = i4;
        this.A00 = i5;
    }

    @Override // p000X.InterfaceC55596RlJ
    public InterfaceC56106Rw6 AJw() {
        return new C50954Oha(this.A05, this.A06, this.A02, this.A01, this.A03, this.A04, this.A00);
    }
}
