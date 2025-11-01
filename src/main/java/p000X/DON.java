package p000X;

/* loaded from: classes6.dex */
public final class DON implements InterfaceC30077E7o {
    public final /* synthetic */ C25704C6b A00;

    public DON(C25704C6b c25704C6b) {
        this.A00 = c25704C6b;
    }

    @Override // p000X.InterfaceC30077E7o
    public void D2i(boolean z) {
        C25704C6b c25704C6b = this.A00;
        c25704C6b.A05 = z;
        C1CI c1ci = c25704C6b.A01;
        if (c1ci == null) {
            C24750yX.A0O("threadUtil");
            throw C0RU.createAndThrow();
        }
        c1ci.A06(new RunnableC28617Dds(c25704C6b));
    }
}
