package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.3yj */
/* loaded from: classes3.dex */
public final class C85583yj {
    public final C0M4 A02;
    public final C0M4 A06;
    public int A01 = 3;
    public int A00 = 0;
    public final C0M4 A05 = new C271818c(16860);
    public final C0M4 A04 = new C271818c(16702);
    public final C0M4 A07 = new C271918d(65997);
    public final C0M4 A03 = new C271818c(16494);

    public C85583yj() {
        this.A06 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16826);
        this.A02 = new C271818c(32900);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        ((C85593yk) this.A02.get()).A00.add(new InterfaceC76273es() { // from class: X.3yl
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:35:0x012e  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
            @Override // p000X.InterfaceC76273es
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void C8H(Map map) {
                boolean z;
                C85583yj c85583yj = this;
                FbUserSession fbUserSession2 = fbUserSessionA06;
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319497586556272L)) {
                    ((C59282m8) c85583yj.A05.get()).A02(false);
                }
                C0M4 c0m4 = c85583yj.A05;
                C85613ym c85613ym = ((C59282m8) c0m4.get()).A0B;
                String str = null;
                String str2 = c85613ym != null ? c85613ym.A03 : null;
                String strA06 = null;
                String str3 = null;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (String str4 : map.keySet()) {
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    switch (str4.hashCode()) {
                        case 81624335:
                            if (str4.equals("X-ZERO-FAST-HASH")) {
                                if (!((C36881iW) c85583yj.A07.get()).A0E(C36881iW.A02()).equals(map.get(str4))) {
                                    z3 = true;
                                }
                                if (map.containsKey("X-ZERO-FAST-HASH-JOIN-ID")) {
                                    String strA0c = AnonymousClass001.A0c("X-ZERO-FAST-HASH-JOIN-ID", map);
                                    QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c85583yj.A03);
                                    int iIncrementAndGet = AbstractC92304Tg.A00.incrementAndGet();
                                    if (strA0c != null) {
                                        C85633yo c85633yo = new C85633yo(strA0c, false);
                                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                        AbstractC85643yp.A00(quickPerformanceLoggerA0V, c85633yo, timeUnit, 168038753, iIncrementAndGet, -1L, true);
                                        AbstractC85643yp.A01(quickPerformanceLoggerA0V, C0RG.A01, AbstractC165597oP.A00(52), timeUnit, 168038753, iIncrementAndGet);
                                    } else {
                                        quickPerformanceLoggerA0V.markerStart(168038753, iIncrementAndGet, true);
                                    }
                                    quickPerformanceLoggerA0V.markerPoint(168038753, iIncrementAndGet, "header_received");
                                    if (z3) {
                                        quickPerformanceLoggerA0V.markerPoint(168038753, iIncrementAndGet, "refreshing_token");
                                        quickPerformanceLoggerA0V.markerEnd(168038753, iIncrementAndGet, (short) 2);
                                        str2 = strA0c;
                                        break;
                                    } else {
                                        quickPerformanceLoggerA0V.markerPoint(168038753, iIncrementAndGet, "fast_hash_not_changed");
                                        quickPerformanceLoggerA0V.markerEnd(168038753, iIncrementAndGet, (short) 4);
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 401392896:
                            if (!str4.equals("X-ZERO-CARRIER-ID")) {
                                break;
                            } else {
                                strA06 = ((C36881iW) c85583yj.A07.get()).A06();
                                str3 = (String) map.get(str4);
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36323461841309922L);
                                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36323461841440996L);
                                if (AbstractC57752iI.A00(strA06, "-1")) {
                                    boolean z5 = AbstractC57752iI.A00(str3, "-2");
                                    if ((!zAc4 && !zAc42) || !z5) {
                                        if (strA06.equals(str3)) {
                                            break;
                                        } else {
                                            z2 = true;
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                        case 657062418:
                            if (!str4.equals("X-ZERO-INVALID-CARRIER") || !Boolean.parseBoolean(AnonymousClass001.A0c(str4, map))) {
                                break;
                            } else {
                                if (c85613ym != null && C85613ym.A04.A00(4)) {
                                    c85613ym.A02.markerPoint(238949517, c85613ym.A00, "header_response_invalid_carrier");
                                }
                                C59282m8.A00(fbUserSession2, (C59282m8) c0m4.get(), "invalid_carrier_param", false);
                                ((C41771sF) c85583yj.A04.get()).A0P("disabled", null);
                                return;
                            }
                        case 1134255095:
                            if (str4.equals("X-ZERO-TOKEN-REFRESH")) {
                                z4 = true;
                                break;
                            } else {
                                break;
                            }
                    }
                }
                if (z2 || z3) {
                    z = true;
                } else {
                    z = false;
                    if (z4) {
                    }
                }
                if (c85613ym != null && C85613ym.A04.A00(4)) {
                    QuickPerformanceLogger quickPerformanceLogger = c85613ym.A02;
                    int i = c85613ym.A00;
                    quickPerformanceLogger.withMarker(238949517, i).pointEditor("header_response").addPointData("should_refresh", z).addPointData("carrier_id_mismatch", z2).addPointData("fast_hash_mismatch", z3).addPointData("force_refresh_param", z4).markerEditingCompleted();
                    if (str3 != null) {
                        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(238949517, i);
                        markerEditorWithMarker.annotate("carrier_id_from_server", str3);
                        markerEditorWithMarker.markerEditingCompleted();
                    }
                    if (strA06 != null) {
                        MarkerEditor markerEditorWithMarker2 = quickPerformanceLogger.withMarker(238949517, i);
                        markerEditorWithMarker2.annotate("carrier_id_from_cache", strA06);
                        markerEditorWithMarker2.markerEditingCompleted();
                    }
                }
                if (!z) {
                    C59282m8.A00(fbUserSession2, (C59282m8) c0m4.get(), "existing_token_valid", false);
                    if (((C36881iW) c85583yj.A07.get()).A0I(C36881iW.A02(), "").equals("enabled")) {
                        return;
                    }
                    ((C41771sF) c85583yj.A04.get()).A0P("enabled", null);
                    return;
                }
                if (z2) {
                    str = "header_param_carrier_id_mismatch";
                } else if (z3) {
                    str = "header_param_fast_hash_mismatch";
                } else if (z4) {
                    str = "header_param_refresh";
                }
                C41771sF.A07(fbUserSession2, AbstractC41861sQ.A01((String) AbstractC272018e.A05(98317)), (C41771sF) c85583yj.A04.get(), str, str2, true);
            }

            @Override // p000X.InterfaceC76273es
            public void C8I() {
                C85583yj c85583yj = this;
                if (((C57422hk) c85583yj.A06.get()).A02().equals("none")) {
                    C85613ym c85613ym = ((C59282m8) c85583yj.A05.get()).A0B;
                    if (c85613ym != null) {
                        c85613ym.A01();
                        return;
                    }
                    return;
                }
                int i = c85583yj.A00 + 1;
                c85583yj.A00 = i;
                if (i >= c85583yj.A01) {
                    C85613ym c85613ym2 = ((C59282m8) c85583yj.A05.get()).A0B;
                    if (c85613ym2 != null) {
                        int i2 = c85583yj.A00;
                        if (C85613ym.A04.A00(4)) {
                            c85613ym2.A02.withMarker(238949517, c85613ym2.A00).pointEditor("header_error").addPointData("num_errors", i2).markerEditingCompleted();
                        }
                    }
                    c85583yj.A00 = 0;
                    c85583yj.A01 *= 3;
                    ((C41771sF) c85583yj.A04.get()).A0K(C1BN.A01(), "header_error_force_fetch");
                }
            }
        });
    }
}
