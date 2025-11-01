package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.87e */
/* loaded from: classes5.dex */
public final class C1732987e implements InterfaceC22080AfG {
    public final C273418w A00 = C273318u.A00(68696);

    @Override // p000X.InterfaceC22080AfG
    public InterfaceC78183kB BJA(FbUserSession fbUserSession, EnumC51172Oe enumC51172Oe, String str, List list, int i) {
        if (str == null || !(!AbstractC18130li.A0Q(str))) {
            throw AbstractC93744aC.A0V();
        }
        C273418w.A0G(this.A00);
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                C145886rQ c145886rQ = new C145886rQ(null, enumC51172Oe, ImmutableList.m410of(), ImmutableList.m410of(), "", AbstractC93764aE.A0e("tileBadge", hashSetA0x, hashSetA0x), 1, true);
                ImmutableList immutableListA0y = AbstractC93734aB.A0y(uriA04);
                C1733087f c1733087f = new C1733087f();
                c1733087f.A00 = immutableListA0y;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C145916rT(c145886rQ, c1733087f);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
