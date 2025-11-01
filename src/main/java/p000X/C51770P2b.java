package p000X;

/* renamed from: X.P2b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51770P2b extends P38 implements InterfaceC56135Rwa {
    public InterfaceC55688Rmp A00;
    public volatile int A01;
    public volatile int A02;
    public volatile int A03;
    public volatile InterfaceC56148Rwn A04;
    public volatile InterfaceC56149Rwo A05;
    public volatile InterfaceC56152Rwr A06;

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        this.A05 = (InterfaceC56149Rwo) A0D(InterfaceC56149Rwo.A01);
        P3F p3f = InterfaceC56148Rwn.A01;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P38) this).A00;
        if (interfaceC56103Rvt.BVx(p3f)) {
            this.A04 = (InterfaceC56148Rwn) A0D(p3f);
        }
        P3F p3f2 = InterfaceC56152Rwr.A00;
        if (interfaceC56103Rvt.BVx(p3f2)) {
            InterfaceC56160Rwz interfaceC56160RwzA0D = A0D(p3f2);
            C24750yX.A0C(interfaceC56160RwzA0D);
            InterfaceC56152Rwr interfaceC56152Rwr = (InterfaceC56152Rwr) interfaceC56160RwzA0D;
            interfaceC56152Rwr.A7j(this.A00);
            this.A06 = interfaceC56152Rwr;
        }
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        P3F p3f = InterfaceC56135Rwa.A00;
        C24750yX.A0D(p3f);
        return p3f;
    }
}
