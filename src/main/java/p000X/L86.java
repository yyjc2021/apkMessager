package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes9.dex */
public final class L86 {
    public ED0 A00;

    public L86() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A00 = (ED0) AbstractC29061Hl.A06(AbstractC93764aE.A08(contextA0H), 99083);
    }

    public final Integer A00(Integer num, String str) {
        if (AbstractC36436HSr.A0E(num, 0) == 0) {
            return C0RG.A00;
        }
        ED0 ed0 = this.A00;
        CallerContext.A0B(str);
        ed0.A01();
        CallerContext.A0B(str);
        return ((AbstractC30205ECy) ed0).A01 ? C0RG.A0u : C0RG.A15;
    }
}
