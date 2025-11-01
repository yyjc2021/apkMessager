package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.51W */
/* loaded from: classes4.dex */
public final class C51W {
    public static final ImmutableSet A00;

    static {
        ImmutableSet immutableSetA04 = ImmutableSet.A04(20150314, 20150311, 20141218);
        C24750yX.A0C(immutableSetA04);
        A00 = immutableSetA04;
    }

    public static final boolean A00(int i) {
        long j;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (i == 20141218) {
            j = 36323938588906469L;
        } else if (i == 20150311) {
            j = 36323938588775395L;
        } else {
            if (i != 20150314) {
                return false;
            }
            j = 36323938588840932L;
        }
        return C18N.A1X(interfaceC90164IoA08, j);
    }

    public final ImmutableSet A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C1F6 c1f6 = new C1F6();
        C4GG c4ggA0e = C18N.A0e(A00);
        while (c4ggA0e.hasNext()) {
            Number number = (Number) c4ggA0e.next();
            C24750yX.A0F(number);
            if (A00(number.intValue())) {
                c1f6.A08(number);
            }
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        return immutableSetBuild;
    }
}
