package p000X;

import android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.JlF */
/* loaded from: classes8.dex */
public final class C41656JlF {
    public Map A00;

    public static C41656JlF A00(C41656JlF c41656JlF, InterfaceC09780Mr interfaceC09780Mr) {
        Map map = c41656JlF.A00;
        Integer numValueOf = Integer.valueOf(interfaceC09780Mr.BLs());
        C24750yX.A0G(map, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(numValueOf);
        Map mapA09 = C05A.A09(linkedHashMap);
        C41656JlF c41656JlF2 = new C41656JlF();
        c41656JlF2.A00 = mapA09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41656JlF2;
    }

    public static final String A01(InterfaceC09780Mr interfaceC09780Mr) {
        String str;
        StringBuilder sbA0k;
        boolean zAreEqual = C24750yX.areEqual(interfaceC09780Mr.AZB("is_warion"), "true");
        String strAZB = interfaceC09780Mr.AZB("player_origin");
        String strAZB2 = interfaceC09780Mr.AZB("player_suborigin");
        if (zAreEqual) {
            sbA0k = AnonymousClass001.A0k();
            str = "Warion ";
        } else {
            if (C24750yX.areEqual(strAZB, "video_home") && C24750yX.areEqual(strAZB2, "feed")) {
                return "Watch Feed";
            }
            str = "Watch ";
            if (strAZB2 != null && strAZB2.startsWith("topic")) {
                sbA0k = AnonymousClass001.A0n("Watch ");
                return AnonymousClass001.A0e(strAZB2, sbA0k);
            }
            sbA0k = AnonymousClass001.A0k();
        }
        sbA0k.append(str);
        sbA0k.append(strAZB);
        sbA0k.append(':');
        return AnonymousClass001.A0e(strAZB2, sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C41656JlF A02(InterfaceC09780Mr interfaceC09780Mr, boolean z) {
        StringBuilder sbA0k;
        String strAZB;
        String strA0l;
        StringBuilder sbA0k2;
        String string;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(interfaceC09780Mr.BLs());
        J7O j7o = new J7O();
        j7o.A00 = interfaceC09780Mr;
        j7o.A03 = z;
        switch (interfaceC09780Mr.getMarkerId()) {
            case 1900577:
                String strAZB2 = interfaceC09780Mr.AZB(AbstractC22351AkC.A00(149));
                if (strAZB2 == null) {
                    strA0l = "Watch Feed TTRC";
                    break;
                } else {
                    int iHashCode = strAZB2.hashCode();
                    if (iHashCode != -1795279315) {
                        if (iHashCode == 93085214 && strAZB2.equals("arltw")) {
                            strA0l = "Watch Feed ARLTW TTRC";
                            break;
                        }
                    } else if (strAZB2.equals("arltw_related_videos")) {
                        strA0l = "Warion Chaining TTRC";
                        break;
                    }
                }
                break;
            case 10223620:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(A01(interfaceC09780Mr));
                strAZB = " Tail Load";
                strA0l = AnonymousClass001.A0e(strAZB, sbA0k);
                break;
            case 10223627:
                String strAZB3 = interfaceC09780Mr.AZB("topic");
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Watch Topic ");
                sbA0k.append(strAZB3);
                strAZB = " TTRC";
                strA0l = AnonymousClass001.A0e(strAZB, sbA0k);
                break;
            case 10223633:
                strA0l = "Warion Transition";
                break;
            case 10223634:
                strA0l = AbstractC10760Rg.A0l(A01(interfaceC09780Mr), " Head Load (", interfaceC09780Mr.AZB("fetch_reason"), ')');
                break;
            case 10236297:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("UDD Initial Load ");
                strAZB = interfaceC09780Mr.AZB("navigation_module");
                strA0l = AnonymousClass001.A0e(strAZB, sbA0k);
                break;
            case R.raw.fallback_categories:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(A01(interfaceC09780Mr));
                strAZB = " Spinner";
                strA0l = AnonymousClass001.A0e(strAZB, sbA0k);
                break;
            default:
                strA0l = AbstractC105524xO.A00(interfaceC09780Mr.getMarkerId());
                break;
        }
        j7o.A02 = strA0l;
        if (j7o.A00()) {
            InterfaceC09780Mr interfaceC09780Mr2 = j7o.A00;
            String str = null;
            long jB10 = interfaceC09780Mr2.B10();
            C06R c06rB6V = interfaceC09780Mr2.B6V();
            if (c06rB6V != null) {
                for (int i = 0; i < c06rB6V.A01; i++) {
                    jB10 = TimeUnit.NANOSECONDS.toMillis(c06rB6V.A03[i]);
                    str = c06rB6V.A06[i];
                    C24750yX.A0G(str, 3);
                }
                if (str != null) {
                    sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Last point: ");
                    sbA0k2.append(str);
                    sbA0k2.append(' ');
                    sbA0k2.append(AbstractC47133Mct.A00(jB10));
                    string = sbA0k2.toString();
                }
            }
            string = null;
        } else if (j7o.A03) {
            string = "Dropped";
        } else {
            InterfaceC09780Mr interfaceC09780Mr3 = j7o.A00;
            if (interfaceC09780Mr3.getMarkerId() == 10223634) {
                interfaceC09780Mr3.AZB("fetch_reason");
            }
            sbA0k2 = AnonymousClass001.A0k();
            int iAkm = interfaceC09780Mr3.Akm();
            sbA0k2.append(iAkm <= 500 ? "Fluid" : iAkm <= 1000 ? "Responsive" : iAkm <= 2000 ? "Contingent" : iAkm <= 3000 ? "Slow" : "Outlier");
            sbA0k2.append(" (");
            sbA0k2.append(AbstractC065906w.A00(interfaceC09780Mr3.AXC()));
            sbA0k2.append(')');
            string = sbA0k2.toString();
        }
        j7o.A01 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Map mapA0B = C05A.A0B(map, C18N.A17(numValueOf, j7o));
        C41656JlF c41656JlF = new C41656JlF();
        c41656JlF.A00 = mapA0B;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41656JlF;
    }
}
