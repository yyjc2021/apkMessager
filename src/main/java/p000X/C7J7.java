package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J7 */
/* loaded from: classes4.dex */
public abstract class C7J7 extends AbstractC878046y {
    public static final C122775qE A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C122775qE c122775qE = new C122775qE();
        c122775qE.A00 = fbUserSessionA0A;
        c122775qE.A01 = AbstractC93734aB.A0d();
        c122775qE.A06 = new Object();
        c122775qE.A05 = (EB7) C1C7.A05(fbUserSessionA0A, 65623);
        c122775qE.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 83208);
        c122775qE.A02 = AbstractC29061Hl.A02(fbUserSessionA0A, 66117);
        c122775qE.A03 = C273318u.A00(68418);
        c122775qE.A07 = AnonymousClass001.A0t();
        c122775qE.A08 = new AtomicLong(0L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c122775qE;
    }
}
