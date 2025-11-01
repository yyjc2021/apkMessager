package p000X;

/* renamed from: X.R4i, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54406R4i implements C4C6 {
    public double A00;
    public double A01;
    public int A02;
    public InterfaceC90384Js A03;
    public C4C6 A04;

    @Override // p000X.C4C6
    public double BLC(C4K0 c4k0) {
        C24750yX.A0G(c4k0, 0);
        return Math.min(1.0d, this.A04.BLC(c4k0) + Math.max(0.0d, 1.0d - this.A00) + ((this.A01 * this.A02) / ((C2DR) this.A03.get()).A02));
    }
}
