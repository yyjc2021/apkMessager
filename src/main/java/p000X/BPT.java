package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPT extends AbstractC878046y {
    public static final D3Q A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        D3Q d3q = new D3Q();
        d3q.A00 = fbUserSessionA0A;
        d3q.A03 = AbstractC29061Hl.A02(fbUserSessionA0A, 65701);
        d3q.A02 = AbstractC29061Hl.A02(fbUserSessionA0A, 65705);
        d3q.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 65700);
        d3q.A01 = C273318u.A00(99150);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(529121621636450L));
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        d3q.A05 = privacyContextNewPrivacyContextNative;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return d3q;
    }
}
