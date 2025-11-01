package p000X;

/* renamed from: X.5yY */
/* loaded from: classes4.dex */
public final class C126965yY implements InterfaceC76783hN {
    public final C126955yX[] A00;
    public final /* synthetic */ C126945yW A01;

    public C126965yY(C126945yW c126945yW, C126955yX[] c126955yXArr) {
        this.A01 = c126945yW;
        this.A00 = c126955yXArr;
    }

    public final void A00() {
        for (C126955yX c126955yX : this.A00) {
            InterfaceC76093eU interfaceC76093eU = c126955yX.A00;
            if (interfaceC76093eU == null) {
                C24750yX.A0O("handle");
                throw C0RU.createAndThrow();
            }
            interfaceC76093eU.dispose();
        }
    }

    @Override // p000X.InterfaceC76783hN
    public void BUl(Throwable th) {
        A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DisposeHandlersOnCancel[");
        sbA0k.append(this.A00);
        return C18P.A0p(sbA0k);
    }
}
