package p000X;

/* renamed from: X.Tmq */
/* loaded from: classes11.dex */
public final class C59354Tmq implements InterfaceC60132U9w {
    public final /* synthetic */ C56670SOb A00;

    public C59354Tmq(C56670SOb c56670SOb) {
        this.A00 = c56670SOb;
    }

    @Override // p000X.InterfaceC60132U9w
    public void CKB(int i, int i2) {
        C56670SOb c56670SOb = this.A00;
        synchronized (c56670SOb.A09) {
            int iA00 = AbstractC57707Sth.A00(C0RG.A00);
            c56670SOb.A01((i2 == iA00 || i != iA00) ? EnumC57432hl.FULL_BALANCE : EnumC57432hl.NO_BALANCE);
            c56670SOb.A02(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0015 A[Catch: all -> 0x0022, TryCatch #0 {, blocks: (B:24:0x0005, B:31:0x0018, B:32:0x001a, B:33:0x0020, B:29:0x0012, B:30:0x0015), top: B:38:0x0005 }] */
    @Override // p000X.InterfaceC60132U9w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CKC(int i, int i2, int i3) {
        EnumC57432hl enumC57432hl;
        C56670SOb c56670SOb = this.A00;
        synchronized (c56670SOb.A09) {
            int iA00 = AbstractC57707Sth.A00(C0RG.A00);
            if (i3 == iA00) {
                enumC57432hl = EnumC57432hl.FULL_BALANCE;
                c56670SOb.A01(enumC57432hl);
                c56670SOb.A02(this);
            } else {
                if (i2 == iA00) {
                    enumC57432hl = EnumC57432hl.FB_BALANCE;
                } else if (i == iA00) {
                    enumC57432hl = EnumC57432hl.NO_BALANCE;
                }
                c56670SOb.A01(enumC57432hl);
                c56670SOb.A02(this);
            }
        }
    }
}
