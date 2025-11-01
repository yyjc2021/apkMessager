package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3Dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68843Dh {
    public static void A00(FbUserSession fbUserSession, Function1 function1, Function1 function12) {
        C84793wt c84793wtA0F = C18O.A0F(new GraphQlQueryParamSet(), new C84783ws(C669531n.class, null, "GameLoadingAvatarAnimationQuery", null, "fbandroid", null, 1801410436, 0, 601043299L, 601043299L, false, true));
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C24750yX.A0C(c1obA02);
        C1E6.A0D(new C28533DcN(function12, function1, 11), c1obA02.A06(c84793wtA0F));
    }
}
