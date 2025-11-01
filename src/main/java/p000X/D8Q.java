package p000X;

import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class D8Q {
    public long A00;
    public final C273418w A02 = AbstractC22354AkF.A0B();
    public final C273418w A01 = C273318u.A00(147684);

    public static final UserFlowLogger A00(D8Q d8q) {
        return AbstractC93744aC.A0O(d8q.A02);
    }

    @NeverInline
    public static final void A01(D8Q d8q, Function0 function0) {
        if (d8q.A00 != 0) {
            function0.invoke();
        }
    }
}
