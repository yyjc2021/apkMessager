package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.539 */
/* loaded from: classes4.dex */
public final class AnonymousClass539 {
    public final C0M4 A02 = new C271818c(16691);
    public final C0M4 A01 = new C271818c(49602);
    public final C0M4 A03 = new C271818c(98397);
    public final C0M4 A04 = new C271918d(65997);
    public final C0M4 A00 = new C271818c(65663);

    public static boolean A00(AnonymousClass539 anonymousClass539) {
        C0M4 c0m4 = anonymousClass539.A02;
        return AbstractC93734aB.A0t(c0m4).A05(C18M.A00(1328)) || AbstractC93734aB.A0t(c0m4).A05(C18M.A00(1329)) || AbstractC93734aB.A0t(c0m4).A05(C18M.A00(2260));
    }

    public TG0 A01() throws JSONException {
        ImmutableList immutableListA00 = TIL.A00(C18N.A0Q(((C36881iW) this.A04.get()).A01).BGI(C18N.A0S(C36881iW.A01(C36881iW.A02()), C18M.A00(2257)), ""));
        if (immutableListA00.isEmpty()) {
            return null;
        }
        return (TG0) C18N.A0p(immutableListA00);
    }

    public String A02(FbUserSession fbUserSession) {
        ZeroCmsUtil zeroCmsUtil;
        String str;
        int i;
        if (AbstractC93734aB.A0t(this.A02).A05("zero_state")) {
            zeroCmsUtil = (ZeroCmsUtil) this.A01.get();
            str = "jumpstart_banner_control";
            i = 2132024546;
        } else {
            C0M4 c0m4 = this.A03;
            Preconditions.checkNotNull(c0m4);
            boolean zA0S = AbstractC93734aB.A0S(c0m4).A0S();
            zeroCmsUtil = (ZeroCmsUtil) this.A01.get();
            if (zA0S) {
                str = "all_free_data_banner";
                i = 2132018554;
            } else {
                str = "flex_banner_free_mode_title_short";
                i = 2132022792;
            }
        }
        return zeroCmsUtil.A03(fbUserSession, str, i);
    }

    public String A03(FbUserSession fbUserSession) {
        String str;
        int i;
        boolean zA08 = A08();
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) this.A01.get();
        if (zA08) {
            str = "banner_upgrade_mobile_plan";
            i = 2132019085;
        } else {
            str = "banner_carrier_page_buy_data";
            i = 2132019083;
        }
        return zeroCmsUtil.A03(fbUserSession, str, i);
    }

    public Map A04() {
        Map map;
        String strBGI = C18N.A0Q(this.A00).BGI(C18N.A0T(C18O.A0N().A05), "");
        if (strBGI.equals("")) {
            map = null;
        } else {
            try {
                map = (Map) C37991kY.A00().A0N(new C39302Iln(this), strBGI);
            } catch (IOException e) {
                C18960nH.A0H("BannerUtils", "Error deserializing banner notifications content map", e);
            }
        }
        return map == null ? AnonymousClass001.A0w() : map;
    }

    public boolean A05() {
        return AbstractC93734aB.A0t(this.A02).A05("product_autoflex") && C18N.A1X(C1CO.A08(), 36310632782169048L);
    }

    public boolean A06() {
        AbstractC93764aE.A0i();
        return AbstractC93734aB.A0t(this.A02).A05("product_flex") && C18N.A1X(C1CO.A08(), 36310632782103511L);
    }

    public boolean A07() {
        AbstractC93764aE.A0i();
        C0M4 c0m4 = this.A02;
        return (AbstractC93734aB.A0t(c0m4).A05(C18M.A00(2130)) || AbstractC93734aB.A0t(c0m4).A05(C18M.A00(2131))) && C18N.A1X(C1CO.A08(), 36310632782234585L);
    }

    public boolean A08() {
        return C18N.A1X(C1CO.A08(), 36321683723798521L) || AbstractC93734aB.A0t(this.A02).A05(C18M.A00(539)) || C18N.A1X(C1CO.A08(), 36321889882229160L);
    }

    public boolean A09() {
        return AbstractC93734aB.A0t(this.A02).A05(C18M.A00(74));
    }
}
