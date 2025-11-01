package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Ogv, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50915Ogv {
    public final C50992OiC A00;
    public final C115415bo A01;
    public final Map A02 = AbstractC50863Ofy.A15();

    public C50915Ogv(C50992OiC c50992OiC, C115415bo c115415bo) {
        this.A00 = c50992OiC;
        this.A01 = c115415bo;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(EnumC51012OiW enumC51012OiW, C50915Ogv c50915Ogv, String str) {
        Integer num;
        C50992OiC c50992OiC;
        if (!c50915Ogv.A01.mEnablePlaybackStateQplLogger) {
            return null;
        }
        Map map = c50915Ogv.A02;
        QKX qkx = (QKX) map.get(str);
        if (qkx == null) {
            qkx = new QKX();
            map.put(str, qkx);
        }
        Map map2 = qkx.A05.A00;
        Number numberA0m = C18N.A0m(enumC51012OiW, map2);
        int iIntValue = (numberA0m != null ? numberA0m.intValue() : -1) + 1;
        if (iIntValue > 10) {
            iIntValue = 10;
        }
        C18N.A1N(enumC51012OiW, map2, iIntValue);
        String strA0P = AbstractC10760Rg.A0P(C24750yX.A04(enumC51012OiW.name()), '_', iIntValue);
        C53406QFx c53406QFx = qkx.A06;
        int iOrdinal = enumC51012OiW.ordinal();
        if (iOrdinal != 6 && iOrdinal != 12 && iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 7) {
                num = C0RG.A01;
            }
            c50992OiC = c50915Ogv.A00;
            if (c50992OiC != null) {
                int iHashCode = str.hashCode();
                QuickPerformanceLogger quickPerformanceLogger = c50992OiC.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerPoint(409476402, iHashCode, strA0P);
                }
            }
            return strA0P;
        }
        num = C0RG.A00;
        c53406QFx.A00 = num;
        c50992OiC = c50915Ogv.A00;
        if (c50992OiC != null) {
        }
        return strA0P;
    }

    public static final void A01(C50915Ogv c50915Ogv, String str) {
        C50992OiC c50992OiC;
        if (!c50915Ogv.A01.mEnablePlaybackStateQplLogger || (c50992OiC = c50915Ogv.A00) == null) {
            return;
        }
        int iHashCode = str.hashCode();
        QuickPerformanceLogger quickPerformanceLogger = c50992OiC.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(409476402, iHashCode, (short) 2);
        }
    }

    public final void A02(String str, Map map) {
        if (this.A01.mEnablePlaybackStateQplLogger) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                String strA0i = AnonymousClass001.A0i(entryA13);
                C50992OiC c50992OiC = this.A00;
                if (c50992OiC != null) {
                    c50992OiC.A00(str.hashCode(), strA0j, strA0i);
                }
            }
        }
    }
}
