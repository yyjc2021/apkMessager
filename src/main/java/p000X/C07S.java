package p000X;

import android.os.Bundle;

/* renamed from: X.07S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07S {
    public final AbstractC11930Wj A00;

    public void A01() {
        AbstractC11930Wj abstractC11930Wj = this.A00;
        abstractC11930Wj.A03.A1C(null, abstractC11930Wj, abstractC11930Wj);
    }

    @Deprecated
    public Bundle A00() {
        C0X0 c0x0 = this.A00.A03;
        if (c0x0.A05 instanceof InterfaceC09720Mh) {
            C0X0.A0J(c0x0, AnonymousClass001.A0P("You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."));
            throw C0RU.createAndThrow();
        }
        Bundle bundleA0U = c0x0.A0U();
        if (bundleA0U.isEmpty()) {
            return null;
        }
        return bundleA0U;
    }

    public C07S(AbstractC11930Wj abstractC11930Wj) {
        this.A00 = abstractC11930Wj;
    }
}
