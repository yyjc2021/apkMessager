package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Nzo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49811Nzo implements InterfaceC09450Kv {
    public NP2 A00;
    public C47363Mgs A01;

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        String str;
        int iA00 = C0D8.A00(310884998);
        boolean zA0Q = C24750yX.A0Q(0, context, intent);
        String stringExtra = intent.getStringExtra("shortcut_receiver_game_id");
        if (stringExtra != null) {
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, stringExtra, "app_id");
            this.A01 = (C47363Mgs) AbstractC272018e.A05(132688);
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            this.A00 = (NP2) C28231Dh.A01(context, 132782);
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            if (this.A01 == null) {
                str = "instantGamesAddedShortcutMutationHelper";
            } else {
                C24750yX.A0G(fbUserSessionA08, 0);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45769Ljo.class, "InstantGamesAddedShortcutMutation", null, "input", "fbandroid", 156353441, 384, 1305406505L, 1305406505L, false, zA0Q));
                C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSessionA08);
                AbstractC36438HSt.A1N(c99824lLA02);
                c1obA0f.A04(c99824lLA02);
                C18N.A1I(fbSharedPreferencesA0W.edit(), C18O.A0K(AbstractC47627MlW.A05, stringExtra), zA0Q);
                NP2 np2 = this.A00;
                if (np2 == null) {
                    str = "quicksilverLogger";
                } else {
                    np2.A0A(EnumC46668MKu.A0y);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C0D8.A01(427597850, iA00);
    }
}
