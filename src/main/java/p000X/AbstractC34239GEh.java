package p000X;

import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.GEh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34239GEh {
    public static final CompositeThreadThemeInfo A00(B83 b83) {
        if (b83 == null) {
            return InterfaceC56722gQ.A00;
        }
        long jA06 = ECI.A06(b83.A0m());
        ImmutableMap.Builder builderA15 = ECF.A15();
        ThreadThemeInfo threadThemeInfoA01 = A01(b83, jA06);
        String str = threadThemeInfoA01.A0l;
        if (str != null && str.length() != 0) {
            builderA15.put(str, threadThemeInfoA01);
        }
        C4GG c4ggA0l = ECI.A0l(b83, B83.class, -1838707556, 1677614347);
        ThreadThemeInfo threadThemeInfo = null;
        while (c4ggA0l.hasNext()) {
            B83 b832 = (B83) c4ggA0l.next();
            C24750yX.A0F(b832);
            ThreadThemeInfo threadThemeInfoA012 = A01(b832, jA06);
            String str2 = threadThemeInfoA012.A0l;
            if (str2 != null && str2.length() != 0) {
                builderA15.put(str2, threadThemeInfoA012);
            }
            if ("DARK".equals(b832.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(58), -640756259))) {
                threadThemeInfo = threadThemeInfoA012;
            }
        }
        C56742gS c56742gS = new C56742gS();
        c56742gS.A00(threadThemeInfoA01);
        c56742gS.A00 = threadThemeInfo;
        c56742gS.A01(builderA15.build());
        return new CompositeThreadThemeInfo(c56742gS);
    }

    public static final ThreadThemeInfo A01(B83 b83, long j) {
        C58462jc c58462jcA0K;
        String strA0n;
        String strA0n2;
        String strA0n3;
        String strA0n4;
        String strA0n5;
        C24750yX.A0G(b83, 0);
        C56772gW c56772gW = new C56772gW();
        c56772gW.A0S = j;
        String strA0m = b83.A0m();
        if (strA0m != null) {
            long j2 = Long.parseLong(strA0m);
            if (Long.valueOf(j2) != null) {
                c56772gW.A0T = j2;
            }
        }
        String strA0v = b83.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(58), -640756259);
        if (strA0v != null) {
            c56772gW.A05(strA0v);
        }
        String strA0t = b83.A0t(261031878);
        if (strA0t != null) {
            c56772gW.A08 = C0DG.A02(strA0t);
        }
        String strA0t2 = b83.A0t(1746464963);
        if (strA0t2 != null) {
            c56772gW.A0f = strA0t2;
        }
        String strA0j = b83.A0j();
        if (strA0j != null) {
            c56772gW.A0h = strA0j;
        }
        c56772gW.A02(AbstractC33064FjL.A00(AbstractC93764aE.A0R(b83, -1476702881)));
        c56772gW.A0o = b83.getBooleanValue(114863630);
        HT4 ht4A0J = C18N.A0J(b83, C58462jc.class, 2035058847, 1972017379);
        if (ht4A0J != null) {
            HT4 ht4A0Q = ECF.A0Q(ht4A0J, C58462jc.class, 679242286);
            if (ht4A0Q != null && (strA0n5 = ht4A0Q.A0n()) != null) {
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA0n5);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                c56772gW.A0W = uriA04;
            }
            String strA0t3 = ht4A0J.A0t(112202875);
            if (strA0t3 != null) {
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(strA0t3);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
                c56772gW.A0V = uriA042;
            }
        }
        String strA0t4 = b83.A0t(-1156994110);
        if (strA0t4 != null) {
            Uri uriA043 = null;
            try {
                uriA043 = C0C4.A04(strA0t4);
            } catch (SecurityException | UnsupportedOperationException unused3) {
            }
            c56772gW.A0U = uriA043;
        }
        HT4 ht4A0J2 = C18N.A0J(b83, C58462jc.class, -170947670, -751343639);
        if (ht4A0J2 != null) {
            HT4 ht4A0J3 = C18N.A0J(ht4A0J2, C58462jc.class, 109548807, 674602988);
            if (ht4A0J3 != null && (strA0n4 = ht4A0J3.A0n()) != null) {
                Uri uriA044 = null;
                try {
                    uriA044 = C0C4.A04(strA0n4);
                } catch (SecurityException | UnsupportedOperationException unused4) {
                }
                c56772gW.A0Z = uriA044;
            }
            HT4 ht4A0J4 = C18N.A0J(ht4A0J2, C58462jc.class, 102742843, 308612776);
            if (ht4A0J4 != null && (strA0n3 = ht4A0J4.A0n()) != null) {
                Uri uriA045 = null;
                try {
                    uriA045 = C0C4.A04(strA0n3);
                } catch (SecurityException | UnsupportedOperationException unused5) {
                }
                c56772gW.A0X = uriA045;
            }
        }
        HT4 ht4A0J5 = C18N.A0J(b83, C58462jc.class, -1647103377, -953878981);
        if (ht4A0J5 != null && (c58462jcA0K = C18N.A0K(ht4A0J5, 1564247641, 245150719)) != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(c58462jcA0K.A1J(1509822839));
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                Uri uriA046 = null;
                Uri uriA047 = null;
                Uri uriA048 = null;
                String str = "";
                String strA0t5 = ht4A0V.A0t(1448042252);
                if (strA0t5 != null) {
                    try {
                        uriA046 = C0C4.A04(strA0t5);
                    } catch (SecurityException | UnsupportedOperationException unused6) {
                    }
                }
                HT4 ht4A0J6 = C18N.A0J(ht4A0V, C58462jc.class, 909412887, 2032070819);
                if (ht4A0J6 != null && (strA0n2 = ht4A0J6.A0n()) != null) {
                    try {
                        uriA048 = C0C4.A04(strA0n2);
                    } catch (SecurityException | UnsupportedOperationException unused7) {
                    }
                }
                HT4 ht4A0J7 = C18N.A0J(ht4A0V, C58462jc.class, 446109795, -1724166477);
                if (ht4A0J7 != null && (strA0n = ht4A0J7.A0n()) != null) {
                    try {
                        uriA047 = C0C4.A04(strA0n);
                    } catch (SecurityException | UnsupportedOperationException unused8) {
                    }
                }
                String strA0t6 = ht4A0V.A0t(469613232);
                if (strA0t6 != null) {
                    str = strA0t6;
                }
                builder.add((Object) new ThreadThemeReactionAssetInfo(uriA046, uriA047, uriA048, "", str));
            }
            c56772gW.A0e = C1C4.A01(builder);
        }
        String strA0v2 = b83.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerThreadViewMode", -1573218563);
        if (strA0v2 != null) {
            c56772gW.A06(strA0v2);
        }
        String strA0v3 = b83.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(250), 549259248);
        if (strA0v3 != null) {
            c56772gW.A07(strA0v3);
        }
        c56772gW.A01(AbstractC33064FjL.A00(AbstractC93764aE.A0R(b83, -1024402354)));
        String strA0t7 = b83.A0t(-698721467);
        if (strA0t7 != null) {
            c56772gW.A0O = C0DG.A02(strA0t7);
        }
        String strA0t8 = b83.A0t(1855967825);
        if (strA0t8 != null) {
            c56772gW.A00 = C0DG.A02(strA0t8);
        }
        c56772gW.A04(AbstractC33064FjL.A00(AbstractC93764aE.A0R(b83, -764364191)));
        String strA0t9 = b83.A0t(-1491421234);
        if (strA0t9 != null) {
            c56772gW.A0A = C0DG.A02(strA0t9);
        }
        c56772gW.A0B = b83.getIntValue(-1473137103);
        c56772gW.A0C = b83.getIntValue(474710970);
        c56772gW.A0D = b83.getIntValue(1952204934);
        String strA0t10 = b83.A0t(1948351375);
        if (strA0t10 != null) {
            c56772gW.A0E = C0DG.A02(strA0t10);
        }
        String strA0t11 = b83.A0t(-211803448);
        if (strA0t11 != null) {
            c56772gW.A0F = C0DG.A02(strA0t11);
        }
        c56772gW.A0G = b83.getIntValue(-193519317);
        c56772gW.A0H = b83.getIntValue(383822720);
        c56772gW.A0I = b83.getIntValue(1861316684);
        String strA0t12 = b83.A0t(-1898357495);
        if (strA0t12 != null) {
            c56772gW.A0J = C0DG.A02(strA0t12);
        }
        String strA0t13 = b83.A0t(-949652924);
        if (strA0t13 != null) {
            c56772gW.A0Q = C0DG.A02(strA0t13);
        }
        String strA0t14 = b83.A0t(353681360);
        if (strA0t14 != null) {
            c56772gW.A0N = C0DG.A02(strA0t14);
        }
        String strA0t15 = b83.A0t(139382905);
        if (strA0t15 != null) {
            c56772gW.A0P = C0DG.A02(strA0t15);
        }
        String strA0t16 = b83.A0t(1360264934);
        if (strA0t16 != null) {
            c56772gW.A01 = C0DG.A02(strA0t16);
        }
        String strA0t17 = b83.A0t(-342229437);
        if (strA0t17 != null) {
            c56772gW.A04 = C0DG.A02(strA0t17);
        }
        String strA0t18 = b83.A0t(-690851484);
        if (strA0t18 != null) {
            c56772gW.A02 = C0DG.A02(strA0t18);
        }
        c56772gW.A03 = b83.getIntValue(-672567353);
        String strA0t19 = b83.A0t(-991289954);
        if (strA0t19 != null) {
            c56772gW.A05 = C0DG.A02(strA0t19);
        }
        String strA0t20 = b83.A0t(-748520405);
        if (strA0t20 != null) {
            c56772gW.A06 = C0DG.A02(strA0t20);
        }
        String strA0t21 = b83.A0t(-629248623);
        if (strA0t21 != null) {
            c56772gW.A07 = C0DG.A02(strA0t21);
        }
        String strA0t22 = b83.A0t(-325007394);
        if (strA0t22 != null) {
            c56772gW.A0M = C0DG.A02(strA0t22);
        }
        String strA0t23 = b83.A0t(-1156910099);
        if (strA0t23 != null) {
            c56772gW.A09 = C0DG.A02(strA0t23);
        }
        String strA0t24 = b83.A0t(270974786);
        if (strA0t24 != null) {
            c56772gW.A0K = C0DG.A02(strA0t24);
        }
        String strA0t25 = b83.A0t(-69071189);
        if (strA0t25 != null) {
            c56772gW.A0R = C0DG.A02(strA0t25);
        }
        String strA0t26 = b83.A0t(-1056551486);
        if (strA0t26 != null) {
            c56772gW.A0L = C0DG.A02(strA0t26);
        }
        String strA0t27 = b83.A0t(1911354504);
        if (strA0t27 != null) {
            c56772gW.A0l = strA0t27;
        }
        String strA0t28 = b83.A0t(-752665388);
        if (strA0t28 != null) {
            Uri uriA049 = null;
            try {
                uriA049 = C0C4.A04(strA0t28);
            } catch (SecurityException | UnsupportedOperationException unused9) {
            }
            c56772gW.A0Y = uriA049;
        }
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C4GG c4ggA0e2 = C18N.A0e(b83.A0Y(215815355));
        while (c4ggA0e2.hasNext()) {
            Object next = c4ggA0e2.next();
            if (next != null) {
                builder2.add(next);
            }
        }
        c56772gW.A03(builder2.build());
        c56772gW.A0i = b83.A0t(-806216334);
        return new ThreadThemeInfo(c56772gW);
    }
}
