package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class N0Q {
    public Context A00;
    public C47903MqD A01;
    public OY1 A02;
    public InterfaceC50561OYr A03;
    public String A04;

    public static final void A00(N0Q n0q) {
        LVK lvkBKL = n0q.A03.BKL();
        if (lvkBKL == null) {
            throw AnonymousClass001.A0O();
        }
        lvkBKL.A0a = false;
        lvkBKL.A05().setImportantForAccessibility(0);
    }

    public void A01() {
        InterfaceC50561OYr interfaceC50561OYr = this.A03;
        C0X0 childFragmentManager = interfaceC50561OYr.getChildFragmentManager();
        if (childFragmentManager == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        childFragmentManager.A0v();
        interfaceC50561OYr.D5f(0);
        LVK lvkBKL = interfaceC50561OYr.BKL();
        if (lvkBKL == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (!lvkBKL.A0S() && !interfaceC50561OYr.C8B(true)) {
            interfaceC50561OYr.AGK(2, this.A04);
        }
        A00(this);
    }
}
