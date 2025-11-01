package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;

/* renamed from: X.4cC */
/* loaded from: classes4.dex */
public final class C94784cC {
    public String A01 = "not_preloaded";
    public Integer A00 = C0RG.A00;
    public final C273418w A06 = C273518x.A00(16494);
    public final C273418w A02 = C273518x.A00(65725);
    public final C273418w A05 = C273518x.A00(16792);
    public final C273418w A04 = C273518x.A00(66918);
    public final C273418w A03 = C273318u.A00(67343);
    public final C273418w A07 = C273518x.A00(67346);

    public static final C4DQ A00(C94784cC c94784cC) {
        return (C4DQ) c94784cC.A07.A00.get();
    }

    public static final QuickPerformanceLogger A01(C94784cC c94784cC) {
        return (QuickPerformanceLogger) c94784cC.A06.A00.get();
    }

    public final void A02(FbUserSession fbUserSession, Integer num, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A03.A00;
        c0m4.get();
        String strA00 = AbstractC181188fn.A00(num);
        int iIntValue = num.intValue();
        Map map = iIntValue != 0 ? iIntValue != 1 ? C5KG.A02 : C5KG.A00 : C5KG.A01;
        C24750yX.A0G(map, 2);
        String strA0Z = AbstractC10760Rg.A0Z(AbstractC181198fo.A00(strA00, map, i), "_end");
        if (strA0Z != null) {
            A04(fbUserSession, strA0Z, i);
        }
        c0m4.get();
        int iIntValue2 = num.intValue();
        AbstractC181198fo.A01(i, iIntValue2 != 0 ? iIntValue2 != 1 ? C5KG.A02 : C5KG.A00 : C5KG.A01);
    }

    public final void A03(FbUserSession fbUserSession, Integer num, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(this.A03);
        String strA00 = AbstractC181188fn.A00(num);
        int iIntValue = num.intValue();
        Map map = iIntValue != 0 ? iIntValue != 1 ? C5KG.A02 : C5KG.A00 : C5KG.A01;
        C24750yX.A0G(map, 2);
        String strA0Z = AbstractC10760Rg.A0Z(AbstractC181198fo.A00(strA00, map, i), "_start");
        if (strA0Z != null) {
            A04(fbUserSession, strA0Z, i);
        }
    }

    public final void A04(FbUserSession fbUserSession, String str, int i) {
        C24750yX.A0G(fbUserSession, 0);
        A01(this).markerPoint(5505032, i, str);
        C4D5 c4d5A00 = C4DQ.A00(A00(this), i);
        if (c4d5A00 != null) {
            c4d5A00.markerPoint(str);
        }
    }

    public final void A05(Integer num) {
        char c;
        char c2;
        C24750yX.A0G(num, 0);
        Integer num2 = this.A00;
        if (num2 != num) {
            switch (num2.intValue()) {
                case 0:
                    c = 0;
                    break;
                case 1:
                case 2:
                    c = 1;
                    break;
                default:
                    c = 2;
                    break;
            }
            switch (num.intValue()) {
                case 0:
                    c2 = 0;
                    break;
                case 1:
                case 2:
                    c2 = 1;
                    break;
                default:
                    this.A00 = num;
            }
            if (c > c2) {
                return;
            }
            this.A00 = num;
        }
    }
}
