package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GJ0 {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public C5LB A06;

    public static void A00(Context context, FbUserSession fbUserSession, C33710FuK c33710FuK, GJ0 gj0, String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("page_id", str);
        C5LB c5lb = gj0.A06;
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31637Eq0.class, null, "ThreadSettingPageInfoQuery", null, "fbandroid", null, -1495937530, 0, 2558065292L, 2558065292L, false, true));
        AbstractC93734aB.A1N(c84793wtA0F, 932216603918168L);
        c5lb.A04(new EWn(3, context, c33710FuK, gj0), c1obA02.A03(c84793wtA0F), "thread_setting_page_info");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(FbUserSession fbUserSession, C33710FuK c33710FuK, C183368jz c183368jz, GJ0 gj0, String str) {
        boolean z;
        if (c183368jz != null) {
            c33710FuK.A00.A05.A00(c183368jz, null);
            ImmutableList immutableList = c183368jz.A01;
            EnumC183358jy enumC183358jy = c183368jz.A00;
            if (enumC183358jy != null && enumC183358jy != EnumC183358jy.CONTROL_GROUP && enumC183358jy != EnumC183358jy.EXCLUDED_FROM_EXPERIMENT) {
                boolean zContains = immutableList.contains(EnumC32496FMo.INFO);
                if (enumC183358jy == EnumC183358jy.INFO_ONLY || enumC183358jy == EnumC183358jy.RATING_ONLY) {
                    z = true;
                    boolean zContains2 = immutableList.contains(EnumC32496FMo.PHOTO);
                    boolean zContains3 = immutableList.contains(EnumC32496FMo.PRODUCT);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("page_id", str);
                    graphQlQueryParamSetA0U.A04("include_infos", Boolean.valueOf(zContains));
                    graphQlQueryParamSetA0U.A04("include_rating", Boolean.valueOf(z));
                    graphQlQueryParamSetA0U.A04("include_photos", Boolean.valueOf(zContains2));
                    graphQlQueryParamSetA0U.A04("include_products", Boolean.valueOf(zContains3));
                    C5LB c5lb = gj0.A06;
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30836Ecn.class, null, "ThreadSettingsCommerceInfoQuery", null, "fbandroid", null, 262800227, 0, 2838760446L, 2838760446L, false, true));
                    c84793wtA0F.A0E = true;
                    c84793wtA0F.A0B(1800L);
                    c84793wtA0F.A0C(1800L);
                    AbstractC93734aB.A1N(c84793wtA0F, 932216603918168L);
                    c5lb.A04(new EWn(4, fbUserSession, c33710FuK, gj0), c1obA02.A03(c84793wtA0F), "thread_setting_commerce_info");
                } else {
                    z = false;
                    if (enumC183358jy == EnumC183358jy.ALL_SIGNALS) {
                    }
                    boolean zContains22 = immutableList.contains(EnumC32496FMo.PHOTO);
                    boolean zContains32 = immutableList.contains(EnumC32496FMo.PRODUCT);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U2.A06("page_id", str);
                    graphQlQueryParamSetA0U2.A04("include_infos", Boolean.valueOf(zContains));
                    graphQlQueryParamSetA0U2.A04("include_rating", Boolean.valueOf(z));
                    graphQlQueryParamSetA0U2.A04("include_photos", Boolean.valueOf(zContains22));
                    graphQlQueryParamSetA0U2.A04("include_products", Boolean.valueOf(zContains32));
                    C5LB c5lb2 = gj0.A06;
                    C1OB c1obA022 = C1O9.A02(fbUserSession);
                    C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(C30836Ecn.class, null, "ThreadSettingsCommerceInfoQuery", null, "fbandroid", null, 262800227, 0, 2838760446L, 2838760446L, false, true));
                    c84793wtA0F2.A0E = true;
                    c84793wtA0F2.A0B(1800L);
                    c84793wtA0F2.A0C(1800L);
                    AbstractC93734aB.A1N(c84793wtA0F2, 932216603918168L);
                    c5lb2.A04(new EWn(4, fbUserSession, c33710FuK, gj0), c1obA022.A03(c84793wtA0F2), "thread_setting_commerce_info");
                }
            }
            if (enumC183358jy != EnumC183358jy.EXCLUDED_FROM_EXPERIMENT) {
                ((MobileConfigUnsafeContext) C1CO.A09(gj0.A01)).Bfl(36317805368325082L);
            }
            if (c183368jz.A04) {
                if (enumC183358jy == EnumC183358jy.RATING_ONLY || enumC183358jy == EnumC183358jy.ALL_SIGNALS) {
                    GraphQlQueryParamSet graphQlQueryParamSetA0U3 = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U3.A06("page_id", str);
                    C5LB c5lb3 = gj0.A06;
                    C1OB c1obA023 = C1O9.A02(fbUserSession);
                    C84793wt c84793wtA0F3 = C18O.A0F(graphQlQueryParamSetA0U3, new C84783ws(C30844Ecv.class, null, "ThreadSettingsCommerceReviewsQuery", null, "fbandroid", null, -218728975, 0, 1820219896L, 1820219896L, false, true));
                    c84793wtA0F3.A0E = true;
                    c84793wtA0F3.A0B(1800L);
                    c84793wtA0F3.A0C(1800L);
                    AbstractC93734aB.A1N(c84793wtA0F3, 932216603918168L);
                    c5lb3.A04(new C30616EWi(c33710FuK, gj0, 6), c1obA023.A03(c84793wtA0F3), "thread_setting_commerce_reviews");
                }
            }
        }
    }
}
