package p000X;

/* renamed from: X.Hzp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37899Hzp extends AbstractC37900Hzq {
    public final /* synthetic */ C2FW A00;
    public final /* synthetic */ InterfaceC09350Kg A01;

    public C37899Hzp(C2FW c2fw, InterfaceC09350Kg interfaceC09350Kg) {
        this.A00 = c2fw;
        this.A01 = interfaceC09350Kg;
    }

    @Override // p000X.C3CN
    public void A00(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        C49E c49e = this.A00.A00.A02;
        if (c49e.A04.remove(this)) {
            C49E.A00(c49e);
        }
        this.A01.resumeWith(c2d2.A09());
    }
}
