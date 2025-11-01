package p000X;

/* loaded from: classes9.dex */
public final /* synthetic */ class OI8 implements InterfaceC09210Jk, InterfaceC44245KtR {
    public final /* synthetic */ MW4 A00;

    public OI8(MW4 mw4) {
        this.A00 = mw4;
    }

    @Override // p000X.InterfaceC44245KtR
    public final void C16(AbstractC42488K9m abstractC42488K9m) {
        C24750yX.A0G(abstractC42488K9m, 0);
        MW4 mw4 = this.A00;
        mw4.A0C = true;
        new C48333MzT(NOT.A00(), mw4.A08).A00(C0RG.A04);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC44245KtR) && (obj instanceof InterfaceC09210Jk)) {
            return C24750yX.areEqual(getFunctionDelegate(), ((InterfaceC09210Jk) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return new C0L1(1, this.A00, MW4.class, "onDismiss", "onDismiss(Lcom/facebook/fds/tooltip/FDSTooltip;)Z", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
