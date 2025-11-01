package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IEN extends AbstractC878046y {
    public static final JB5 A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        JB5 jb5 = new JB5();
        jb5.A00 = fbUserSessionA0A;
        jb5.A02 = C273318u.A00(66272);
        jb5.A01 = C273518x.A00(16959);
        jb5.A03 = AbstractC165607oQ.A0K();
        jb5.A06 = AnonymousClass001.A0w();
        jb5.A05 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jb5;
    }
}
