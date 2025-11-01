package p000X;

/* renamed from: X.R3m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54387R3m implements InterfaceC90384Js {
    public double A00;
    public double A01;
    public int A02;
    public InterfaceC90384Js A03;

    @Override // p000X.InterfaceC90384Js
    public /* bridge */ /* synthetic */ Object get() {
        Object obj = this.A03.get();
        C24750yX.A0C(obj);
        C2DR c2dr = (C2DR) obj;
        return new C2DR(c2dr.A05, (int) ((this.A00 * c2dr.A02) - (this.A01 * this.A02)), c2dr.A00, c2dr.A04, c2dr.A03, c2dr.A01);
    }
}
