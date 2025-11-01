package p000X;

import android.util.Base64;
import com.facebook.ohai.ohaiconfigprovider.base.OHAIConfig;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class S0M {
    public static final byte[] A05 = new byte[0];
    public OHAIConfig A00;
    public final QuickPerformanceLogger A01;
    public final Object A02 = AnonymousClass001.A0S();
    public final Map A03;
    public final AbstractC44869L9i A04;

    public S0M(AbstractC44869L9i abstractC44869L9i, QuickPerformanceLogger quickPerformanceLogger) {
        this.A04 = abstractC44869L9i;
        this.A01 = quickPerformanceLogger;
        abstractC44869L9i.A02(new InterfaceC50509OWa() { // from class: X.66W
            @Override // p000X.InterfaceC50509OWa
            public void CXu(OHAIConfig oHAIConfig, boolean z) {
                S0M s0m = this.A00;
                synchronized (s0m.A02) {
                    s0m.A00 = oHAIConfig;
                }
            }

            @Override // p000X.InterfaceC50509OWa
            public void onFailure(Throwable th) {
            }
        });
        this.A03 = AbstractC50863Ofy.A15();
    }

    public static final void A00(S0M s0m, final C4Z9 c4z9, final OHAIConfig oHAIConfig, final QuickPerformanceLogger quickPerformanceLogger, final C56311S0e c56311S0e, String str, final int i) {
        if (c56311S0e != null) {
            C139866gc c139866gc = c56311S0e.A02;
            long j = c56311S0e.A01;
            C139866gc.A01(c139866gc).markerPoint(973799425, C139866gc.A00(c139866gc, j), "ohai_config_fetch_completed");
            C139866gc.A01(c139866gc).markerPoint(973799425, C139866gc.A00(c139866gc, j), "acs_token_fetch_start");
        }
        Object obj = s0m.A03.get(str);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        ((C42V) obj).A00(new InterfaceC60124U9c() { // from class: X.4Nb
            @Override // p000X.InterfaceC60124U9c
            public void CXw(C4T1 c4t1) {
                QuickPerformanceLogger quickPerformanceLogger2 = quickPerformanceLogger;
                if (quickPerformanceLogger2 != null) {
                    int i2 = i;
                    quickPerformanceLogger2.markerPoint(689052827, i2, "acs_token_fetched");
                    quickPerformanceLogger2.markerEnd(689052827, i2, (short) 2);
                }
                C56311S0e c56311S0e2 = c56311S0e;
                if (c56311S0e2 != null) {
                    C139866gc c139866gc2 = c56311S0e2.A02;
                    C139866gc.A01(c139866gc2).markerPoint(973799425, C139866gc.A00(c139866gc2, c56311S0e2.A01), "acs_token_fetch_completed");
                }
                C4Z9 c4z92 = c4z9;
                OHAIConfig oHAIConfig2 = oHAIConfig;
                int i3 = oHAIConfig2.A03;
                String str2 = oHAIConfig2.A06;
                int i4 = oHAIConfig2.A02;
                int i5 = oHAIConfig2.A01;
                int i6 = oHAIConfig2.A00;
                C24750yX.A0G(str2, 2);
                C92234Sw c92234Sw = new C92234Sw();
                c92234Sw.A03 = i3;
                c92234Sw.A04 = str2;
                c92234Sw.A02 = i4;
                c92234Sw.A01 = i5;
                c92234Sw.A00 = i6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str3 = c4t1.A01;
                C24750yX.A0C(str3);
                String str4 = c4t1.A02;
                C24750yX.A0C(str4);
                String str5 = c4t1.A00;
                C24750yX.A0C(str5);
                String strEncodeToString = Base64.encodeToString(c4t1.A04, 2);
                C24750yX.A0C(strEncodeToString);
                String strEncodeToString2 = Base64.encodeToString(c4t1.A05, 2);
                C24750yX.A0C(strEncodeToString2);
                String strEncodeToString3 = Base64.encodeToString(c4t1.A06, 2);
                C24750yX.A0C(strEncodeToString3);
                C92254Sz c92254Sz = new C92254Sz();
                c92254Sz.A03 = str3;
                c92254Sz.A01 = str4;
                c92254Sz.A00 = str5;
                c92254Sz.A02 = strEncodeToString;
                c92254Sz.A04 = strEncodeToString2;
                c92254Sz.A05 = strEncodeToString3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C92434Tx c92434Tx = new C92434Tx();
                c92434Tx.A01 = c92234Sw;
                c92434Tx.A00 = c92254Sz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4z92.CXj(c92434Tx);
            }

            @Override // p000X.InterfaceC60124U9c
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                QuickPerformanceLogger quickPerformanceLogger2 = quickPerformanceLogger;
                if (quickPerformanceLogger2 != null) {
                    int i2 = i;
                    quickPerformanceLogger2.markerPoint(689052827, i2, "acs_token_fetch_failed");
                    quickPerformanceLogger2.markerEnd(689052827, i2, (short) 3);
                }
                C56311S0e c56311S0e2 = c56311S0e;
                if (c56311S0e2 != null) {
                    C139866gc c139866gc2 = c56311S0e2.A02;
                    C139866gc.A01(c139866gc2).markerPoint(973799425, C139866gc.A00(c139866gc2, c56311S0e2.A01), "acs_token_fetch_error");
                }
                C4Z9 c4z92 = c4z9;
                String message = th.getMessage();
                if (message == null) {
                    message = "ACS config or token fetch failed";
                }
                c4z92.C4b(message);
            }
        }, A05);
    }

    public abstract C42V A01(Integer num, String str);

    public final void A02(C4Z9 c4z9, C56311S0e c56311S0e, Integer num, String str) {
        OHAIConfig oHAIConfig;
        Map map = this.A03;
        if (!map.containsKey(str)) {
            map.put(str, A01(num, str));
        }
        int iA03 = AbstractC08010Dg.A01.A03();
        QuickPerformanceLogger quickPerformanceLogger = this.A01;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(689052827, iA03);
            quickPerformanceLogger.markerAnnotate(689052827, iA03, "acs_project_name", str);
        }
        if (c56311S0e != null) {
            C139866gc c139866gc = c56311S0e.A02;
            long j = c56311S0e.A01;
            int i = c56311S0e.A00;
            C139866gc.A01(c139866gc).markerPoint(973799425, C139866gc.A00(c139866gc, j), "ohai_config_fetch_start");
            C139866gc.A01(c139866gc).markerAnnotate(973799425, C139866gc.A00(c139866gc, j), TraceFieldType.RetryCount, i);
        }
        synchronized (this.A02) {
            oHAIConfig = this.A00;
        }
        if (oHAIConfig == null || System.currentTimeMillis() >= oHAIConfig.A04 * 1000) {
            this.A04.A02(new C59121TiY(this, c4z9, c56311S0e, str, iA03));
            return;
        }
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(689052827, iA03, "ohai_config_fetched_from", "memory");
            quickPerformanceLogger.markerPoint(689052827, iA03, "ohai_config_fetched");
        }
        A00(this, c4z9, oHAIConfig, quickPerformanceLogger, c56311S0e, str, iA03);
    }
}
