package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GPH {
    public static final C273418w A00 = C273518x.A00(67365);

    public static final ImmutableList A00() {
        Object objA01;
        FbUserSession fbUserSessionA02 = C1BN.A02();
        ImmutableList.Builder builder = ImmutableList.builder();
        if (((C34331dm) C273418w.A0D(A00)).A03(fbUserSessionA02, 9) && (objA01 = C272118f.A01(99600)) != null) {
            builder.add(objA01);
        }
        return C1C4.A01(builder);
    }
}
