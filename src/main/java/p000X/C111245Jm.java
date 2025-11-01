package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5Jm */
/* loaded from: classes4.dex */
public final class C111245Jm implements InterfaceC51007OiR {
    public final QuickPerformanceLogger A04 = (QuickPerformanceLogger) C272118f.A01(16494);
    public final C273418w A00 = C273518x.A00(16795);
    public final ConcurrentHashMap A03 = new ConcurrentHashMap();
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();
    public final ConcurrentHashMap A02 = new ConcurrentHashMap();

    public static int A00(String str) {
        Number number = (Number) InterfaceC51007OiR.A01.get(str);
        if (number != null) {
            return number.intValue();
        }
        return Integer.MIN_VALUE;
    }

    private final void A01(String str) {
        InterfaceC51007OiR.A01.remove(str);
        ConcurrentHashMap concurrentHashMap = this.A03;
        Map map = (Map) concurrentHashMap.get(str);
        if (map != null) {
            map.clear();
        }
        ConcurrentHashMap concurrentHashMap2 = this.A01;
        Map map2 = (Map) concurrentHashMap2.get(str);
        if (map2 != null) {
            map2.clear();
        }
        ConcurrentHashMap concurrentHashMap3 = this.A02;
        Map map3 = (Map) concurrentHashMap3.get(str);
        if (map3 != null) {
            map3.clear();
        }
        concurrentHashMap.remove(str);
        concurrentHashMap2.remove(str);
        concurrentHashMap3.remove(str);
    }

    private final void A02(String str, String str2, short s) {
        QuickPerformanceLogger quickPerformanceLogger = this.A04;
        if (quickPerformanceLogger.isMarkerOn(1904926, A00(str))) {
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(1904926, A00(str));
            if (str2 != null) {
                markerEditorWithMarker.annotate("end_reason", str2);
            }
            Map map = (Map) this.A03.get(str);
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    markerEditorWithMarker.point(AnonymousClass001.A0j(entryA13), AnonymousClass001.A07(entryA13.getValue()));
                }
            }
            Map map2 = (Map) this.A02.get(str);
            if (map2 != null) {
                Iterator itA122 = AnonymousClass001.A12(map2);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    markerEditorWithMarker.annotate(AnonymousClass001.A0j(entryA132), AnonymousClass001.A0i(entryA132));
                }
            }
            Map map3 = (Map) this.A01.get(str);
            if (map3 != null) {
                Iterator itA123 = AnonymousClass001.A12(map3);
                while (itA123.hasNext()) {
                    AbstractC93764aE.A0y(markerEditorWithMarker, itA123);
                }
            }
            C0M4 c0m4 = this.A00.A00;
            markerEditorWithMarker.annotate("psr_navigation_module", ((C2TX) c0m4.get()).A02());
            markerEditorWithMarker.annotate("psr_navigation_endpoint", ((C2TX) c0m4.get()).A00().isPresent() ? ((C2TX) c0m4.get()).A00().get().toString() : XplatRemoteAsset.UNKNOWN);
            markerEditorWithMarker.markerEditingCompleted();
            quickPerformanceLogger.markerEnd(1904926, A00(str), s);
            A01(str);
        }
    }

    public static final boolean A03() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316675792710974L);
    }

    @Override // p000X.InterfaceC51007OiR
    public void Bi9(String str, Map map) {
        Map map2;
        C24750yX.A0G(map, 1);
        QuickPerformanceLogger quickPerformanceLogger = this.A04;
        if (!quickPerformanceLogger.isMarkerOn(1904926, A00(str))) {
            if (A03() || (map2 = (Map) this.A01.get(str)) == null) {
                return;
            }
            map2.putAll(map);
            return;
        }
        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(1904926, A00(str));
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            AbstractC93764aE.A0y(markerEditorWithMarker, itA12);
        }
        markerEditorWithMarker.markerEditingCompleted();
    }

    @Override // p000X.InterfaceC51007OiR
    public /* synthetic */ void BiA(C156997Xk c156997Xk, String str) {
        Bi9(str, (Map) c156997Xk.A00.invoke());
    }

    @Override // p000X.InterfaceC51007OiR
    public void BiB(String str, Map map) {
        Map map2;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(map, 1);
        QuickPerformanceLogger quickPerformanceLogger = this.A04;
        if (quickPerformanceLogger.isMarkerOn(1904926, A00(str))) {
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(1904926, A00(str));
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                markerEditorWithMarker.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            markerEditorWithMarker.markerEditingCompleted();
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A03() || (map2 = (Map) this.A02.get(str)) == null) {
            return;
        }
        map2.putAll(map);
    }

    @Override // p000X.InterfaceC51007OiR
    public void BiC(String str, String str2, String str3) {
        Map map;
        C24750yX.A0G(str, 0);
        QuickPerformanceLogger quickPerformanceLogger = this.A04;
        if (quickPerformanceLogger.isMarkerOn(1904926, A00(str))) {
            quickPerformanceLogger.markerAnnotate(1904926, A00(str), str2, str3);
        } else {
            if (A03() || (map = (Map) this.A02.get(str)) == null) {
                return;
            }
            map.put(str2, str3);
        }
    }

    @Override // p000X.InterfaceC51007OiR
    public void BiM(String str) {
        C1BN.A09();
        A02(str, null, (short) 4);
    }

    @Override // p000X.InterfaceC51007OiR
    public void BiN(String str, String str2) {
        C1BN.A09();
        A02(str, str2, (short) 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf  */
    @Override // p000X.InterfaceC51007OiR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BiO(String str, String str2) {
        MarkerEditor markerEditorWithMarker;
        int i;
        int i2;
        C24750yX.A0G(str, 0);
        C1BN.A0A();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (str2 != null && str2.length() != 0) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            if (mobileConfigUnsafeContext.Ac4(36316675792383289L)) {
                C1DO c1do = C1DO.A0A;
                Integer num = mobileConfigUnsafeContext.AcD(c1do, 36316675792514363L) ? C0RG.A00 : mobileConfigUnsafeContext.AcD(c1do, 36316675792448826L) ? C0RG.A01 : null;
                QuickPerformanceLogger quickPerformanceLogger = this.A04;
                int iA00 = A00(str);
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                C24750yX.A0G(quickPerformanceLogger, 0);
                quickPerformanceLogger.markerStartWithCancelPolicy(1904926, true, iA00, -1L, timeUnit, str2);
                MarkerEditor markerEditorWithMarker2 = quickPerformanceLogger.withMarker(1904926, iA00);
                C24750yX.A0C(markerEditorWithMarker2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                markerEditorWithMarker2.annotate(C18M.A00(208), str2);
                markerEditorWithMarker2.annotate(AbstractC76793hO.A00(210), AbstractC76793hO.A00(231));
                markerEditorWithMarker2.annotate(AbstractC76793hO.A00(209), jCurrentTimeMillis);
                markerEditorWithMarker2.annotate(AbstractC76793hO.A00(211), false);
                if (num != null) {
                    switch (num.intValue()) {
                        case 1:
                            i2 = MapboxConstants.ANIMATION_DURATION;
                            break;
                        case 2:
                            i2 = 900;
                            break;
                        case 3:
                            i2 = ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS;
                            break;
                        case 4:
                            i2 = 14400;
                            break;
                        case 5:
                            i2 = 28800;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    markerEditorWithMarker2.annotate("qpl_join__close_session_after_seconds", i2);
                }
                markerEditorWithMarker2.markerEditingCompleted();
                markerEditorWithMarker = quickPerformanceLogger.withMarker(1904926, A00(str));
                i = 8;
            }
        } else {
            if (C18N.A1X(interfaceC90164IoA08, 2342159685006273852L)) {
                return;
            }
            QuickPerformanceLogger quickPerformanceLogger2 = this.A04;
            quickPerformanceLogger2.markerStart(1904926, A00(str));
            markerEditorWithMarker = quickPerformanceLogger2.withMarker(1904926, A00(str));
            i = 7;
        }
        markerEditorWithMarker.annotate("qpl_join__instrumentation_version", i);
        markerEditorWithMarker.annotate(TraceFieldType.VideoId, str);
        markerEditorWithMarker.markerEditingCompleted();
    }

    @Override // p000X.InterfaceC51007OiR
    public void BiP(String str) {
        C1BN.A09();
        A02(str, null, (short) 2);
    }

    @Override // p000X.InterfaceC51007OiR
    public void BiR(String str, String str2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        QuickPerformanceLogger quickPerformanceLogger = this.A04;
        if (quickPerformanceLogger.isMarkerOn(1904926, A00(str))) {
            quickPerformanceLogger.markerPoint(1904926, A00(str), str2);
            return;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (A03()) {
            return;
        }
        if (str2.equals("groot_set_video_params")) {
            A01(str);
            this.A03.put(str, new ConcurrentHashMap());
            this.A01.put(str, new ConcurrentHashMap());
            this.A02.put(str, new ConcurrentHashMap());
        }
        Map map = (Map) this.A03.get(str);
        if (map != null) {
            AnonymousClass001.A1B(str2, SystemClock.uptimeMillis(), map);
        }
    }

    @Override // p000X.InterfaceC51007OiR
    public void D6L(String str, int i) {
        C24750yX.A0G(str, 0);
        Map map = InterfaceC51007OiR.A01;
        C24750yX.A0D(map);
        C18N.A1N(str, map, i);
    }
}
