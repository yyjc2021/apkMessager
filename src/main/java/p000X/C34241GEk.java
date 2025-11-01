package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashSet;

/* renamed from: X.GEk */
/* loaded from: classes7.dex */
public final class C34241GEk {
    public static SettableFuture A00(FbUserSession fbUserSession, C2MA c2ma, Long l, int i) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Integer numA0r = AbstractC22354AkF.A0r();
        ImmutableList.Builder builder = ImmutableList.builder();
        if (i > 0) {
            int i2 = 0;
            do {
                if ((i & 1) == 1) {
                    builder.add((Object) Integer.valueOf(i2));
                }
                i >>>= 1;
                i2++;
            } while (i > 0);
        }
        return ((C475527g) C1C7.A02(null, fbUserSession, 65846)).A06(new C477928l(C1C4.A01(builder), null, null, c2ma != null ? Integer.valueOf(c2ma.ordinal()) : null, numA0r, 0, null, l, "NAME", AbstractC93764aE.A0e("contactExactTypes", hashSetA0x, hashSetA0x), false, false, false, true, false, false, false));
    }
}
