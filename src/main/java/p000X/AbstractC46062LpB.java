package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.LpB */
/* loaded from: classes9.dex */
public abstract class AbstractC46062LpB extends AbstractC878046y {
    public static final LWS A00(C45U c45u) {
        LAU lau = LAU.$redex_init_class;
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        LWS lws = new LWS();
        lws.A01 = c1AeA0D;
        Context contextA04 = ECJ.A04(c1AeA0D);
        lws.A00 = contextA04;
        lws.A02 = C273518x.A00(131358);
        lws.A03 = ECG.A0O(contextA04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lws;
    }
}
