package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.stickers.model.Sticker;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class KI5 implements HOY {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C37489Hrk A01;

    public KI5(FbUserSession fbUserSession, C37489Hrk c37489Hrk) {
        this.A01 = c37489Hrk;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HOY
    public void CEo(Context context, View view, C0X0 c0x0, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS) {
        C24750yX.A0G(sticker, 0);
        AbstractC22363AkO.A1U(context, view, c0x0, interfaceC22548AnS);
        C37489Hrk c37489Hrk = this.A01;
        C34376GKp c34376GKp = (C34376GKp) C273418w.A0D(c37489Hrk.A05);
        FbUserSession fbUserSession = this.A00;
        String str = sticker.A0D;
        InterfaceC44608KzS interfaceC44608KzS = c37489Hrk.A0B;
        C24750yX.A0G(str, 2);
        C71T c71t = (C71T) C273418w.A0D(c34376GKp.A00);
        C22419AlJ c22419AlJ = new C22419AlJ(39, c34376GKp, interfaceC22548AnS, interfaceC44608KzS, context, view);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("sticker_id", str);
        SettableFuture settableFutureA06 = AbstractC36438HSt.A0f(fbUserSession).A06(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(I79.class, "RemoveUserGeneratedAiStickers", null, null, "fbandroid", -990651883, 0, 1504996284L, 1504996284L, false, true)));
        C273418w.A0J(c71t.A03, new H8D(c22419AlJ, 12), settableFutureA06);
    }
}
