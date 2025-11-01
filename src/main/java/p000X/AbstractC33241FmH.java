package p000X;

import com.facebook.messaging.onetrace.OneTraceInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.FmH, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33241FmH {
    public static OneTraceInfo A00(AbstractC38141kx abstractC38141kx) {
        OneTraceInfo oneTraceInfo = null;
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("tr_id"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "ed_id", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "req_id", null);
        if ((strA0J != null && strA0q != null) || strA0q2 != null) {
            oneTraceInfo = new OneTraceInfo();
            oneTraceInfo.A00 = strA0q;
            oneTraceInfo.A01 = strA0q2;
            oneTraceInfo.A02 = strA0J;
            AnonymousClass066.A04(((strA0J == null || strA0q == null) && strA0q2 == null && (strA0J == null || strA0q != null)) ? false : true);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return oneTraceInfo;
    }
}
