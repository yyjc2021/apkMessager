package p000X;

/* renamed from: X.DHa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27978DHa implements C48Y {
    public final /* synthetic */ C27609CyX A00;
    public final /* synthetic */ boolean A01;

    public C27978DHa(C27609CyX c27609CyX, boolean z) {
        this.A00 = c27609CyX;
        this.A01 = z;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        EnumC25999CMt enumC25999CMt;
        C27609CyX c27609CyX = this.A00;
        C0M4 c0m4 = c27609CyX.A07.A00;
        AbstractC22353AkE.A0b(c0m4).A09("RECOVERY_CODE_SETUP_API_END");
        if (!(obj instanceof C93844aN)) {
            C37 c37 = C37.A00;
            c27609CyX.A01 = false;
            AbstractC22357AkI.A0G(c27609CyX.A05).A01(c27609CyX.A02, c37);
            return;
        }
        AbstractC22357AkI.A0G(c27609CyX.A05).A01(c27609CyX.A02, C3B.A00);
        if (this.A01) {
            enumC25999CMt = EnumC25999CMt.A0Y;
        } else {
            DMU dmuA0b = AbstractC22353AkE.A0b(c0m4);
            if (dmuA0b.A00 == EnumC25999CMt.A0f) {
                C273418w.A0G(dmuA0b.A07);
            }
            enumC25999CMt = dmuA0b.A00;
        }
        AbstractC22361AkM.A1C(c27609CyX.A03, enumC25999CMt);
    }
}
