package p000X;

import android.view.ViewGroup;

/* renamed from: X.98Q, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C98Q extends AbstractC200869fz {
    public final void A01(ViewGroup viewGroup, C190058xK c190058xK, InterfaceC21889Ac8 interfaceC21889Ac8) {
        C02M.A05("GridViewSelfItemDefinition.bind", -1635029712);
        try {
            C44C c44cA00 = ((C189628wW) interfaceC21889Ac8).A04;
            if (c44cA00 == null) {
                c44cA00 = A00(viewGroup);
            }
            C98B c98b = (C98B) c44cA00;
            C24750yX.A0I(c190058xK, c98b);
            if (!c190058xK.equals(c98b.A00)) {
                c98b.A01.D2Z(AbstractC93744aC.A0P(c190058xK.A01));
                c98b.A00 = c190058xK;
            }
            C02M.A00(-372952640);
        } catch (Throwable th) {
            C02M.A00(1198810963);
            throw th;
        }
    }
}
