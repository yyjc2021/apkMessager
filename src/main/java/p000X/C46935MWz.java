package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.MWz */
/* loaded from: classes9.dex */
public final class C46935MWz {
    public Context A00;
    public C273418w A01;

    public final void A00(FbUserSession fbUserSession, InterfaceC50474OUl interfaceC50474OUl, String str, String str2, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        if (str == null || str.length() == 0) {
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "game_id");
        C06T.A00(c06tA0Q, Boolean.valueOf(z), "subscribe");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, Property.SYMBOL_Z_ORDER_SOURCE);
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C45743LjO.class, "InstantGameGameBotSubscriptionMutation", null, "input", "fbandroid", 392635633, 384, 1076594462L, 1076594462L, false, true));
        C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
        AbstractC36438HSt.A1N(c99824lLA02);
        ListenableFuture listenableFutureA04 = c1obA0f.A04(c99824lLA02);
        C273418w.A0J(this.A01, LFk.A00(interfaceC50474OUl, 44), listenableFutureA04);
    }
}
