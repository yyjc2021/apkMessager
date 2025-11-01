package p000X;

import android.graphics.RectF;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.QoJ */
/* loaded from: classes10.dex */
public final class C54085QoJ {
    public static final C54085QoJ A00 = new C54085QoJ();

    public static final C52891PvD A00(PfR pfR, C54044Qmv c54044Qmv) {
        List listA0F = c54044Qmv.A0F(pfR, 0);
        if (listA0F == null || listA0F.isEmpty()) {
            return null;
        }
        return (C52891PvD) listA0F.get(0);
    }

    public static final HashMap A01(InterfaceC55736Rnb interfaceC55736Rnb, EnumC52195Pfc enumC52195Pfc, String str) {
        String strAWw;
        C24750yX.A0G(str, 1);
        HashMap mapA0w = AnonymousClass001.A0w();
        if (interfaceC55736Rnb != null && (strAWw = interfaceC55736Rnb.AWw()) != null && strAWw.length() != 0) {
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.put("Authorization", AbstractC10760Rg.A0Z("OAuth ", interfaceC55736Rnb.AWw()));
            mapA0w.putAll(mapA0w2);
        }
        mapA0w.put(enumC52195Pfc == EnumC52195Pfc.A05 ? "X_FB_PHOTO_WATERFALL_ID" : C18M.A00(313), str);
        return mapA0w;
    }

    private final boolean A02(PfR pfR, C54044Qmv c54044Qmv) {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E == null) {
            return false;
        }
        Iterator itA11 = AnonymousClass001.A11(mapA0E);
        while (itA11.hasNext()) {
            Iterator itA00 = C53778Qax.A00((C53778Qax) C18N.A0o(itA11));
            while (itA00.hasNext()) {
                if (A08(AbstractC50863Ofy.A0W(itA00))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A03(PfR pfR, C54044Qmv c54044Qmv) {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E != null && mapA0E.size() > 1) {
            return true;
        }
        List listA0F = c54044Qmv.A0F(pfR, 0);
        return listA0F != null && listA0F.size() > 1;
    }

    public static final boolean A04(C54044Qmv c54044Qmv) {
        C54085QoJ c54085QoJ = A00;
        PfR pfR = PfR.A05;
        if (!AbstractC54082QoB.A0A(pfR, c54044Qmv) && !c54044Qmv.A0I(pfR)) {
            PfR pfR2 = PfR.A02;
            if (!AbstractC54082QoB.A0A(pfR2, c54044Qmv) && !c54044Qmv.A0I(pfR2) && !A03(pfR, c54044Qmv) && !A03(pfR2, c54044Qmv)) {
                C52891PvD c52891PvDA00 = A00(pfR, c54044Qmv);
                C52891PvD c52891PvDA002 = A00(pfR2, c54044Qmv);
                if ((c52891PvDA00 != null && c54085QoJ.A08(c52891PvDA00)) || (c52891PvDA002 != null && c54085QoJ.A08(c52891PvDA002))) {
                    return false;
                }
                if (c52891PvDA00 == null || c52891PvDA002 == null || c52891PvDA00.equals(c52891PvDA002)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A05(C54044Qmv c54044Qmv, QQI qqi) {
        C54044Qmv c54044Qmv2;
        InterfaceC56077RvR interfaceC56077RvR = qqi.A0R;
        if (c54044Qmv == null || interfaceC56077RvR == null) {
            C54085QoJ c54085QoJ = A00;
            C52401Pmh c52401Pmh = qqi.A0X;
            if (c52401Pmh == null || (c54044Qmv2 = c52401Pmh.A00) == null) {
                if (qqi.A00()) {
                    InterfaceC55878RrX interfaceC55878RrX = qqi.A0b;
                    if ((interfaceC55878RrX == null || interfaceC55878RrX.ADj()) && qqi.A07 <= 0 && !A09(qqi)) {
                        return true;
                    }
                } else if (c52401Pmh != null) {
                    C54044Qmv c54044Qmv3 = c52401Pmh.A00;
                    if (c54044Qmv3 != null && (A03(PfR.A05, c54044Qmv3) || A03(PfR.A02, c54044Qmv3))) {
                    }
                }
            } else if (c54085QoJ.A02(PfR.A05, c54044Qmv2) || c54085QoJ.A02(PfR.A02, c54044Qmv2)) {
            }
        } else {
            InterfaceC55877RrW interfaceC55877RrW = qqi.A0U;
            PfR pfR = PfR.A05;
            if (!AbstractC54082QoB.A0A(pfR, c54044Qmv) && !c54044Qmv.A0I(pfR)) {
                PfR pfR2 = PfR.A02;
                if (AbstractC54082QoB.A0A(pfR2, c54044Qmv) || c54044Qmv.A0I(pfR2) || ((A03(pfR, c54044Qmv) && !Q8I.A00(interfaceC56077RvR, pfR, c54044Qmv, interfaceC55877RrW, false)) || (A03(pfR2, c54044Qmv) && !Q8I.A00(interfaceC56077RvR, pfR2, c54044Qmv, interfaceC55877RrW, false)))) {
                    return false;
                }
                C52891PvD c52891PvDA00 = A00(pfR, c54044Qmv);
                C52891PvD c52891PvDA002 = A00(pfR2, c54044Qmv);
                if (c52891PvDA00 != null && (c52891PvDA00.A02 > 0 || c52891PvDA00.A03.A02(TimeUnit.MICROSECONDS) > 0)) {
                    return false;
                }
                if (c52891PvDA002 != null && c52891PvDA002.A03.A02(TimeUnit.MICROSECONDS) > 0) {
                    return false;
                }
                if (c52891PvDA00 == null || c52891PvDA002 == null || c52891PvDA00.equals(c52891PvDA002)) {
                }
            }
        }
        return false;
    }

    public static final boolean A06(C54044Qmv c54044Qmv, QQI qqi) {
        C52891PvD c52891PvDA00;
        if (!qqi.A0g && (c54044Qmv == null || (A04(c54044Qmv) && ((c52891PvDA00 = A00(PfR.A05, c54044Qmv)) == null || c52891PvDA00.A02 <= 0 || A07(c54044Qmv, qqi))))) {
            boolean zA00 = qqi.A00();
            if (!zA00 && !A09(qqi)) {
                return true;
            }
            InterfaceC56008RuC interfaceC56008RuC = qqi.A0G;
            QSV qsv = qqi.A02;
            if (interfaceC56008RuC != null && !qsv.A0F() && interfaceC56008RuC.BbC() && qsv.A0E() && !zA00 && (interfaceC56008RuC.B1M() != null || !qqi.A0j)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A07(C54044Qmv c54044Qmv, QQI qqi) {
        C52891PvD c52891PvDA00;
        InterfaceC56008RuC interfaceC56008RuC;
        return c54044Qmv != null && A04(c54044Qmv) && (c52891PvDA00 = A00(PfR.A05, c54044Qmv)) != null && (interfaceC56008RuC = qqi.A0G) != null && c52891PvDA00.A04(false) && A0A(qqi) && interfaceC56008RuC.BbA();
    }

    private final boolean A08(C52891PvD c52891PvD) {
        if (c52891PvD.A03.A02(TimeUnit.MICROSECONDS) > 0) {
            return true;
        }
        long jA01 = c52891PvD.A03.A01(TimeUnit.MILLISECONDS);
        return jA01 >= 0 && jA01 != c52891PvD.A01;
    }

    public static final boolean A09(QQI qqi) {
        C53734QZx c53734QZx = qqi.A0S;
        if (qqi.A0j) {
            return true;
        }
        if (c53734QZx == null) {
            return false;
        }
        if (c53734QZx.A05 != 0) {
            return true;
        }
        Integer num = c53734QZx.A0H;
        if (num != null && num != C0RG.A00) {
            return true;
        }
        RectF rectF = c53734QZx.A0E;
        if (rectF != null && !AbstractC54086QoK.A0A(rectF, C53734QZx.A0P)) {
            return true;
        }
        List list = c53734QZx.A0J;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public static final boolean A0A(QQI qqi) {
        C54044Qmv c54044Qmv;
        C52891PvD c52891PvDA00;
        InterfaceC56008RuC interfaceC56008RuC = qqi.A0G;
        QSV qsv = qqi.A02;
        C52401Pmh c52401Pmh = qqi.A0X;
        boolean zA04 = (c52401Pmh == null || (c54044Qmv = c52401Pmh.A00) == null || (c52891PvDA00 = A00(PfR.A05, c54044Qmv)) == null) ? false : c52891PvDA00.A04(false);
        if (interfaceC56008RuC == null || qsv.A0F()) {
            return false;
        }
        return (interfaceC56008RuC.BbC() || interfaceC56008RuC.Bb9() || ((zA04 && interfaceC56008RuC.BbA()) || interfaceC56008RuC.BbB())) && qsv.A0E();
    }

    public static final boolean A0B(File file) {
        C24750yX.A0G(file, 0);
        return (file instanceof C38F) && ((C38F) file).mIsTailing;
    }
}
