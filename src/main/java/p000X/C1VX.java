package p000X;

import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.StartupMarkerComplete;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1VX */
/* loaded from: classes2.dex */
public final class C1VX extends AbstractC63192tU {
    public Integer A00;
    public Integer A01;
    public Short A02;
    public String A03;
    public String A04;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "lukewarm_start";
            case 2:
                return "warm_start";
            default:
                return "cold_start";
        }
    }

    @NeverInline
    public static void A01(C1VX c1vx, Integer num, short s) {
        c1vx.A04(num);
        c1vx.A02 = Short.valueOf(s);
    }

    public StartupMarkerComplete A02() throws ClassNotFoundException {
        int i;
        String str;
        StringBuilder sbA0k;
        String str2;
        Short sh;
        Integer num = this.A01;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            if (this.A00 == num2 && (sh = this.A02) != null && sh.shortValue() != 216 && !C24750yX.areEqual(this.A04, "threadlist")) {
                ClassMarkerLoader.loadColdStartTTRCRunMarker();
            }
            Integer num3 = this.A00;
            String strA0m = AbstractC10760Rg.A0m(num3 != null ? A00(num3) : null, this.A04, "/ttrc/complete", '/');
            i = 0;
            C24750yX.A0G(strA0m, 0);
            super.A00 = strA0m;
            Short sh2 = this.A02;
            if (sh2 != null) {
                short sShortValue = sh2.shortValue();
                Integer num4 = this.A00;
                String strA0m2 = AbstractC10760Rg.A0m(num4 != null ? A00(num4) : null, this.A04, "/ttrc/status", '/');
                String strA00 = AbstractC065906w.A00(sShortValue);
                C24750yX.A0G(strA0m2, 0);
                super.A04.put(strA0m2, strA00);
            }
            str = this.A03;
            if (str != null) {
                sbA0k = new StringBuilder();
                Integer num5 = this.A00;
                sbA0k.append(num5 != null ? A00(num5) : null);
                sbA0k.append('/');
                sbA0k.append(this.A04);
                str2 = "/ttrc/reason";
                sbA0k.append(str2);
                String string = sbA0k.toString();
                C24750yX.A0G(string, i);
                super.A04.put(string, str);
            }
        } else {
            Integer num6 = this.A00;
            String strA0Z = AbstractC10760Rg.A0Z(num6 != null ? A00(num6) : null, "/tti/complete");
            i = 0;
            C24750yX.A0G(strA0Z, 0);
            super.A00 = strA0Z;
            String str3 = this.A04;
            if (str3 != null) {
                Integer num7 = this.A00;
                String strA0Z2 = AbstractC10760Rg.A0Z(num7 != null ? A00(num7) : null, "/tti/destination");
                C24750yX.A0G(strA0Z2, 0);
                super.A04.put(strA0Z2, str3);
            }
            Short sh3 = this.A02;
            if (sh3 != null) {
                short sShortValue2 = sh3.shortValue();
                Integer num8 = this.A00;
                String strA0Z3 = AbstractC10760Rg.A0Z(num8 != null ? A00(num8) : null, "/tti/status");
                String strA002 = AbstractC065906w.A00(sShortValue2);
                C24750yX.A0G(strA0Z3, 0);
                super.A04.put(strA0Z3, strA002);
            }
            str = this.A03;
            if (str != null) {
                sbA0k = AnonymousClass001.A0k();
                Integer num9 = this.A00;
                sbA0k.append(num9 != null ? A00(num9) : null);
                str2 = "/tti/reason";
                sbA0k.append(str2);
                String string2 = sbA0k.toString();
                C24750yX.A0G(string2, i);
                super.A04.put(string2, str);
            }
        }
        return new StartupMarkerComplete(this);
    }

    public final void A03(Integer num) {
        String str;
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
                str = "threadlist";
                break;
            case 1:
                str = "inbox";
                break;
            default:
                str = "threadview";
                break;
        }
        this.A04 = str;
    }

    public final void A04(Integer num) {
        C24750yX.A0G(num, 0);
        this.A01 = num;
    }
}
