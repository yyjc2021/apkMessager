package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QAs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53291QAs {
    public static void A00(String str, InterfaceC56215RyJ interfaceC56215RyJ) {
        QMo qMoAXb = interfaceC56215RyJ.AXb();
        C24750yX.A0G(str, 1);
        RZI rzi = new RZI();
        rzi.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qMoAXb.A00(rzi);
    }
}
