package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC154287Ip extends AbstractC878046y {
    public static final C7Sh A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C7Sh c7Sh = new C7Sh();
        c7Sh.A07 = C7Sh.class.getName();
        c7Sh.A08 = new C06A(0);
        c7Sh.A05 = C273518x.A00(98437);
        c7Sh.A06 = AbstractC29061Hl.A02(fbUserSessionA0A, 67889);
        c7Sh.A04 = C273318u.A00(66044);
        c7Sh.A03 = AbstractC93734aB.A0d();
        c7Sh.A02 = AbstractC93734aB.A0W();
        c7Sh.A01 = fbUserSessionA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7Sh;
    }
}
