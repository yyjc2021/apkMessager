package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GdA */
/* loaded from: classes7.dex */
public final class C34657GdA implements CallerContextable {
    public static final String __redex_internal_original_name = "MontageListLoaderPostSortResultHandler";

    public final void A00(FbUserSession fbUserSession, C476327u c476327u, ImmutableList immutableList) {
        EnumC476227t enumC476227t = c476327u.A01;
        if (EnumC476227t.A02 == enumC476227t || immutableList == null || immutableList.isEmpty()) {
            return;
        }
        C64N c64n = (C64N) C1C7.A05(fbUserSession, C18N.A1X(ECF.A0w(68015), 72341693240057332L) ? 100792 : 98407);
        C29931Lm c29931LmA0J = ECF.A0J(fbUserSession, 68045);
        if (enumC476227t == EnumC476227t.A03 || enumC476227t == EnumC476227t.A04) {
            ((C868842l) c29931LmA0J.get()).A00(enumC476227t, c64n.A06(AbstractC33196FlX.A00(immutableList)));
        }
    }
}
