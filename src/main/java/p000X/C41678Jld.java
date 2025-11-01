package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Jld */
/* loaded from: classes8.dex */
public final class C41678Jld {
    public final C273418w A02 = AbstractC165607oQ.A0K();
    public final C273418w A00 = C273518x.A00(16437);
    public final C273418w A01 = AbstractC165607oQ.A0O();

    public static final void A00(C41678Jld c41678Jld, InterfaceC44537KyJ interfaceC44537KyJ) {
        C273418w.A0E(c41678Jld.A02).execute(new KTI(interfaceC44537KyJ));
    }

    public final void A01(Context context, FbUserSession fbUserSession, C56522SCd c56522SCd, C138376dw c138376dw, InterfaceC44537KyJ interfaceC44537KyJ, String str, String str2) {
        String str3 = str2;
        C18P.A1K(context, fbUserSession);
        C24750yX.A0G(c138376dw, 6);
        if (str2 == null) {
            str3 = "";
        }
        if (str != null) {
            if (str3.equals("off")) {
                A00(this, interfaceC44537KyJ);
            } else {
                if (!str3.equals("asr")) {
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, str);
                    graphQlQueryParamSetA0U.A07("locales", ImmutableList.m411of((Object) str3));
                    long jA0B = C18N.A0B(C1CO.A03(), 72623739447084508L);
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I2R.class, null, "FetchVideoCaptionsGraphQL", null, "fbandroid", null, -1237255291, 0, 3079731125L, 3079731125L, false, true));
                    c84793wtA0F.A0C(jA0B);
                    c84793wtA0F.A0B(jA0B);
                    c84793wtA0F.A0C.add(AbstractC10760Rg.A0Z("video_id=", str));
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    AbstractC93734aB.A1N(c84793wtA0F, 2444622522461689L);
                    C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
                    C273418w.A0J(this.A00, new KJW(c85303yDA03, c56522SCd, interfaceC44537KyJ, this, str, 3), c85303yDA03);
                    c138376dw.A00.A00 = c85303yDA03;
                    return;
                }
                C273418w.A0E(this.A02).execute(new KVN(new C40798JSx(str, null, null, true), interfaceC44537KyJ));
            }
        }
        c138376dw.A00.A00 = null;
    }
}
