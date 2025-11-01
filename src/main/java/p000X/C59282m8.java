package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2m8 */
/* loaded from: classes2.dex */
public final class C59282m8 implements CallerContextable {
    public static final String __redex_internal_original_name = "FbUnknownStateManager";
    public final C0M4 A00;
    public final C0M4 A02;
    public final Set A03;
    public final Set A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C59292m9 A0A;
    public volatile C85613ym A0B;
    public final C0M4 A01 = new C271818c(16702);
    public final C0M4 A08 = new C271918d(65997);
    public final C0M4 A09 = new C271818c(32899);

    public C59282m8() {
        this.A02 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16826);
        this.A0A = new C59292m9(this);
        this.A00 = new C271818c(65725);
        this.A0B = null;
        this.A05 = new C271818c(65663);
        this.A06 = new C271818c(68605);
        this.A07 = new C271818c(16494);
        this.A03 = new HashSet();
        this.A04 = new HashSet();
    }

    public static void A00(FbUserSession fbUserSession, C59282m8 c59282m8, String str, boolean z) {
        HashSet hashSet;
        ScheduledFuture scheduledFuture;
        C85583yj c85583yj = (C85583yj) c59282m8.A09.get();
        c85583yj.A00 = 0;
        c85583yj.A01 = 3;
        ((FbSharedPreferences) c59282m8.A05.get()).edit().putBoolean((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0t.getValue(), z).commit();
        if (z) {
            C0M4 c0m4 = c59282m8.A01;
            if (!((C41771sF) c0m4.get()).A0Q()) {
                synchronized (c59282m8) {
                    if (c59282m8.A0B == null) {
                        c59282m8.A0B = new C85613ym((QuickPerformanceLogger) c59282m8.A07.get(), (Boolean) AbstractC272018e.A05(114732), str, ((C36881iW) c59282m8.A08.get()).A0A(C36881iW.A02()), ((C41771sF) c0m4.get()).A0G());
                    }
                }
                ((C61452qX) c59282m8.A06.get()).A00 = c59282m8.A0B;
                c59282m8.A02(true);
                C59292m9 c59292m9 = c59282m8.A0A;
                synchronized (c59292m9) {
                    long jAxU = ((MobileConfigUnsafeContext) C1CO.A08()).AxU(C1DO.A07, 36604481550425308L);
                    if (jAxU > 0 && ((scheduledFuture = c59292m9.A01) == null || scheduledFuture.isDone())) {
                        c59292m9.A01 = ((ScheduledExecutorService) c59292m9.A02.get()).schedule(c59292m9.A03, jAxU, TimeUnit.SECONDS);
                        C85613ym c85613ym = c59292m9.A00.A0B;
                        if (c85613ym != null) {
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                            FbUserSession fbUserSession2 = C19p.A07;
                            C1BN.A06(interfaceC90234Iy);
                            if (C85613ym.A04.A00(8)) {
                                c85613ym.A02.withMarker(238949517, c85613ym.A00).pointEditor("timer_started").addPointData("timeout_secs", jAxU).markerEditingCompleted();
                            }
                        }
                    }
                }
            }
        } else {
            synchronized (c59282m8) {
                C85613ym c85613ym2 = c59282m8.A0B;
                if (c85613ym2 != null) {
                    String strA0A = ((C36881iW) c59282m8.A08.get()).A0A(C36881iW.A02());
                    String strA0G = ((C41771sF) c59282m8.A01.get()).A0G();
                    Boolean bool = (Boolean) AbstractC272018e.A05(114732);
                    String strA0G2 = c85613ym2.A01.A0G();
                    if (AbstractC57752iI.A00(strA0G2, "WIFI/")) {
                        strA0G2 = null;
                    }
                    QuickPerformanceLogger quickPerformanceLogger = c85613ym2.A02;
                    int i = c85613ym2.A00;
                    MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(238949517, i);
                    markerEditorWithMarker.annotate("carrier_id_after", strA0A);
                    markerEditorWithMarker.annotate("eligibility_hash_after", strA0G);
                    markerEditorWithMarker.annotate("dialtone_state_after", bool.booleanValue());
                    markerEditorWithMarker.annotate("end_network_details", strA0G2);
                    markerEditorWithMarker.annotate("end_reason", str);
                    markerEditorWithMarker.markerEditingCompleted();
                    quickPerformanceLogger.markerEnd(238949517, i, (short) 2);
                    c59282m8.A0B = null;
                }
            }
            c59282m8.A02(false);
            C59292m9 c59292m92 = c59282m8.A0A;
            synchronized (c59292m92) {
                ScheduledFuture scheduledFuture2 = c59292m92.A01;
                if (scheduledFuture2 != null) {
                    if (!scheduledFuture2.isDone()) {
                        c59292m92.A01.cancel(false);
                    }
                    c59292m92.A01 = null;
                }
            }
            ((C61452qX) c59282m8.A06.get()).A00 = null;
        }
        synchronized (c59282m8) {
            hashSet = new HashSet(c59282m8.A03);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C48D) it.next()).onUpdateUnknownState(fbUserSession, z, str);
        }
        if (!z) {
            ((C41771sF) c59282m8.A01.get()).A02 = false;
        }
        C41771sF c41771sF = (C41771sF) c59282m8.A01.get();
        CallerContext.A09(C59282m8.class, "update_unk_state");
        c41771sF.A0J(fbUserSession);
    }

    public void A01(FbUserSession fbUserSession, String str) {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168734501722858L)) {
            A00(fbUserSession, this, str, true);
            ((C41771sF) this.A01.get()).A0I();
        }
    }

    public void A02(boolean z) {
        HashSet hashSet;
        ((C61452qX) this.A06.get()).A01 = z;
        synchronized (this) {
            hashSet = new HashSet(this.A04);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((ZeroNativeRequestInterceptor) it.next()).setShouldSendUnknownStateHeader(z);
        }
    }

    public boolean A03() {
        return ((FbSharedPreferences) this.A05.get()).Ac7((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0t.getValue(), true);
    }
}
