package p000X;

import android.os.Bundle;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class NGS {
    public static NGS A04;
    public static final C47076Mbu A05 = new C47076Mbu();
    public long A00;
    public NOT A01;
    public OY0 A02;
    public Function0 A03;

    public static final void A00(C46099LqA c46099LqA, NGS ngs, String str, String str2, boolean z) {
        Bundle bundleA0G = C18N.A0G();
        HashMap mapA15 = ECI.A15("tab_id", c46099LqA.A09);
        if (z) {
            mapA15.put("tabs_dwell_time", String.valueOf(ngs.A00 > 0 ? AnonymousClass001.A07(ngs.A03.invoke()) - ngs.A00 : 0L));
        }
        String str3 = c46099LqA.A06;
        if (str3 != null) {
            mapA15.put("ad_id", str3);
        }
        Integer num = c46099LqA.A04;
        if (num != null) {
            mapA15.put("ads_tab_count", num.toString());
        }
        MKD mkd = c46099LqA.A01;
        if (mkd != null) {
            mapA15.put("tabs_interface", mkd.toString());
        }
        Integer num2 = c46099LqA.A05;
        if (num2 != null) {
            mapA15.put("tabs_metadata_count", num2.toString());
        }
        String str4 = c46099LqA.A08;
        if (str4 != null) {
            mapA15.put("tabs_metadata_label", str4);
        }
        FKJ fkj = c46099LqA.A03;
        if (fkj != null) {
            mapA15.put("tabs_metadata_type", fkj.toString());
        }
        MFW mfw = c46099LqA.A02;
        if (mfw != null) {
            mapA15.put("tabs_initial_filter_type", mfw.toString());
        }
        C03R c03rA17 = C18N.A17("action", str);
        C03R c03rA172 = C18N.A17("iaw_session_id", c46099LqA.A07);
        C03R c03rA173 = C18N.A17("tab_count", String.valueOf(c46099LqA.A00));
        C5I5 c5i5 = C5I4.A03;
        C5IV c5iv = C5IV.A01;
        ngs.A01.A06(bundleA0G, ZonePolicy.A03, str2, C05A.A03(AbstractC44812L6r.A1a("tabs_extra_data", c5i5.A01(mapA15, new C55431Rhl(c5iv, c5iv)), c03rA17, c03rA172, c03rA173)));
    }

    public final void A01(int i, String str) {
        C24750yX.A0G(str, 1);
        A00(new C46099LqA(null, null, null, null, null, "", str, null, null, i), this, "ACTION_TABS_GRID_ALL_TABS_SEEN", "CALL_EXTENSION_BROWSER_TABS_GRID_ALL_TABS_SEEN", true);
    }

    public final void A02(int i, String str) {
        C24750yX.A0G(str, 1);
        A00(new C46099LqA(null, null, null, null, null, "", str, null, null, i), this, "ACTION_TABS_GRID_SHOPPING_TABS_SEEN", "CALL_EXTENSION_BROWSER_TABS_GRID_SHOPPING_TABS_SEEN", true);
    }

    public final void A03(String str, String str2, int i, String str3, String str4) {
        C24750yX.A0G(str2, 2);
        String[] strArr = {"IABTabs.recentTabs.select", "IABTabs.recentTabs_end"};
        int i2 = 0;
        do {
            AbstractC48721NNh.A00(this.A02, strArr[i2]);
            i2++;
        } while (i2 < 2);
        A00(new C46099LqA(MKD.TABS_GRID, null, null, null, null, str, str2, str3, str4, i), this, "ACTION_CLICK_TAB", "CALL_EXTENSION_BROWSER_TAB_CLICK", true);
        A00(new C46099LqA(null, null, null, null, null, str, str2, null, null, i), this, "ACTION_CLOSE_TAB_SWITCHER", "CALL_EXTENSION_BROWSER_TABS_CLOSE", true);
    }
}
