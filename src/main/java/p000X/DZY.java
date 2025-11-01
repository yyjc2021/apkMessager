package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes6.dex */
public final class DZY implements InterfaceC163067jq {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public MigColorScheme A04;
    public boolean A05;

    public static final SettableFuture A00(FbUserSession fbUserSession, ThreadKey threadKey, DZY dzy, String str, long j) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, str);
        AbstractC22355AkG.A1A(graphQlQueryParamSetA0U, "is_e2ee", threadKey.A15());
        SettableFuture settableFutureA06 = C1O9.A02(fbUserSession).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BOH.class, null, "MsgrThreadThemePickerQuery", null, "fbandroid", null, -2030240691, zA1V ? 1 : 0, 3878198049L, 3878198049L, zA1V, true)));
        C24750yX.A0F(settableFutureA06);
        SettableFuture settableFutureA0f = C18N.A0f();
        C1E6.A0D(new C28522DcC(1, j, dzy, threadKey, settableFutureA0f), settableFutureA06);
        return settableFutureA0f;
    }

    @Override // p000X.InterfaceC163067jq
    public ListenableFuture ATP(FbUserSession fbUserSession, ThreadKey threadKey, long j) {
        if (threadKey == null) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("ThreadKey is null");
            FJ2 fj2 = new FJ2();
            fj2.setException(illegalStateExceptionA0P);
            return fj2;
        }
        if (!threadKey.A15()) {
            return A00(fbUserSession, threadKey, this, AbstractC93744aC.A0n(threadKey), j);
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        ((C112715Pz) C273418w.A0D(this.A02)).A00(new DTD(3, j, fbUserSession, threadKey, this, settableFutureA0f), threadKey.A0x());
        return settableFutureA0f;
    }
}
