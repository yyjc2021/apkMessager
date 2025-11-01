package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QAZ {
    public static R7G A00(Context context, AnonymousClass473 anonymousClass473, R7F r7f) {
        C24750yX.A0I(context, anonymousClass473);
        K4F k4f = r7f.A00;
        C24750yX.A0G(k4f, 3);
        R7G r7g = new R7G();
        r7g.A00 = context;
        r7g.A04 = anonymousClass473;
        r7g.A02 = k4f;
        NG2 ng2 = new NG2();
        ng2.A02 = "memu_onboarding";
        r7g.A03 = ng2.A01();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r7g;
    }
}
