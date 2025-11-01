package p000X;

/* renamed from: X.DRg */
/* loaded from: classes6.dex */
public final class C28234DRg implements InterfaceC30129E9p {
    public final /* synthetic */ B43 A00;

    public C28234DRg(B43 b43) {
        this.A00 = b43;
    }

    @Override // p000X.InterfaceC30129E9p
    public void Bzu() {
        B43 b43 = this.A00;
        InterfaceC875145m interfaceC875145m = b43.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = b43.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh("group_invite_fragment");
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30129E9p
    public void CBb() {
    }
}
