package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Platform;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.6qN */
/* loaded from: classes4.dex */
public final class C145286qN {
    public static final Handler A0K = new Handler(Looper.getMainLooper());
    public AbstractC52182Sx A00;
    public C44101wk A01;
    public C52082Sn A02;
    public Runnable A03;
    public String A04;
    public InterfaceC164137le A05;
    public LoggingConfiguration A06;
    public C144726pI A07;
    public final C145326qR A0B;
    public final C145336qS A0C;
    public final Runnable A0D;
    public final C02P A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final AtomicBoolean A0I;
    public final boolean A0J;
    public final C49N A09 = new AbstractC36456HTr() { // from class: X.5vE
        @Override // p000X.AbstractC36456HTr, p000X.C49N
        public void BrL(Activity activity) {
            this.A00.A0A(activity);
        }

        @Override // p000X.HTe, p000X.C4GX
        public void C03(Activity activity) {
            C145286qN c145286qN = this.A00;
            c145286qN.A07();
            c145286qN.A06();
        }

        @Override // p000X.HTe, p000X.C4GX
        public void CJK(Activity activity) {
            this.A00.A08();
        }

        @Override // p000X.HTe, p000X.C4GX
        public void CQZ(Activity activity) {
            this.A00.A09();
        }
    };
    public final C4GK A0A = new AbstractC90684La() { // from class: X.6qO
        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void Bon(Fragment fragment) {
            this.A00.A07();
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void C05(Fragment fragment) {
            this.A00.A06();
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK
        public void CJL(Fragment fragment) {
            this.A00.A08();
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK
        public void CQa(Fragment fragment) {
            this.A00.A09();
        }

        @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
        public void CU0(Fragment fragment, boolean z, boolean z2) {
            Integer num;
            C145286qN c145286qN = this.A00;
            ComponentTree componentTree = c145286qN.A0B.A01;
            if (componentTree == null || componentTree.A08 == null) {
                return;
            }
            if (z) {
                if (z2) {
                    return;
                } else {
                    num = C0RG.A00;
                }
            } else if (!z2) {
                return;
            } else {
                num = C0RG.A01;
            }
            C145286qN.A02(c145286qN, num);
        }
    };
    public final LifecycleObserver A08 = new LifecycleObserver() { // from class: X.6qP
        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy() {
            C145286qN c145286qN = this.A00;
            c145286qN.A07();
            c145286qN.A06();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public void onPause() {
            this.A00.A08();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public void onResume() {
            this.A00.A09();
        }
    };
    public final C0M4 A0H = new C271818c(16494);

    public C145286qN() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A0G = new C271918d(430);
        this.A0E = (C02P) C272118f.A01(131141);
        this.A0F = new C271818c(49378);
        this.A0I = new AtomicBoolean(false);
        this.A0D = new Runnable() { // from class: X.6qQ
            public static final String __redex_internal_original_name = "SectionsHelper$1";

            @Override // java.lang.Runnable
            public void run() {
                C52082Sn c52082Sn = this.A00.A02;
                if (c52082Sn != null) {
                    c52082Sn.A07(false);
                }
            }
        };
        this.A0B = new C145326qR();
        this.A0C = new C145336qS();
        this.A02 = new C52082Sn();
        this.A0J = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA00.A00.get())).Ac4(36314794596574028L);
    }

    public static AbstractC874845h A00(FbUserSession fbUserSession, C44101wk c44101wk, E7B e7b, C145286qN c145286qN) {
        LoggingConfiguration loggingConfiguration;
        if (!c145286qN.A03() || ((loggingConfiguration = c145286qN.A06) != null && loggingConfiguration.A06)) {
            return e7b.ALj(c44101wk);
        }
        C25638Bzq c25638Bzq = new C25638Bzq();
        c25638Bzq.A02 = fbUserSession;
        c25638Bzq.A04 = C18N.A0V(c145286qN.A0H);
        LoggingConfiguration loggingConfiguration2 = c145286qN.A06;
        c25638Bzq.A00 = loggingConfiguration2 == null ? -1 : loggingConfiguration2.A01;
        c25638Bzq.A05 = c145286qN.A03() ? loggingConfiguration2.A05 : null;
        c25638Bzq.A01 = loggingConfiguration2 == null ? 0 : loggingConfiguration2.A00;
        c25638Bzq.A03 = e7b;
        return c25638Bzq;
    }

    public static C2Sd A01(C1GB c1gb, C41681s6 c41681s6, E7B e7b, C145286qN c145286qN) {
        C2SX c2sx = new C2SX();
        C44261x0 c44261x0 = new C44261x0(C44241wy.A0F);
        c44261x0.A08 = false;
        c2sx.A00 = c44261x0.A00();
        C2SY c2syA00 = c2sx.A00();
        Context context = c41681s6.A0C;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2X(c145286qN.A02);
        C2SW c2sw = new C2SW();
        c2sw.A07 = c2syA00;
        c2SdA05.A2Y(c2sw.ACS());
        c2SdA05.A2R(c145286qN.A0C);
        BZ3 bz3A05 = C25470Bx8.A05(c41681s6);
        bz3A05.A2P(2132022091);
        EnumC41571rt enumC41571rt = EnumC41571rt.A1X;
        int iA00 = AbstractC41929Jru.A00(context, enumC41571rt);
        bz3A05.A01.A00 = ((AbstractC88894Cm) bz3A05).A02.A03(iA00);
        Runnable runnable = c145286qN.A0D;
        bz3A05.A01.A03 = runnable;
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0B = bz3A05.A2N();
        if (c1gb == null) {
            C1287364s c1287364sA05 = C1287264r.A05(c41681s6);
            c1287364sA05.A0D();
            c1gb = c1287364sA05.A01;
        }
        c2SdA05.A2U(c1gb);
        BZ3 bz3A052 = C25470Bx8.A05(c41681s6);
        bz3A052.A2P(2132023194);
        int iA002 = AbstractC41929Jru.A00(context, enumC41571rt);
        bz3A052.A01.A00 = ((AbstractC88894Cm) bz3A052).A02.A03(iA002);
        bz3A052.A01.A03 = runnable;
        c2sv.A0C = bz3A052.A2N();
        c2SdA05.A2W(A00(fbUserSessionA08, new C44101wk(c41681s6), e7b, c145286qN));
        c2sv.A0J = c145286qN.A00;
        c2sv.A0Q = c145286qN.A04;
        return c2SdA05;
    }

    @NeverInline
    public static void A02(C145286qN c145286qN, Integer num) {
        if (!AbstractC42311tU.A01()) {
            A0K.post(new RunnableC36010HBe(c145286qN, num));
        } else {
            ComponentTree componentTree = c145286qN.A0B.A01;
            (componentTree == null ? null : componentTree.A08).Bki(num);
        }
    }

    private boolean A03() {
        LoggingConfiguration loggingConfiguration = this.A06;
        return (loggingConfiguration == null || Platform.stringIsNullOrEmpty(loggingConfiguration.A05) || loggingConfiguration.A06) ? false : true;
    }

    public LithoView A04(C1GB c1gb) {
        LifecycleOwner lifecycleOwnerAw5;
        boolean z = this.A0J;
        C145326qR c145326qR = this.A0B;
        InterfaceC78153k7 c1071651o = z ? new C1071651o() : null;
        C41681s6 c41681s6 = c145326qR.A00;
        if (c41681s6 == null) {
            throw AnonymousClass001.A0P("Component context not initialized. Did you call onCreate()?");
        }
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gb, c41681s6);
        anonymousClass209A01.A05 = c1071651o;
        if ((c1071651o instanceof InterfaceC127355zJ) && (lifecycleOwnerAw5 = ((InterfaceC127355zJ) c1071651o).Aw5()) != null) {
            anonymousClass209A01.A02 = lifecycleOwnerAw5;
        }
        ComponentTree componentTreeA00 = anonymousClass209A01.A00();
        LithoView lithoView = new LithoView(c145326qR.A00);
        lithoView.A12(componentTreeA00);
        c145326qR.A02 = lithoView;
        c145326qR.A01 = componentTreeA00;
        return lithoView;
    }

    public C7KZ A05(C41681s6 c41681s6, E7B e7b, C112265Nr c112265Nr) {
        C2SY c2syA00 = new C2SX().A00();
        C2SW c2sw = new C2SW();
        c2sw.A07 = c2syA00;
        C51982Sb c51982SbACS = c2sw.ACS();
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(c41681s6.A0C, 65552));
        C38682IUx c38682IUx = new C38682IUx();
        C7KZ c7kz = new C7KZ(c38682IUx, c41681s6, 0, 0);
        c7kz.A03 = new String[]{"response", "section"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c7kz.A02 = bitSetA1D;
        c7kz.A01 = c38682IUx;
        c7kz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38682IUx.A0E = c112265Nr;
        bitSetA1D.set(0);
        c38682IUx.A0C = this.A02;
        c38682IUx.A0D = c51982SbACS;
        C145336qS c145336qS = this.A0C;
        if (c145336qS != null) {
            List listA0t = c38682IUx.A0H;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c38682IUx.A0H = listA0t;
            }
            listA0t.add(c145336qS);
        }
        BZ3 bz3A05 = C25470Bx8.A05(c41681s6);
        bz3A05.A2P(2132022091);
        Runnable runnable = this.A0D;
        C25470Bx8 c25470Bx8 = bz3A05.A01;
        c25470Bx8.A03 = runnable;
        c25470Bx8.A00 = 0;
        c7kz.A01.A06 = bz3A05.A2N();
        C1287364s c1287364sA05 = C1287264r.A05(c41681s6);
        c1287364sA05.A0D();
        C1287264r c1287264r = c1287364sA05.A01;
        c7kz.A01.A08 = c1287264r == null ? null : c1287264r.makeShallowCopy();
        BZ3 bz3A052 = C25470Bx8.A05(c41681s6);
        bz3A052.A2P(2132023194);
        bz3A052.A01.A00 = ((AbstractC88894Cm) bz3A052).A02.A08(R.attr._name_removed__res_0x7f0404fb, 0);
        Runnable runnable2 = this.A03;
        C25470Bx8 c25470Bx82 = bz3A052.A01;
        if (runnable2 != null) {
            c25470Bx82.A03 = runnable2;
            c25470Bx82.A04 = true;
        } else {
            c25470Bx82.A03 = runnable;
        }
        C25470Bx8 c25470Bx8A2N = bz3A052.A2N();
        c7kz.A01.A07 = c25470Bx8A2N == null ? null : c25470Bx8A2N.makeShallowCopy();
        C44101wk c44101wk = this.A01;
        if (c44101wk == null) {
            c44101wk = new C44101wk(c41681s6);
        }
        AbstractC874845h abstractC874845hA00 = A00(fbUserSessionA08, c44101wk, e7b, this);
        C38682IUx c38682IUx2 = c7kz.A01;
        c38682IUx2.A0B = abstractC874845hA00;
        c7kz.A02.set(1);
        c38682IUx2.A0A = this.A00;
        c38682IUx2.A02 = -1;
        c38682IUx2.A0G = this.A04;
        return c7kz;
    }

    public void A06() {
        this.A0B.A00 = null;
        if (A03()) {
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A0H.get();
            LoggingConfiguration loggingConfiguration = this.A06;
            quickPerformanceLogger.markerDrop(loggingConfiguration.A01, loggingConfiguration.A00);
        }
        this.A02 = null;
        this.A06 = null;
        this.A01 = null;
    }

    public void A07() {
        synchronized (this) {
            C145326qR c145326qR = this.A0B;
            ComponentTree componentTree = c145326qR.A01;
            if (componentTree != null && componentTree.A08 != null) {
                A02(this, C0RG.A0C);
            }
            LithoView lithoView = c145326qR.A02;
            if (lithoView != null) {
                lithoView.A0y();
            }
            c145326qR.A02 = null;
            c145326qR.A01 = null;
        }
        InterfaceC164137le interfaceC164137le = this.A05;
        if (interfaceC164137le != null) {
            interfaceC164137le.disable();
            this.A05 = null;
        }
    }

    public void A08() {
        InterfaceC164137le interfaceC164137le = this.A05;
        if (interfaceC164137le != null) {
            interfaceC164137le.disable();
        }
        synchronized (this) {
            ComponentTree componentTree = this.A0B.A01;
            if (componentTree != null && componentTree.A08 != null) {
                A02(this, C0RG.A01);
            }
        }
    }

    public void A09() {
        synchronized (this) {
            ComponentTree componentTree = this.A0B.A01;
            if (componentTree != null && componentTree.A08 != null) {
                A02(this, C0RG.A00);
            }
        }
    }

    @NeverInline
    public void A0A(Context context) {
        if (context == null) {
            C18960nH.A0G("SectionsHelper", "Must use a non-null Context to initialize the component context.");
        } else {
            A0C(new C41681s6(context));
        }
    }

    public void A0B(InterfaceC140006gt interfaceC140006gt) {
        if (interfaceC140006gt == null || interfaceC140006gt.getMarkerId() == 196685) {
            return;
        }
        AtomicBoolean atomicBoolean = this.A0I;
        if (atomicBoolean.get()) {
            return;
        }
        this.A00 = ((HTL) this.A0G.get()).A0D(interfaceC140006gt);
        atomicBoolean.set(true);
    }

    public void A0C(C41681s6 c41681s6) {
        this.A0B.A00 = c41681s6;
        this.A01 = new C44101wk(c41681s6);
        if (this.A02 == null) {
            this.A02 = new C52082Sn();
        }
        if (this.A0E == C02P.A0D) {
            Object objA05 = AbstractC272018e.A05(115048);
            C145336qS c145336qS = this.A0C;
            ArrayList arrayListA0u = c145336qS.A00;
            if (arrayListA0u == null) {
                arrayListA0u = AnonymousClass001.A0u(2);
                c145336qS.A00 = arrayListA0u;
            }
            arrayListA0u.add(objA05);
        }
    }

    public void A0D(LoggingConfiguration loggingConfiguration) {
        if (this.A01 != null) {
            this.A06 = loggingConfiguration;
            if (!Platform.stringIsNullOrEmpty(loggingConfiguration.A03)) {
                C145596qx c145596qx = (C145596qx) this.A0F.get();
                Context context = this.A01.A0C;
                LoggingConfiguration loggingConfiguration2 = this.A06;
                InterfaceC164137le interfaceC164137leA00 = c145596qx.A00(context, loggingConfiguration2.A03, 15990790, loggingConfiguration2.A07);
                this.A05 = interfaceC164137leA00;
                C144726pI c144726pI = new C144726pI(interfaceC164137leA00, true);
                this.A07 = c144726pI;
                C145336qS c145336qS = this.A0C;
                ArrayList arrayList = c145336qS.A00;
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                    c145336qS.A00 = arrayList;
                }
                arrayList.add(c144726pI);
            }
            if (A03() && this.A06.A00 == 0) {
                C0M4 c0m4 = this.A0H;
                ((QuickPerformanceLogger) c0m4.get()).markerStart(this.A06.A01);
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
                LoggingConfiguration loggingConfiguration3 = this.A06;
                quickPerformanceLogger.markerTag(loggingConfiguration3.A01, loggingConfiguration3.A05);
            }
            this.A04 = this.A06.A04;
        }
    }
}
