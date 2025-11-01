package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fjv */
/* loaded from: classes7.dex */
public abstract class AbstractC33099Fjv {
    public static final C32739Faa A00(User user, ImmutableList immutableList, boolean z, boolean z2) {
        C24750yX.A0I(user, immutableList);
        C1F6 c1f6A17 = ECF.A17();
        UserKey userKey = user.A0n;
        c1f6A17.A08(userKey);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            c1f6A17.A08(C18N.A0Z(c4ggA0e).A0n);
        }
        C24750yX.A0C(userKey);
        ImmutableSet immutableSetBuild = c1f6A17.build();
        C24750yX.A0C(immutableSetBuild);
        ImmutableSet immutableSetA08 = ImmutableSet.A08(immutableList);
        C24750yX.A0C(immutableSetA08);
        C32739Faa c32739Faa = new C32739Faa();
        c32739Faa.A00 = userKey;
        c32739Faa.A01 = immutableSetBuild;
        c32739Faa.A02 = immutableSetA08;
        c32739Faa.A04 = z;
        c32739Faa.A03 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32739Faa;
    }
}
