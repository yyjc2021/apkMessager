package p000X;

import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4nH */
/* loaded from: classes4.dex */
public final class C100784nH {
    public final C0M4 A00 = new C271818c(98422);

    @NeverInline
    public C100784nH() {
    }

    public static MarketplaceThreadUserData A00(C100784nH c100784nH, String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        AbstractC38141kx abstractC38141kxA00 = C4n5.A00(c100784nH.A00, str);
        String strA0J = C0FA.A0J(abstractC38141kxA00.A0G("id"), null);
        int iA02 = C0FA.A02(abstractC38141kxA00.A0G("good_ratings"), 0);
        int iA022 = AbstractC93744aC.A02(abstractC38141kxA00, "bad_ratings", 0);
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA00, "are_ratings_private", false);
        boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kxA00, "are_seller_ratings_visible", false);
        float fA01 = C0FA.A01(abstractC38141kxA00.A0G("five_star_ratings_average"), 0.0f);
        int iA023 = AbstractC93744aC.A02(abstractC38141kxA00, "five_star_total_rating_count_by_role", 0);
        long jA08 = AbstractC93754aD.A08(abstractC38141kxA00, "join_time");
        return new MarketplaceThreadUserData(AbstractC93744aC.A0q(abstractC38141kxA00, "commonality", null), AbstractC93744aC.A0q(abstractC38141kxA00, "current_city", null), AbstractC93744aC.A0q(abstractC38141kxA00, "first_name", null), strA0J, fA01, iA022, iA023, iA02, jA08, zA1T, zA1T2);
    }

    public static String A01(MarketplaceThreadUserData marketplaceThreadUserData) {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0r("id", marketplaceThreadUserData.A08);
        c2l6A0v.A0n("good_ratings", marketplaceThreadUserData.A03);
        c2l6A0v.A0n("bad_ratings", marketplaceThreadUserData.A01);
        c2l6A0v.A0s("are_ratings_private", marketplaceThreadUserData.A09);
        c2l6A0v.A0s("are_seller_ratings_visible", marketplaceThreadUserData.A0A);
        c2l6A0v.A0m("five_star_ratings_average", marketplaceThreadUserData.A00);
        c2l6A0v.A0n("five_star_total_rating_count_by_role", marketplaceThreadUserData.A02);
        c2l6A0v.A0o("join_time", marketplaceThreadUserData.A04);
        c2l6A0v.A0r("commonality", marketplaceThreadUserData.A05);
        c2l6A0v.A0r("first_name", marketplaceThreadUserData.A07);
        c2l6A0v.A0r("current_city", marketplaceThreadUserData.A06);
        return c2l6A0v.toString();
    }
}
