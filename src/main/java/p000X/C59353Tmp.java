package p000X;

/* renamed from: X.Tmp */
/* loaded from: classes11.dex */
public final class C59353Tmp implements InterfaceC60132U9w {
    public final /* synthetic */ C56669SOa A00;

    public C59353Tmp(C56669SOa c56669SOa) {
        this.A00 = c56669SOa;
    }

    @Override // p000X.InterfaceC60132U9w
    public void CKB(int i, int i2) {
        EnumC57432hl enumC57432hl;
        C56669SOa c56669SOa = this.A00;
        synchronized (c56669SOa.A09) {
            int iA00 = AbstractC57707Sth.A00(C0RG.A01);
            if (i == iA00 || i2 == iA00) {
                enumC57432hl = EnumC57432hl.UNKNOWN_BALANCE;
            } else {
                int iA002 = AbstractC57707Sth.A00(C0RG.A00);
                enumC57432hl = (i2 == iA002 || i != iA002 || i2 < AbstractC57707Sth.A00(C0RG.A0C) || i2 > AbstractC57707Sth.A00(C0RG.A0N)) ? EnumC57432hl.FULL_BALANCE : EnumC57432hl.NO_BALANCE;
            }
            c56669SOa.A01(enumC57432hl);
            c56669SOa.A02(this);
        }
    }

    @Override // p000X.InterfaceC60132U9w
    public /* synthetic */ void CKC(int i, int i2, int i3) {
    }
}
