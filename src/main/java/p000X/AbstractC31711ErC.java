package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErC */
/* loaded from: classes7.dex */
public abstract class AbstractC31711ErC extends AbstractC878046y {
    public static final C32772FbK A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C32772FbK c32772FbK = new C32772FbK();
        c32772FbK.A01 = c1AeA0D;
        c32772FbK.A02 = AbstractC165607oQ.A0N();
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c32772FbK.A03 = C273318u.A03(interfaceC76673fl, 99723);
        Context contextA09 = ECI.A09(interfaceC76673fl);
        c32772FbK.A00 = contextA09;
        c32772FbK.A04 = ECG.A0P(contextA09);
        c32772FbK.A05 = C273318u.A03(interfaceC76673fl, 65802);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32772FbK;
    }
}
