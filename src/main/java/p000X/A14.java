package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class A14 {
    public static final long A05 = TimeUnit.DAYS.toSeconds(1);
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(FbUserSession fbUserSession, InterfaceC44421KwP interfaceC44421KwP, A14 a14, C8I3 c8i3, String str, String str2, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        Map mapA00 = AbstractC175188Fq.A00(a14.A00, (InterfaceC22254Aia) AbstractC93744aC.A0f(a14.A01, 67992));
        C24750yX.A0C(mapA00);
        C58472je c58472jeA00 = C92F.A00(mapA00);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("id", str);
        C24750yX.A0F(c58472jeA00);
        graphQlQueryParamSetA0U.A01(c58472jeA00, "device_capabilities");
        graphQlQueryParamSetA0U.A06("crypto_hash", str2);
        graphQlQueryParamSetA0U.A06("thumbnail_shape", "SQUARE");
        graphQlQueryParamSetA0U.A05("preview_video_effect_thumbnail_width", Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels));
        graphQlQueryParamSetA0U.A05("preview_video_effect_thumbnail_height", Integer.valueOf(Resources.getSystem().getDisplayMetrics().heightPixels));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9EH.class, null, "SingleEffectQuery", null, "fbandroid", null, -2030478371, 0, 3588633723L, 3588633723L, false, zA0Q));
        if (z) {
            long j = A05;
            c84793wtA0F.A0C(j);
            c84793wtA0F.A0B(j);
        } else {
            c84793wtA0F.A04 = 0L;
        }
        C273418w.A0G(a14.A04);
        SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
        KJW kjw = new KJW(c8i3, fbUserSession, interfaceC44421KwP, a14, str, 0);
        C92X c92x = (C92X) C273418w.A0D(a14.A03);
        C92X.A00(c92x);
        Executor executor = c92x.A01;
        if (executor == null) {
            throw AnonymousClass001.A0O();
        }
        C1E6.A0E(kjw, settableFutureA0T, executor);
    }
}
