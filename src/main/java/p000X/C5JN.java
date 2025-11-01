package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Optional;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5JN */
/* loaded from: classes4.dex */
public final class C5JN {
    public final C273418w A00 = C273518x.A00(131128);

    public static final void A00(C5YO c5yo, String str, Map map) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1284)), 55);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("qt_locale", c5yo.A04);
            c56332fO.A0C("qt_type", str);
            c56332fO.A0C("qt_user_id", c5yo.A05);
            Optional optional = c5yo.A02;
            if (optional.isPresent()) {
                Object obj = optional.get();
                C24750yX.A0C(obj);
                map.put("qt_client_checksum", obj);
            }
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                if (value != null) {
                    InterfaceC162787jN interfaceC162787jN = (InterfaceC162787jN) N9B.A00.get(key);
                    if (interfaceC162787jN != null) {
                        interfaceC162787jN.A8q(c56332fO, value);
                    } else {
                        C18960nH.A0C(N9B.class, "request param <%s> with value <%s> will not be logged as it is not defined in logger <%s>", key, value, AnonymousClass001.A0X(c56332fO));
                    }
                }
            }
            c56332fO.Beo();
        }
    }

    public static final void A01(C5JN c5jn, Throwable th, int i) {
        C0M4 c0m4 = c5jn.A00.A00;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m4.get();
        String strA0k = AbstractC10760Rg.A0k("qt_error", "::", th.toString());
        C24750yX.A0G(strA0k, 0);
        String strReplace = strA0k.replace(',', ';');
        C24750yX.A0C(strReplace);
        lightweightQuickPerformanceLogger.markerTag(i, strReplace);
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerEnd(i, (short) 3);
    }

    public static final void A02(C5JN c5jn, Map map, int i) {
        C0M4 c0m4 = c5jn.A00.A00;
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(i);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            String strA0i = AnonymousClass001.A0i(entryA13);
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m4.get();
            String strA0k = AbstractC10760Rg.A0k(strA0j, "::", strA0i);
            C24750yX.A0G(strA0k, 0);
            String strReplace = strA0k.replace(',', ';');
            C24750yX.A0C(strReplace);
            lightweightQuickPerformanceLogger.markerTag(i, strReplace);
        }
    }
}
