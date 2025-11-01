package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabbwpextension.IABBwPContext;
import com.facebook.iabbwpextension.IABBwPExtension;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.NLt */
/* loaded from: classes9.dex */
public final class C48706NLt {
    public static int A07;
    public static C48706NLt A08;
    public static String A09;
    public C48008Mrz A00;
    public MW9 A01;
    public BTN A02;
    public C46118Lqn A03;
    public String A04;
    public String A05;
    public boolean A06;

    public static final C48706NLt A00(Intent intent) {
        C24750yX.A0G(intent, 0);
        C48706NLt c48706NLtA01 = A08;
        if (c48706NLtA01 == null) {
            c48706NLtA01 = A01(intent);
        }
        if (A07 != intent.hashCode() && A08 != null) {
            c48706NLtA01 = A01(intent);
        }
        if (!C24750yX.areEqual(A08, c48706NLtA01)) {
            A08 = c48706NLtA01;
        }
        return c48706NLtA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C48706NLt A01(Intent intent) {
        boolean z;
        NDP ndp;
        boolean zContains;
        IABBwPExtension iABBwPExtension;
        Integer num;
        String strA02;
        String strA022;
        C48710NLy c48710NLy = NBY.A01;
        C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0V("Initializing new instance! hashCode ", intent.hashCode()));
        A07 = intent.hashCode();
        C48706NLt c48706NLt = new C48706NLt();
        MW9 mw9 = new MW9();
        if (!intent.getBooleanExtra("IS_BWP_1P_ENABLED", false)) {
            z = intent.getBooleanExtra("IS_BWP_3P_ENABLED", false);
        }
        mw9.A0B = z;
        String stringExtra = intent.getStringExtra("BWP_API_KEY_COOKIE_NAME");
        if (stringExtra == null) {
            stringExtra = C18M.A00(2246);
        }
        mw9.A02 = stringExtra;
        mw9.A00 = intent.getLongExtra("BWP_API_KEY_TTL", 0L);
        String stringExtra2 = intent.getStringExtra("BWP_ACCESS_TOKEN_COOKIE_NAME");
        if (stringExtra2 == null) {
            stringExtra2 = C18M.A00(2247);
        }
        mw9.A01 = stringExtra2;
        String stringExtra3 = intent.getStringExtra("BWP_1P_COOKIE_DOMAIN");
        if (stringExtra3 == null) {
            stringExtra3 = ".shop-external.amazon";
        }
        mw9.A03 = stringExtra3;
        String stringExtra4 = intent.getStringExtra("BWP_3P_COOKIE_DOMAIN");
        if (stringExtra4 == null) {
            stringExtra4 = "order.buywithprime.amazon.com";
        }
        mw9.A04 = stringExtra4;
        mw9.A0D = intent.getBooleanExtra("BWP_IS_MIGRATION_TO_BWI_ENABLED", false);
        mw9.A0C = intent.getBooleanExtra("BWP_IS_DOMAIN_MIGRATION_ENABLED", false);
        mw9.A0E = intent.getBooleanExtra("IS_STICKY_UTM_PARAMETERS_IMPROVEMENTS_ENABLED", false);
        String stringExtra5 = intent.getStringExtra("BWP_1P_ALLOWED_DOMAINS");
        if (stringExtra5 == null) {
            stringExtra5 = C18M.A00(2121);
        }
        mw9.A07 = AbstractC12100Xa.A0h(C18O.A0w(AbstractC22352AkD.A0y("\\s+").A01(stringExtra5, ""), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
        String stringExtra6 = intent.getStringExtra("BWP_3P_ALLOWED_DOMAINS");
        if (stringExtra6 == null) {
            stringExtra6 = C18M.A00(1060);
        }
        mw9.A08 = AbstractC12100Xa.A0h(C18O.A0w(AbstractC22352AkD.A0y("\\s+").A01(stringExtra6, ""), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
        String stringExtra7 = intent.getStringExtra("BWP_1P_EXTERNAL_LINK_OPEN_ALLOWED_DOMAINS");
        if (stringExtra7 == null) {
            stringExtra7 = "amazon.com";
        }
        mw9.A09 = AbstractC12100Xa.A0h(C18O.A0w(AbstractC22352AkD.A0y("\\s+").A01(stringExtra7, ""), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
        String stringExtra8 = intent.getStringExtra("BWP_3P_EXTERNAL_LINK_OPEN_ALLOWED_DOMAINS");
        if (stringExtra8 == null) {
            stringExtra8 = "amazon.com";
        }
        mw9.A0A = AbstractC12100Xa.A0h(C18O.A0w(AbstractC22352AkD.A0y("\\s+").A01(stringExtra8, ""), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
        String stringExtra9 = intent.getStringExtra("BWP_1P_SUBTITLE_URL");
        if (stringExtra9 == null) {
            stringExtra9 = C18M.A00(2239);
        }
        mw9.A05 = stringExtra9;
        String stringExtra10 = intent.getStringExtra("BWP_3P_SUBTITLE_URL");
        if (stringExtra10 == null) {
            stringExtra10 = "order.buywithprime.amazon.com";
        }
        mw9.A06 = stringExtra10;
        intent.getStringExtra("BWP_REQUEST_HEADER_IP_ADDRESS");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48706NLt.A01 = mw9;
        c48706NLt.A00 = new C48008Mrz();
        C46118Lqn c46118Lqn = new C46118Lqn(C0RG.A00, (String) null, (String) null, (String) null, (String) null);
        c48706NLt.A03 = c46118Lqn;
        c48706NLt.A05 = mw9.A05;
        Object obj = c46118Lqn.A00;
        Integer num2 = C0RG.A01;
        c48706NLt.A04 = obj == num2 ? mw9.A03 : mw9.A04;
        c48706NLt.A02 = new BTN();
        IabCommonTrait iabCommonTrait = (IabCommonTrait) intent.getParcelableExtra("EXTRA_IAB_CONTEXT");
        IABAdsContext iABAdsContext = (iabCommonTrait == null || !(iabCommonTrait instanceof IABAdsContext)) ? null : (IABAdsContext) iabCommonTrait;
        IABBwPContext iABBwPContext = (IABBwPContext) intent.getParcelableExtra("EXTRA_POST_CLICK_CONTEXT");
        if (!c48706NLt.A01.A0E) {
            if (iABAdsContext != null) {
                HashSet hashSetA0y = C18N.A0y(iABAdsContext.A0Q);
                ndp = new NDP(intent.getData());
                zContains = hashSetA0y.contains(MJC.A0J);
            }
            if (iABBwPContext != null) {
                MW9 mw92 = c48706NLt.A01;
                if (!mw92.A0D && mw92.A0B) {
                    if (iABAdsContext != null) {
                        iABBwPExtension = iABAdsContext.A0C;
                    } else {
                        if (iABBwPContext != null) {
                            c48706NLt.A06 = true;
                            iABBwPExtension = iABBwPContext.A00;
                        }
                        c48710NLy.A04("BwPContext", "Null BwP Extension!", new Object[0]);
                    }
                    if (iABBwPExtension != null) {
                        C48008Mrz c48008Mrz = c48706NLt.A00;
                        long j = iABBwPExtension.A00;
                        long longExtra = intent.getLongExtra("BWP_CACHED_ACCESS_TOKEN_TTL", 0L);
                        if (longExtra > j) {
                            String stringExtra11 = intent.getStringExtra("BWP_CACHED_ACCESS_TOKEN_VALUE");
                            if (stringExtra11 == null) {
                                stringExtra11 = "";
                            }
                            c48008Mrz.A02 = stringExtra11;
                            c48008Mrz.A00 = longExtra;
                            num = C0RG.A0C;
                        } else {
                            c48008Mrz.A02 = iABBwPExtension.A02;
                            c48008Mrz.A00 = j;
                            num = C0RG.A0N;
                        }
                        c48008Mrz.A01 = num;
                        C46118Lqn c46118Lqn2 = new C46118Lqn(iABBwPExtension);
                        c48706NLt.A03 = c46118Lqn2;
                        c48706NLt.A05 = c46118Lqn2.A00 == num2 ? mw92.A05 : mw92.A06;
                        if (mw92.A0C && (strA022 = A02(c46118Lqn2.A03)) != null) {
                            c48706NLt.A05 = strA022;
                        }
                        C46118Lqn c46118Lqn3 = c48706NLt.A03;
                        String str = c46118Lqn3.A03;
                        boolean zA1W = C18O.A1W(c46118Lqn3.A00, num2);
                        MW9 mw93 = c48706NLt.A01;
                        String strA0N = zA1W ? mw93.A03 : mw93.A04;
                        if (mw93.A0C && (strA02 = A02(str)) != null && strA02.length() != 0) {
                            strA0N = AbstractC10760Rg.A0N(strA02, '.');
                        }
                        c48706NLt.A04 = strA0N;
                        C48710NLy.A01(c48710NLy, AnonymousClass001.A0Z(iABBwPExtension, "Recharged with ", AnonymousClass001.A0k()));
                    } else {
                        c48710NLy.A04("BwPContext", "Null BwP Extension!", new Object[0]);
                    }
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c48706NLt;
        }
        ndp = new NDP(intent.getData());
        zContains = true;
        c48706NLt.A02 = new BTN(0, ndp, zContains);
        if (iABAdsContext == null) {
            if (iABBwPContext != null) {
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48706NLt;
    }

    public static final String A02(String str) {
        String authority;
        String strA00 = AbstractC47020Man.A00(str);
        if (strA00.length() != 0) {
            Uri uriA01 = NQ1.A01(strA00);
            if (uriA01 == null || (authority = uriA01.getAuthority()) == null) {
                authority = "";
            }
            if (authority.length() != 0) {
                return authority;
            }
            NBY.A01.A04("BwPContext", "Invalid authority", new Object[0]);
        }
        return null;
    }

    public final boolean A03() {
        return this.A03.A00 == C0RG.A0C;
    }

    public final boolean A04() {
        if (this.A01.A0B) {
            return this.A03.A00 == C0RG.A01 || A03();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A05(String str) {
        HashSet hashSet;
        Iterator it;
        String strA02 = A02(str);
        if (strA02 == null) {
            return false;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int iA01 = AnonymousClass001.A01(this.A03.A00);
        if (iA01 != 1) {
            if (iA01 == 2) {
                hashSet = this.A01.A08;
            }
            it = hashSetA0x.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (AbstractC18130li.A0V(strA02, strA0h, false)) {
                    C48710NLy.A01(NBY.A01, AbstractC10760Rg.A0Z("Matched allowed domain ", strA0h));
                    return true;
                }
            }
            return false;
        }
        hashSet = this.A01.A07;
        hashSetA0x = C18N.A0y(hashSet);
        it = hashSetA0x.iterator();
        while (it.hasNext()) {
        }
        return false;
    }
}
