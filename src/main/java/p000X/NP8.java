package p000X;

import android.webkit.CookieManager;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class NP8 {
    public static final NP8 A00 = new NP8();

    public static final String A00(BSl bSl) {
        String str = bSl.A02;
        if (str == null) {
            return null;
        }
        NGo nGo = new NGo();
        String str2 = bSl.A01;
        if (str2 == null) {
            str2 = "meta_headsup_token";
        }
        nGo.A05(str2, str);
        NGo.A00(nGo, ".paypal.com");
        long j = bSl.A00;
        if (j != 0) {
            nGo.A03(j);
        }
        return C24750yX.A03(nGo.A00);
    }

    public static final String A01(String str) {
        if (AbstractC22352AkD.A0y("^http(s)?:\\/\\/(www\\.)?\\w+(\\.\\w+)+$").A08(str)) {
            return String.valueOf(C18O.A0j(".", AbstractC12100Xa.A0u(AbstractC18130li.A0N(str, new String[]{"."}, 0), 2), null));
        }
        return null;
    }

    public static final String A02(String str, String str2) {
        NGo nGo = new NGo();
        C48125MuD c48125MuD = C48125MuD.A05;
        boolean z = c48125MuD != null ? c48125MuD.A03 : false;
        if (str.length() == 0) {
            str = "";
        } else if (z) {
            str = AbstractC10760Rg.A0b(str, str2, ':');
        }
        nGo.A05("meta_test_arm", str);
        NGo.A00(nGo, ".paypal.com");
        return C24750yX.A03(nGo.A00);
    }

    public static final void A03() {
        Set setA07 = AbstractC23750vr.A07(A00(new BSl(0L, null, 0, "")), A00(new BSl(0L, "paypal-shopper-session-id", 0, "")));
        Pattern pattern = AbstractC48728NNx.A01;
        NHI.A02(setA07);
    }

    public static final boolean A04(String str, String str2, String str3) {
        List listA0w;
        if (str3.length() != 0) {
            Pattern pattern = AbstractC48728NNx.A01;
            C49101NgX.A00();
            String cookie = CookieManager.getInstance().getCookie(str);
            if (cookie != null && (listA0w = C18O.A0w(cookie, ";", 0)) != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0w);
                Iterator it = listA0w.iterator();
                while (it.hasNext()) {
                    List listA0w2 = C18O.A0w(AbstractC93744aC.A0r(AnonymousClass001.A0h(it)), InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, 0);
                    AbstractC22356AkH.A1V(AbstractC12100Xa.A0V(listA0w2), AbstractC12100Xa.A0X(listA0w2), arrayListA1R);
                }
                Iterator it2 = arrayListA1R.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (C24750yX.areEqual(((C03R) next).first, str2)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final String A05(String str, String str2) {
        C24750yX.A0I(str, str2);
        NGo nGo = new NGo();
        nGo.A05("login_email", str2);
        nGo.A04(AbstractC10760Rg.A0N(A01(str), '.'));
        nGo.A01();
        nGo.A02();
        return C24750yX.A03(nGo.A00);
    }

    public final String A06(String str, String str2, Set set) {
        AbstractC93764aE.A13(str, str2, set);
        String str3 = set.contains(str) ? "TzMt8KFk-UazWNRdEnFygT0Iy2u" : "-xy4jNvugy4apqcgwCA99ToihJO";
        NGo nGo = new NGo();
        nGo.A05(str3, str2);
        nGo.A04(AbstractC10760Rg.A0N(A01(str), '.'));
        nGo.A01();
        nGo.A02();
        return C24750yX.A03(nGo.A00);
    }
}
