package p000X;

/* renamed from: X.DNe */
/* loaded from: classes6.dex */
public final class C28129DNe implements InterfaceC30070E7h {
    public final /* synthetic */ B63 A00;

    public C28129DNe(B63 b63) {
        this.A00 = b63;
    }

    @Override // p000X.InterfaceC30070E7h
    public void CZ9(int i) {
        B63 b63 = this.A00;
        if (i != b63.A00) {
            b63.A00 = i;
            CXU cxu = b63.A06;
            if (cxu == null) {
                C24750yX.A0O("membersViewData");
                throw C0RU.createAndThrow();
            }
            cxu.A00(i);
        }
    }
}
