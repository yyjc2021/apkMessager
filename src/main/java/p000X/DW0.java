package p000X;

/* loaded from: classes6.dex */
public final class DW0 implements InterfaceC163847l9 {
    public final /* synthetic */ B50 A00;

    public DW0(B50 b50) {
        this.A00 = b50;
    }

    @Override // p000X.InterfaceC163847l9
    public /* bridge */ /* synthetic */ C1GB Cpl(C41681s6 c41681s6, Object obj) {
        BTJ btj = (BTJ) obj;
        C18O.A1K(c41681s6, 0, btj);
        B50 b50 = this.A00;
        Object obj2 = btj.A01;
        b50.A03 = AbstractC22358AkJ.A1a((Boolean) obj2);
        if (!btj.A02) {
            if (obj2 == null) {
                B50.A01(b50, 2132022331);
                B50.A02(b50, false);
            } else {
                C27742D2d c27742D2d = (C27742D2d) b50.A0C.getValue();
                C273418w.A0C(c27742D2d.A00).markerAnnotate(744822533, "is_profile_picture_synced", b50.A03);
                C23126Axd c23126Axd = b50.A02;
                if (c23126Axd == null) {
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                ((C22G) c23126Axd.A03.getValue()).A00(c23126Axd.A00, CK5.A05);
            }
        }
        return AbstractC22352AkD.A0P();
    }

    @Override // p000X.InterfaceC163847l9
    public C1GB Cq0(C41681s6 c41681s6) {
        return AbstractC22352AkD.A0P();
    }
}
