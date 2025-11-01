package p000X;

/* renamed from: X.1tn */
/* loaded from: classes2.dex */
public final class C42491tn extends C4MX implements InterfaceC88414Aa {
    public final AbstractC879847y A00;

    public C42491tn(AbstractC879847y abstractC879847y) {
        this.A00 = abstractC879847y;
    }

    @Override // p000X.C4MX
    public void A06(Throwable th) {
        AbstractC879847y abstractC879847y = this.A00;
        AbstractC879847y abstractC879847yA05 = super.A00;
        if (abstractC879847yA05 == null) {
            abstractC879847yA05 = A05();
        }
        abstractC879847y.A0T(abstractC879847yA05);
    }

    @Override // p000X.C4MX
    public boolean A07() {
        return true;
    }

    @Override // p000X.InterfaceC88414Aa
    public boolean AF0(Throwable th) {
        AbstractC879847y abstractC879847yA05 = super.A00;
        if (abstractC879847yA05 == null) {
            abstractC879847yA05 = A05();
        }
        return abstractC879847yA05.A0V(th);
    }

    @Override // p000X.InterfaceC88414Aa
    public InterfaceC880948m B4O() {
        AbstractC879847y abstractC879847y = super.A00;
        return abstractC879847y == null ? A05() : abstractC879847y;
    }
}
