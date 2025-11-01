package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class D49 {
    public static final D49 A01 = new D49();
    public static final C273418w A00 = C273518x.A00(16437);

    public final void A00(FbUserSession fbUserSession, String str, String str2, Function0 function0, boolean z) {
        String strA0w;
        String strA0w2;
        C24750yX.A0G(fbUserSession, 0);
        File fileA0G = AnonymousClass001.A0G(str);
        Uri uriA0F = AbstractC93734aB.A0F(str2);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        boolean zA02 = AbstractC83543uH.A02(uriA0F);
        if (z) {
            if (zA02 || AbstractC83543uH.A00(uriA0F)) {
                if (AbstractC83543uH.A00(uriA0F) || AbstractC83543uH.A02(uriA0F)) {
                    List<String> pathSegments = uriA0F.getPathSegments();
                    if (pathSegments.size() < 3 || (strA0w2 = C18N.A0w(pathSegments, 2)) == null) {
                        return;
                    }
                    AbstractC42681u7.A02(null, null, new C29050DmC(contextA00, fbUserSession, function0, fileA0G, strA0w2, null, 7), AbstractC93754aD.A10(), 3);
                    return;
                }
                return;
            }
            return;
        }
        if (zA02 || AbstractC83543uH.A00(uriA0F)) {
            if (AbstractC83543uH.A00(uriA0F) || AbstractC83543uH.A02(uriA0F)) {
                List<String> pathSegments2 = uriA0F.getPathSegments();
                if (pathSegments2.size() < 3 || (strA0w = C18N.A0w(pathSegments2, 2)) == null) {
                    return;
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, strA0w);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BN7.class, null, "VideoXMAQuery", null, "fbandroid", null, -2045803286, 0, 579776364L, 579776364L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                C273418w.A0J(A00, new C28533DcN(function0, fileA0G, 17), AbstractC119455kA.A00(AbstractC93744aC.A0T(fbUserSession, c84793wtA0F)));
            }
        }
    }
}
