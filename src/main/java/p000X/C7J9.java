package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J9 */
/* loaded from: classes4.dex */
public abstract class C7J9 extends AbstractC878046y {
    /* JADX WARN: Type inference failed for: r0v11, types: [X.4dA] */
    public static final C4d4 A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        final C4d4 c4d4 = new C4d4();
        c4d4.A02 = fbUserSessionA0A;
        c4d4.A01 = FbInjector.A00();
        c4d4.A04 = (C95234d6) C1C7.A05(fbUserSessionA0A, 69226);
        new E3Z(AbstractC29061Hl.A02(fbUserSessionA0A, 69476), 2).invoke(new C43769Kkr(c4d4, 26));
        c4d4.A00 = TimeUnit.MINUTES.toMillis(10L);
        c4d4.A05 = C273318u.A00(16396);
        c4d4.A03 = new Runnable() { // from class: X.4dA
            public static final String __redex_internal_original_name = "SupervisionScreenTimePeriodicScheduler$uploadTask$1";

            @Override // java.lang.Runnable
            public void run() {
                C4d4 c4d42 = c4d4;
                C95234d6.A00(c4d42.A04, true);
                AbstractC93754aD.A0I(c4d42.A05).postDelayed(this, c4d42.A00);
            }
        };
        c4d4.A06 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4d4;
    }

    public static final C95234d6 A01(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C95234d6 c95234d6 = new C95234d6();
        c95234d6.A00 = fbUserSessionA0A;
        c95234d6.A01 = AbstractC93734aB.A0Y();
        c95234d6.A02 = AbstractC93754aD.A0Q(82497);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c95234d6;
    }
}
