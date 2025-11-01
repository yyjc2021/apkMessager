package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicksilver.common.sharing.GameAsyncShareExtras;
import com.facebook.quicksilver.common.sharing.GameShareExtras;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class GAR {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public static final Integer A00(Context context, FbUserSession fbUserSession, GAR gar, String str, List list) {
        C34060G2l c34060G2l = (C34060G2l) C273418w.A0D(gar.A02);
        Gz7 gz7 = new Gz7(context, fbUserSession, gar, str, list);
        C24750yX.A0G(fbUserSession, 0);
        if (list != null && !C0DB.A01(list)) {
            EZI ezi = new EZI(29);
            ezi.A0A("game_id", str);
            ezi.A0B("thread_id", list);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            ListenableFuture listenableFutureA0p = ECI.A0p((C1OB) C1C7.A02(null, fbUserSession, 16586), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31542EoT.class, "GameShareMutation", null, "input", "fbandroid", 1658204650, 384, 3335455227L, 3335455227L, false, true)), 216762292783668L);
            C273418w.A0J(c34060G2l.A01, new H8D(gz7, 10), listenableFutureA0p);
        }
        return C0RG.A0j;
    }

    public final Integer A01(Context context, Intent intent, FbUserSession fbUserSession) {
        String str;
        if (intent == null || context == null) {
            return C0RG.A01;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("destination_thread_ids");
        GameShareExtras gameShareExtras = (GameShareExtras) intent.getParcelableExtra("mn_games_share_extras");
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty() || gameShareExtras == null) {
            return C0RG.A1O;
        }
        int iIntValue = gameShareExtras.A00().intValue();
        if (iIntValue == 2) {
            return A00(context, fbUserSession, this, gameShareExtras.A01, stringArrayListExtra);
        }
        if (iIntValue == 0) {
            GameAsyncShareExtras gameAsyncShareExtras = (GameAsyncShareExtras) gameShareExtras;
            String str2 = ((GameShareExtras) gameAsyncShareExtras).A01;
            String str3 = gameAsyncShareExtras.A06;
            String str4 = gameAsyncShareExtras.A03;
            String str5 = gameAsyncShareExtras.A05;
            C34060G2l c34060G2l = (C34060G2l) C273418w.A0D(this.A02);
            C273418w.A0E(c34060G2l.A00).execute(new HFV(fbUserSession, new Gz6(fbUserSession, this), c34060G2l, str4, str2, str3, str5, stringArrayListExtra));
            return C0RG.A0j;
        }
        switch (iIntValue) {
            case 1:
                str = "CHALLENGE_CREATION";
                break;
            case 2:
            default:
                str = "ASYNC_SHARE";
                break;
            case 3:
                str = "SCORE_SHARE";
                break;
            case 4:
                str = "SCREENSHOT_SHARE";
                break;
        }
        throw AbstractC10760Rg.A04("Unhandled share type: ", str);
    }
}
