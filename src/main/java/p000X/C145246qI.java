package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Platform;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC42311tU;
import p000X.C145246qI;

/* renamed from: X.6qI */
/* loaded from: classes4.dex */
public final class C145246qI {
    public C1GB A00;
    public ComponentTree A01;
    public LithoView A02;
    public C145286qN A03;
    public InterfaceC164817mo A04;
    public C1279360w A05;
    public C4N1 A06;
    public C145626r0 A07;
    public InterfaceC163857lA A08;
    public Object A09;
    public boolean A0A;
    public volatile C41681s6 A0Q;
    public volatile LoggingConfiguration A0R;
    public final C4GK A0D = new AbstractC90684La() { // from class: X.6qJ
        public boolean A00;

        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void Bon(Fragment fragment) {
            this.A01.A07();
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void C05(Fragment fragment) {
            this.A01.A06();
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void CU0(Fragment fragment, boolean z, boolean z2) {
            C4N1 c4n1;
            boolean z3 = this.A00;
            this.A00 = z;
            if (!z3 || z) {
                return;
            }
            C145246qI c145246qI = this.A01;
            c145246qI.A0G.get();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36311242662874053L)) {
                C4N1 c4n12 = c145246qI.A06;
                if ((c4n12 == null || !Boolean.TRUE.equals(c4n12.A02("IGNORE_USER_VISIBLE_HINT_CHECK"))) && (c4n1 = c145246qI.A06) != null) {
                    c4n1.A02("DYNAMIC_TTRC");
                }
            }
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void CVk(Fragment fragment) {
            C145246qI c145246qI = this.A01;
            AbstractC42311tU.A00();
            c145246qI.A0H.A00();
            this.A00 = true;
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void CWv(Fragment fragment) {
            C145246qI.A03(this.A01);
            this.A00 = false;
        }
    };
    public final C49N A0C = new AbstractC36456HTr() { // from class: X.6qK
        @Override // p000X.HTe, p000X.C4GX
        public void C03(Activity activity) {
            C145246qI c145246qI = this.A00;
            c145246qI.A07();
            c145246qI.A06();
        }

        @Override // p000X.HTe, p000X.C4GX
        public void CVj(Activity activity) {
            C145246qI c145246qI = this.A00;
            AbstractC42311tU.A00();
            c145246qI.A0H.A00();
        }

        @Override // p000X.HTe, p000X.C4GX
        public void CWu(Activity activity) {
            C145246qI.A03(this.A00);
        }
    };
    public final LifecycleObserver A0B = new LifecycleObserver() { // from class: com.facebook.surfaces.fb.fragment.DataFetchWithStateHelper$DataFetchHelperLifecycleObserver
        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy() {
            C145246qI c145246qI = this.A00;
            c145246qI.A07();
            c145246qI.A06();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            C145246qI c145246qI = this.A00;
            AbstractC42311tU.A00();
            c145246qI.A0H.A00();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStop() {
            C145246qI.A03(this.A00);
        }
    };
    public final C142556le A0H = new C142556le();
    public final C145276qM A0P = new Object() { // from class: X.6qM
    };
    public final AtomicInteger A0M = new AtomicInteger(0);
    public final C4CM A0J = AbstractC29461Jl.A02();
    public final AtomicReference A0N = new AtomicReference();
    public final C0M4 A0E = new C271818c(68568);
    public final Object A0L = new Object();
    public final InterfaceC163837l8 A0I = new C142606lj(this);
    public final C0M4 A0F = new C271818c(16494);
    public final C96114ek A0K = (C96114ek) C272118f.A01(49157);
    public final C139996gs A0O = (C139996gs) C272118f.A01(49371);
    public final C0M4 A0G = new C271918d(98545);

    public static C1GB A00(C41681s6 c41681s6, InterfaceC163857lA interfaceC163857lA, Object obj, Object obj2) {
        C1GB c1gbCpm;
        if (obj == null) {
            c1gbCpm = interfaceC163857lA.Cq1(c41681s6, obj2);
            if (c1gbCpm == null) {
                throw AnonymousClass001.A0L("ComponentCreator.renderInitialState() is not permitted to return null. Consider what you want to display on the initial, pre-data rendering, and if you truly want to display nothing, return EmptyComponent instead.");
            }
        } else {
            c1gbCpm = interfaceC163857lA.Cpm(c41681s6, obj, obj2);
            if (c1gbCpm == null) {
                throw AnonymousClass001.A0L("ComponentCreator.render() is not permitted to return null. If you truly want to display nothing, return EmptyComponent instead.");
            }
        }
        return c1gbCpm;
    }

    public static C145926rU A01(C1GB c1gb, C41681s6 c41681s6, C145246qI c145246qI) {
        C145936rV c145936rV = new C145936rV(c41681s6, new C145926rU());
        C142556le c142556le = c145246qI.A0H;
        C145926rU c145926rU = c145936rV.A01;
        c145926rU.A01 = c142556le;
        BitSet bitSet = c145936rV.A02;
        bitSet.set(1);
        c145926rU.A02 = c145246qI.A06;
        bitSet.set(2);
        c145926rU.A00 = c1gb.makeShallowCopy();
        bitSet.set(0);
        AbstractC88894Cm.A05(bitSet, c145936rV.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c145936rV.A0D();
        }
        return c145926rU;
    }

    public static void A02(Context context, C41681s6 c41681s6, LoggingConfiguration loggingConfiguration, C145286qN c145286qN, C4N1 c4n1, final C145246qI c145246qI, Object obj) {
        C41681s6 c41681s62 = c41681s6;
        c145246qI.A03 = c145286qN;
        if (c41681s6 != null) {
            c145286qN.A0C(c41681s62);
        } else {
            c145286qN.A0A(context);
        }
        c145246qI.A03.A0B(c145246qI.A0O.A02(c4n1));
        c145246qI.A0K.CVz(c4n1, "DataFetchWithStateHelper");
        InterfaceC164817mo interfaceC164817moA01 = AbstractC145366qZ.A01(context, c4n1);
        C1279360w c1279360wAiV = interfaceC164817moA01.AiV();
        if (c41681s6 == null) {
            c41681s62 = new C41681s6(context);
        }
        c145246qI.A0Q = c41681s62;
        if (c1279360wAiV == null) {
            c1279360wAiV = new C1279360w(context, c4n1);
        }
        c145246qI.A05 = c1279360wAiV;
        c145246qI.A06 = c4n1;
        c145246qI.A09 = obj;
        AtomicInteger atomicInteger = c145246qI.A0M;
        atomicInteger.set(0);
        C1279360w c1279360w = c145246qI.A05;
        C139966gp c139966gp = new C139966gp();
        c139966gp.A00 = new AtomicReference(obj);
        C1281561t c1281561tA02 = C1281561t.A02(c1279360w, c139966gp, "state_emitter_key");
        C1279360w c1279360w2 = c145246qI.A05;
        Integer numValueOf = Integer.valueOf(atomicInteger.getAndIncrement());
        C139966gp c139966gp2 = new C139966gp();
        c139966gp2.A00 = new AtomicReference(numValueOf);
        c145246qI.A04 = C130396Bp.A01(new AnonymousClass790(new Object() { // from class: X.6qv
        }, 3), interfaceC164817moA01, c1281561tA02, C1281561t.A02(c1279360w2, c139966gp2, "rerender_emitter_key"), null, null, null, null, null, null, null, c145246qI.A05, true, true, false, true, true);
        C145286qN c145286qN2 = c145246qI.A03;
        if (c145286qN2 == null) {
            throw AnonymousClass001.A0P("Must call DataFetchHelper.onCreate before DataFetchHelper.enableLogging");
        }
        c145286qN2.A03 = new Runnable() { // from class: X.6qw
            public static final String __redex_internal_original_name = "DataFetchWithStateHelper$2";

            @Override // java.lang.Runnable
            public void run() {
                this.A00.A08();
            }
        };
        c145286qN2.A0D(loggingConfiguration);
        c145246qI.A0R = loggingConfiguration;
    }

    public static void A03(C145246qI c145246qI) {
        AbstractC42311tU.A00();
        C142556le c142556le = c145246qI.A0H;
        c142556le.A01.execute(new C77g(c142556le, 1));
        C4N1 c4n1 = c145246qI.A06;
        if (c4n1 != null) {
            c4n1.A02("DYNAMIC_TTRC");
        }
    }

    public static boolean A04(C145246qI c145246qI) {
        return (c145246qI.A0R == null || Platform.stringIsNullOrEmpty(c145246qI.A0R.A05)) ? false : true;
    }

    public LithoView A05(final InterfaceC163857lA interfaceC163857lA) {
        if (this.A04 == null || this.A05 == null) {
            throw AnonymousClass001.A0P("Must have called DataFetchHelper.onCreate() before onCreateView()");
        }
        C145286qN c145286qN = this.A03;
        if (c145286qN != null) {
            c145286qN.A0B(this.A0O.A02(this.A06));
        }
        if (A04(this)) {
            ((QuickPerformanceLogger) this.A0F.get()).markerPoint(this.A0R.A01, this.A0R.A00, "FETCH_BEGIN");
        }
        this.A08 = new InterfaceC163857lA() { // from class: X.6rI
            @Override // p000X.InterfaceC163857lA
            public C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                C1GB c1gbCpm = interfaceC163857lA.Cpm(c41681s6, obj, obj2);
                if (c1gbCpm == null) {
                    return null;
                }
                return C145246qI.A01(c1gbCpm, c41681s6, this);
            }

            @Override // p000X.InterfaceC163857lA
            public C1GB Cq1(C41681s6 c41681s6, Object obj) {
                C1GB c1gbCq1 = interfaceC163857lA.Cq1(c41681s6, obj);
                if (c1gbCq1 == null) {
                    return null;
                }
                return C145246qI.A01(c1gbCq1, c41681s6, this);
            }
        };
        if (this.A04 == null || this.A05 == null) {
            throw AnonymousClass001.A0P("Must have called DataFetchHelper.onCreate() before onCreateView()");
        }
        final C96114ek c96114ek = this.A0K;
        final int iA00 = C96114ek.A00(this.A06);
        C96114ek.A01(c96114ek).execute(new Runnable() { // from class: X.6rJ
            public static final String __redex_internal_original_name = "QPLDataNavigationLogger$11";

            @Override // java.lang.Runnable
            public void run() {
                ((LightweightQuickPerformanceLogger) c96114ek.A06.get()).markerAnnotate(25821186, iA00, "is_from_datafetch_helper", true);
            }
        });
        this.A04.D1s(this.A0I);
        if (A04(this)) {
            c96114ek.A04(this.A06);
        }
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            return lithoView;
        }
        throw AnonymousClass001.A0P("receiveInitial should always be called");
    }

    public void A06() {
        if (this.A04 == null || this.A05 == null) {
            return;
        }
        this.A0Q = null;
        this.A04.destroy();
        this.A04 = null;
        this.A05 = null;
        this.A0K.C01(this.A06);
    }

    public void A07() {
        InterfaceC164817mo interfaceC164817mo = this.A04;
        if (interfaceC164817mo == null || this.A05 == null) {
            return;
        }
        interfaceC164817mo.Cp7(this.A0I);
        if (!A04(this) || this.A06 == null) {
            return;
        }
        this.A0K.ADy(this.A06, this.A0R.A05);
    }

    public void A08() {
        InterfaceC164817mo interfaceC164817mo = this.A04;
        if (interfaceC164817mo == null) {
            throw AnonymousClass001.A0P("Must have called DataFetchHelper.onCreate() before refresh the data");
        }
        interfaceC164817mo.ATL(1);
    }

    public void A09(Context context, LifecycleOwner lifecycleOwner, C41681s6 c41681s6, LoggingConfiguration loggingConfiguration, C4N1 c4n1) {
        A02(context, c41681s6, loggingConfiguration, (C145286qN) AbstractC272018e.A05(49374), c4n1, this, null);
        if (this.A03 != null) {
            lifecycleOwner.getLifecycle().addObserver(this.A03.A08);
        }
        lifecycleOwner.getLifecycle().addObserver(this.A0B);
    }

    public void A0A(C62082rd c62082rd, LoggingConfiguration loggingConfiguration, C4N1 c4n1, Object obj) {
        A02(c62082rd.getContext(), null, loggingConfiguration, (C145286qN) AbstractC272018e.A05(49374), c4n1, this, obj);
        c62082rd.A1T(this.A03.A0A);
        c62082rd.A1T(this.A0D);
    }

    public void A0B(Object obj) {
        InterfaceC164817mo interfaceC164817mo = this.A04;
        if (interfaceC164817mo == null || this.A05 == null) {
            throw AnonymousClass001.A0P("Must have called DataFetchHelper.onCreate() before updating State");
        }
        if (!interfaceC164817mo.DHm("state_emitter_key", obj)) {
            throw AnonymousClass001.A0P("Configuration was not updated!");
        }
    }
}
