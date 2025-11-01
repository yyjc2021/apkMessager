package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.draggableview.DraggableViewContainer;
import com.facebook.common.util.TriState;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaginginblue.mtv.threadview.initparams.MibThreadInitParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListDataFetchStart;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnFrameDrawn;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewEnd;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerCreateViewStart;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.6oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144316oc implements InterfaceC21955AdE {
    public static final int A18 = View.generateViewId();
    public int A00;
    public View A01;
    public View A02;
    public View A03;
    public FrameLayout A04;
    public DraggableViewContainer A05;
    public LithoView A06;
    public LithoView A07;
    public LithoView A08;
    public LithoView A09;
    public C27793D4m A0A;
    public TCX A0B;
    public C3Iq A0C;
    public C52794PtU A0D;
    public C53898QiE A0E;
    public InterfaceC30152EAm A0F;
    public EB6 A0G;
    public C143526nJ A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public final Context A0L;
    public final Bundle A0M;
    public final AbstractC10740Re A0N;
    public final LifecycleOwner A0O;
    public final FbUserSession A0P;
    public final C62082rd A0Q;
    public final AbstractC90674Kz A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C41681s6 A0Z;
    public final InterfaceC76503fR A0a;
    public final ThreadKey A0b;
    public final C144406om A0c;
    public final C23195Ayn A0d;
    public final C144386ok A0e;
    public final C144346og A0f;
    public final C144366oi A0g;
    public final C144376oj A0h;
    public final ThreadViewAiBotParamsMetadata A0i;
    public final C141166iz A0j;
    public final AbstractC1727184t A0k;
    public final C6BA A0l;
    public final EnumC28021Bz A0m;
    public final C144526oy A0n;
    public final C137236bs A0o;
    public final C143526nJ A0p;
    public final InterfaceC875945w A0q;
    public final HeterogeneousMap A0r;
    public final C143536nK A0s;
    public final InterfaceC164637mW A0t;
    public final MailboxThreadSourceKey A0u;
    public final C143636nW A0v;
    public final InterfaceC90084Ig A0w;
    public final String A0x;
    public final List A0y;
    public final C0K4 A0z;
    public final C0K4 A10;
    public final C0K4 A11;
    public final C0K4 A12;
    public final boolean A13;
    public final boolean A14;
    public final C273418w A15;
    public final InterfaceC30161EAv A16;
    public final C143856ns A17;

    /* JADX WARN: Removed duplicated region for block: B:50:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03c7  */
    /* JADX WARN: Type inference failed for: r0v94, types: [X.6oj] */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.6om] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C144316oc(Context context, Bundle bundle, AbstractC10740Re abstractC10740Re, LifecycleOwner lifecycleOwner, final FbUserSession fbUserSession, final C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, final ThreadKey threadKey, InterfaceC30161EAv interfaceC30161EAv, AbstractC1727184t abstractC1727184t, C6BA c6ba, EnumC28021Bz enumC28021Bz, C143856ns c143856ns, C137236bs c137236bs, C143526nJ c143526nJ, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap, C143536nK c143536nK, final InterfaceC164637mW interfaceC164637mW, MailboxThreadSourceKey mailboxThreadSourceKey, C143636nW c143636nW, InterfaceC90084Ig interfaceC90084Ig) {
        boolean z;
        String str;
        boolean z2;
        InterfaceC76503fR interfaceC76503fRA03;
        C74E c74e;
        boolean z3;
        boolean z4;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata;
        C24750yX.A0G(c143536nK, 3);
        C24750yX.A0G(c6ba, 5);
        C24750yX.A0G(lifecycleOwner, 7);
        C24750yX.A0G(mailboxThreadSourceKey, 11);
        C24750yX.A0G(c143526nJ, 12);
        C24750yX.A0G(interfaceC875945w, 18);
        C24750yX.A0G(heterogeneousMap, 19);
        C24750yX.A0G(abstractC90674Kz, 20);
        this.A17 = c143856ns;
        this.A0L = context;
        this.A0s = c143536nK;
        this.A0o = c137236bs;
        this.A0l = c6ba;
        this.A0Q = c62082rd;
        this.A0O = lifecycleOwner;
        this.A0P = fbUserSession;
        this.A0w = interfaceC90084Ig;
        this.A0b = threadKey;
        this.A0u = mailboxThreadSourceKey;
        this.A0p = c143526nJ;
        this.A0t = interfaceC164637mW;
        this.A0v = c143636nW;
        this.A16 = interfaceC30161EAv;
        this.A0k = abstractC1727184t;
        this.A0m = enumC28021Bz;
        this.A0q = interfaceC875945w;
        this.A0r = heterogeneousMap;
        this.A0R = abstractC90674Kz;
        this.A0M = bundle;
        this.A0N = abstractC10740Re;
        C41681s6 c41681s6A00 = AbstractC144326od.A00(context);
        this.A0Z = c41681s6A00;
        this.A15 = C273518x.A00(67762);
        this.A0S = C273518x.A00(67782);
        this.A0W = C273318u.A00(82908);
        this.A0Y = C273318u.A01(context, 66203);
        this.A0X = C273318u.A00(100210);
        AnonymousClass289 anonymousClass289 = MibThreadInitParamsMetadata.A0Q;
        MibThreadInitParamsMetadata mibThreadInitParamsMetadata = (MibThreadInitParamsMetadata) heterogeneousMap.A00(anonymousClass289);
        this.A0x = mibThreadInitParamsMetadata != null ? mibThreadInitParamsMetadata.A06 : null;
        this.A10 = AnonymousClass016.A01(new C186648qN(this, 18));
        this.A0U = C273518x.A00(82938);
        AnonymousClass289 anonymousClass2892 = ThreadViewAiBotParamsMetadata.A10;
        this.A0i = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
        Integer num = C0RG.A01;
        this.A12 = AnonymousClass016.A00(num, new C186648qN(this, 20));
        MibThreadInitParamsMetadata mibThreadInitParamsMetadata2 = (MibThreadInitParamsMetadata) this.A0r.A00(anonymousClass289);
        boolean z5 = mibThreadInitParamsMetadata2 != null ? mibThreadInitParamsMetadata2.A0J : false;
        if (((C40501pk) this.A0S.A00.get()).A0A(this.A0P, String.valueOf(this.A0b.A0w())) || (this.A0b.A1G() && z5)) {
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) this.A0r.A00(anonymousClass2892);
            String str2 = threadViewAiBotParamsMetadata2 != null ? threadViewAiBotParamsMetadata2.A0F : null;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata3 = (ThreadViewAiBotParamsMetadata) this.A0r.A00(anonymousClass2892);
            String str3 = threadViewAiBotParamsMetadata3 != null ? threadViewAiBotParamsMetadata3.A0E : null;
            MibThreadInitParamsMetadata mibThreadInitParamsMetadata3 = (MibThreadInitParamsMetadata) this.A0r.A00(anonymousClass289);
            boolean z6 = mibThreadInitParamsMetadata3 != null ? mibThreadInitParamsMetadata3.A0P : false;
            this.A0S.A00.get();
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323964355499065L);
            Context context2 = this.A0L;
            AbstractC90674Kz abstractC90674Kz2 = this.A0R;
            FbUserSession fbUserSession2 = this.A0P;
            C62082rd c62082rd2 = this.A0Q;
            InterfaceC90084Ig interfaceC90084Ig2 = this.A0w;
            MailboxThreadSourceKey mailboxThreadSourceKey2 = this.A0u;
            EnumC28021Bz enumC28021Bz2 = this.A0m;
            boolean zA09 = A09(this);
            C143526nJ c143526nJ2 = this.A0p;
            InterfaceC30161EAv interfaceC30161EAv2 = this.A16;
            InterfaceC164637mW interfaceC164637mW2 = this.A0t;
            String str4 = this.A0x;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata4 = this.A0i;
            if (threadViewAiBotParamsMetadata4 != null) {
                z = threadViewAiBotParamsMetadata4.A0N;
                str = threadViewAiBotParamsMetadata4.A0D;
                z2 = threadViewAiBotParamsMetadata4.A0f;
            } else {
                z = true;
                str = null;
                z2 = true;
            }
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata5 = (ThreadViewAiBotParamsMetadata) this.A0r.A00(anonymousClass2892);
            String str5 = threadViewAiBotParamsMetadata5 != null ? threadViewAiBotParamsMetadata5.A07 : null;
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata6 = (ThreadViewAiBotParamsMetadata) this.A0r.A00(anonymousClass2892);
            String str6 = threadViewAiBotParamsMetadata6 != null ? threadViewAiBotParamsMetadata6.A09 : null;
            C186648qN c186648qN = new C186648qN(this, 16);
            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata7 = this.A0i;
            interfaceC76503fRA03 = A03(context2, fbUserSession2, c62082rd2, abstractC90674Kz2, interfaceC30161EAv2, enumC28021Bz2, (threadViewAiBotParamsMetadata7 == null || (c74e = threadViewAiBotParamsMetadata7.A00) == null) ? C74E.A02 : c74e, c143526nJ2, interfaceC164637mW2, mailboxThreadSourceKey2, interfaceC90084Ig2, str4, str2, str3, str, str5, str6, c186648qN, zA09, z, z2, z6, zAc4);
        } else {
            interfaceC76503fRA03 = null;
        }
        this.A0a = interfaceC76503fRA03;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata8 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892);
        this.A0d = (threadViewAiBotParamsMetadata8 == null || !threadViewAiBotParamsMetadata8.A0Q || (threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass2892)) == null || threadViewAiBotParamsMetadata.A0g) ? null : new C23195Ayn(context, interfaceC30161EAv);
        this.A0f = new C144346og(context);
        this.A0T = C273318u.A00(82617);
        this.A0y = new ArrayList();
        this.A0g = new C144366oi(this);
        this.A0h = new InterfaceC55863RrH() { // from class: X.6oj
            @Override // p000X.InterfaceC55863RrH
            public void CB0(int i) {
            }

            @Override // p000X.InterfaceC55863RrH
            public void CB8(boolean z7, int i) {
                C144316oc c144316oc = this.A00;
                int i2 = C144316oc.A18;
                ((C144576p3) c144316oc.A11.getValue()).A00(z7);
                if (z7 && i > 0) {
                    c144316oc.A00 = i;
                }
                if (c144316oc.A0J != z7) {
                    c144316oc.A0J = z7;
                    C143526nJ c143526nJ3 = c144316oc.A0H;
                    if (c143526nJ3 != null) {
                        c143526nJ3.ARc(new UpdateSoftInput(z7, c144316oc.A00));
                    }
                }
            }

            @Override // p000X.InterfaceC55863RrH
            public void CLr(boolean z7) {
                C144316oc c144316oc = this.A00;
                int i = C144316oc.A18;
                C27793D4m c27793D4m = c144316oc.A0A;
                if (c27793D4m == null || !z7) {
                    return;
                }
                C27793D4m.A00(c27793D4m, 0L);
            }
        };
        Context context3 = c41681s6A00.A0C;
        C24750yX.A0C(context3);
        this.A0e = new C144386ok(context3, interfaceC90084Ig.BjJ(), fbUserSession, c62082rd, threadKey, c143526nJ, interfaceC164637mW);
        final InterfaceC144396ol interfaceC144396ol = (InterfaceC144396ol) interfaceC76503fRA03;
        this.A0c = new EA0(fbUserSession, c62082rd, threadKey, interfaceC144396ol, interfaceC164637mW) { // from class: X.6om
            public final FbUserSession A00;
            public final C62082rd A01;
            public final ThreadKey A02;
            public final InterfaceC144396ol A03;
            public final InterfaceC164637mW A04;

            {
                this.A00 = fbUserSession;
                this.A01 = c62082rd;
                this.A02 = threadKey;
                this.A04 = interfaceC164637mW;
                this.A03 = interfaceC144396ol;
            }

            @Override // p000X.EA0
            public void BsJ(View view, String str7, int i) {
                InterfaceC164637mW interfaceC164637mW3;
                ThreadKey threadKey2;
                String str8;
                int i2;
                C24750yX.A0G(view, 1);
                C62082rd c62082rd3 = this.A01;
                if (c62082rd3.getContext() != null) {
                    if (i == 6) {
                        this.A04.BdV(c62082rd3, this.A02, AbstractC36434HSp.A00(111));
                        InterfaceC144396ol interfaceC144396ol2 = this.A03;
                        if (interfaceC144396ol2 != null) {
                            interfaceC144396ol2.CFQ();
                            return;
                        }
                        return;
                    }
                    if (i == 32) {
                        this.A04.BdV(c62082rd3, this.A02, ECE.A00(213));
                        InterfaceC144396ol interfaceC144396ol3 = this.A03;
                        if (interfaceC144396ol3 != null) {
                            interfaceC144396ol3.CFP();
                            return;
                        }
                        return;
                    }
                    if (i == 41) {
                        Context context4 = c62082rd3.getContext();
                        if (context4 != null) {
                            ((Fg1) C28231Dh.A01(context4, 99832)).A00(this.A00, this.A02);
                            return;
                        }
                        return;
                    }
                    if (i == 42) {
                        try {
                            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                            if (interfaceC875145mA00.Baj()) {
                                interfaceC875145mA00.DA6(new B3c(), C0RG.A01, AbstractC22351AkC.A00(362));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            C18960nH.A0H("ThreadActionsHandler", "Failed to launch MetaAiThreadingHistoryFragment", e);
                            return;
                        }
                    }
                    switch (i) {
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            interfaceC164637mW3 = this.A04;
                            threadKey2 = this.A02;
                            str8 = null;
                            i2 = 1024;
                            break;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            interfaceC164637mW3 = this.A04;
                            threadKey2 = this.A02;
                            str8 = null;
                            i2 = 1009;
                            break;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            InterfaceC144396ol interfaceC144396ol4 = this.A03;
                            if (interfaceC144396ol4 != null) {
                                interfaceC144396ol4.Bpz();
                                return;
                            }
                            return;
                        default:
                            C18960nH.A0P("ThreadActionsHandler", "Unsupported TitleBar button id: %s", AnonymousClass001.A1Z(i));
                            return;
                    }
                    interfaceC164637mW3.BdU(c62082rd3, threadKey2, str8, i2, true);
                }
            }

            @Override // p000X.EA0
            public /* synthetic */ void CDQ(int i) {
            }
        };
        AbstractC272018e.A05(66178);
        C273318u.A00(68976).A00.get();
        C41681s6 c41681s6 = this.A0Z;
        C143856ns c143856ns2 = this.A17;
        C62082rd c62082rd3 = this.A0Q;
        Context context4 = this.A0L;
        C120465m2 c120465m2 = new C120465m2();
        ((C4N1) c120465m2).A00 = context4.getApplicationContext();
        BitSet bitSet = new BitSet(3);
        bitSet.clear();
        c120465m2.A02 = this.A0u;
        bitSet.set(0);
        c120465m2.A00 = C1CL.A02(this.A0P);
        bitSet.set(2);
        c120465m2.A01 = this.A0r;
        bitSet.set(1);
        AbstractC120205lZ.A00(bitSet, new String[]{"dataKey", "threadInitParams", "viewerContext"}, 3);
        final C144386ok c144386ok = this.A0e;
        ThreadKey threadKey2 = this.A0b;
        final FbUserSession fbUserSession3 = this.A0P;
        C62082rd c62082rd4 = this.A0Q;
        InterfaceC90084Ig interfaceC90084Ig3 = this.A0w;
        C24750yX.A0G(c144386ok, 0);
        C112945Re c112945Re = new C112945Re();
        C112955Rf c112955Rf = new C112955Rf();
        c112955Rf.A00(new C144436op(), AbstractC159277dN.class, new C2YB[0]);
        c112955Rf.A00(new C2YB(fbUserSession3) { // from class: X.6oq
            public final FbUserSession A00;

            {
                this.A00 = fbUserSession3;
            }

            @Override // p000X.C2YB
            public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s62, Object obj, Object obj2) {
                AbstractC159267dM abstractC159267dM = (AbstractC159267dM) obj;
                C24750yX.A0G(abstractC159267dM, 1);
                FbUserSession fbUserSession4 = this.A00;
                C174088Ay c174088Ay = abstractC159267dM.A00;
                long j = C24902BnH.A02;
                C24750yX.A0G(c174088Ay, 2);
                C24902BnH c24902BnH = new C24902BnH();
                c24902BnH.A00 = fbUserSession4;
                c24902BnH.A01 = c174088Ay;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24902BnH;
            }
        }, AbstractC159267dM.class, new C2YB[0]);
        c112955Rf.A00(new C144456or(c62082rd4, interfaceC90084Ig3.BjJ(), fbUserSession3, threadKey2, c144386ok), AbstractC159287dO.class, new C2YB(c144386ok) { // from class: X.6os
            public final InterfaceC22212Ahp A00;

            {
                this.A00 = c144386ok;
            }

            @Override // p000X.C2YB
            public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s62, Object obj, Object obj2) {
                AbstractC159287dO abstractC159287dO = (AbstractC159287dO) obj;
                boolean zA0V = C24750yX.A0V(c41681s62, abstractC159287dO);
                if (abstractC159287dO.A01.A00 != 0) {
                    return null;
                }
                FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s62);
                MigColorScheme migColorScheme = abstractC159287dO.A00;
                InterfaceC22212Ahp interfaceC22212Ahp = this.A00;
                C142566lf c142566lf = abstractC159287dO.A01;
                C18O.A1L(fbUserSessionA09, zA0V ? 1 : 0, c142566lf);
                C24330Be3 c24330Be3 = new C24330Be3();
                c24330Be3.A00 = fbUserSessionA09;
                c24330Be3.A02 = migColorScheme;
                c24330Be3.A03 = c142566lf;
                c24330Be3.A01 = interfaceC22212Ahp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24330Be3;
            }
        });
        c112955Rf.A00(new C144476ot(c144386ok), DWN.class, new C2YB[0]);
        c112955Rf.A00 = new C112965Rg();
        c112945Re.A01 = new C112975Rh(c112955Rf);
        final C06A c06a = new C06A(0);
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) new C144486ou(), (Object) new C144496ov(), (Object) new C4EP(c144386ok) { // from class: X.6ow
            public final InterfaceC22212Ahp A00;

            {
                this.A00 = c144386ok;
            }

            @Override // p000X.C4EP
            public /* bridge */ /* synthetic */ C1GB ANH(C1GB c1gb, C41681s6 c41681s62, Object obj, Object obj2) {
                InterfaceC161587hM interfaceC161587hM = (InterfaceC161587hM) obj;
                C18P.A1I(c1gb, interfaceC161587hM);
                if (!(interfaceC161587hM instanceof AbstractC159287dO)) {
                    return c1gb;
                }
                C142566lf c142566lf = ((AbstractC159287dO) interfaceC161587hM).A01;
                int i = c142566lf.A01;
                HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
                C24750yX.A0C(heterogeneousMapA00);
                return new C24951Bo4(c1gb, this.A00, heterogeneousMapA00, i);
            }
        });
        C24750yX.A0C(immutableListM413of);
        c06a.put(C144466os.class, immutableListM413of);
        final ImmutableList immutableListM412of = ImmutableList.m412of((Object) new C144486ou(), (Object) new C144496ov());
        C24750yX.A0C(immutableListM412of);
        c112945Re.A00 = new InterfaceC88934Cs(c06a, immutableListM412of) { // from class: X.6ox
            public final List A00;
            public final Map A01;

            {
                this.A00 = new ArrayList(immutableListM412of);
                this.A01 = new C06A(c06a);
            }

            @Override // p000X.InterfaceC88934Cs
            public List AWe(C2YB c2yb, Object obj) {
                List list = (List) this.A01.get(c2yb.getClass());
                return list == null ? this.A00 : list;
            }
        };
        this.A0n = new C144526oy(this.A0P, c62082rd3, c41681s6, this.A0b, c120465m2, c143856ns2, new C2YN(c112945Re));
        this.A0j = (C141166iz) C1C7.A02(null, fbUserSession, 68022);
        C273418w c273418wA00 = C273318u.A00(67730);
        this.A0V = c273418wA00;
        boolean zA1S = threadKey.A1S();
        if (!zA1S) {
            z3 = threadKey.A19() ? false : true;
        }
        this.A14 = z3;
        if (ThreadKey.A0Y(threadKey) || zA1S) {
            z4 = ((C144596p5) c273418wA00.A00.get()).BZK(context) ? false : true;
        }
        this.A13 = z4;
        this.A0z = AnonymousClass016.A00(num, new C186648qN(this, 17));
        this.A11 = AnonymousClass016.A01(new C186648qN(this, 19));
    }

    public static final int A00(C144316oc c144316oc) {
        Resources resources = c144316oc.A0L.getResources();
        float f = resources.getConfiguration().smallestScreenWidthDp;
        if (f < 320.0f) {
            return -1;
        }
        float f2 = f * 0.32f;
        return AbstractC81593qX.A04(resources, 200.0f > f2 ? f2 : 200.0f);
    }

    public static final LithoView A01(C144316oc c144316oc) {
        C1GB c479929i;
        int iA03 = AbstractC81593qX.A03(C18N.A0F(c144316oc.A0L));
        float fA00 = A00(c144316oc);
        A02(c144316oc);
        int iAkJ = (int) (fA00 / ((float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37165477294703256L)));
        if (iAkJ > 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(iA03, iAkJ, iA03, 0);
            C1731786q c1731786q = (C1731786q) c144316oc.A10.getValue();
            if (c1731786q != null) {
                Context contextRequireContext = c144316oc.A0Q.requireContext();
                BTN btn = new BTN((List) null, 3, 11);
                if (btn.A01) {
                    C22382Aki c22382Aki = new C22382Aki(c1731786q, 46);
                    C195469Jt c195469Jt = new C195469Jt();
                    c195469Jt.A00 = btn;
                    c195469Jt.A01 = c22382Aki;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c479929i = c195469Jt;
                } else {
                    c479929i = new C479929i();
                }
                LithoView lithoViewA01 = LithoView.A01(contextRequireContext, c479929i);
                c1731786q.A01 = lithoViewA01;
                C24750yX.A0F(lithoViewA01);
                lithoViewA01.setLayoutParams(layoutParams);
                c144316oc.A0y.add(lithoViewA01);
                return lithoViewA01;
            }
        }
        return null;
    }

    public static final C34781ei A02(C144316oc c144316oc) {
        return (C34781ei) c144316oc.A15.A00.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC76503fR A03(Context context, FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, InterfaceC30161EAv interfaceC30161EAv, EnumC28021Bz enumC28021Bz, C74E c74e, C143526nJ c143526nJ, InterfaceC164637mW interfaceC164637mW, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC90084Ig interfaceC90084Ig, String str, String str2, String str3, String str4, String str5, String str6, Function0 function0, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C28358DWb c28358DWb;
        C28358DWb c28358DWb2;
        C24750yX.A0G(c74e, 20);
        BRO bro = new BRO();
        bro.A00 = enumC28021Bz;
        bro.A09 = z;
        bro.A07 = str;
        bro.A06 = str2;
        bro.A05 = str3;
        bro.A08 = z2;
        bro.A04 = str4;
        bro.A0B = z3;
        bro.A02 = str5;
        bro.A03 = str6;
        bro.A01 = c74e;
        bro.A0A = z4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (str5 != null) {
            C28357DWa c28357DWa = new C28357DWa();
            c28357DWa.A00 = context;
            c28357DWa.A06 = abstractC90674Kz;
            c28357DWa.A04 = fbUserSession;
            c28357DWa.A05 = c62082rd;
            c28357DWa.A0K = interfaceC90084Ig;
            c28357DWa.A0J = mailboxThreadSourceKey;
            c28357DWa.A0I = c143526nJ;
            c28357DWa.A0G = interfaceC30161EAv;
            c28357DWa.A0P = function0;
            c28357DWa.A0E = bro;
            c28357DWa.A0F = mailboxThreadSourceKey.A00;
            Integer num = C0RG.A0C;
            c28357DWa.A0N = A05(num, c28357DWa, 26);
            c28357DWa.A0B = AbstractC29061Hl.A00(context, fbUserSession, 82700);
            c28357DWa.A0D = AbstractC29061Hl.A00(context, fbUserSession, 66035);
            c28357DWa.A0M = A05(num, c28357DWa, 25);
            c28357DWa.A0O = A05(num, c28357DWa, 27);
            c28357DWa.A0C = C273518x.A00(81928);
            c28357DWa.A07 = C273318u.A00(69308);
            c28357DWa.A09 = C273518x.A00(67782);
            c28357DWa.A0A = AbstractC93734aB.A0Y();
            c28357DWa.A08 = C273518x.A00(68515);
            c28357DWa.A0L = new CHH(c28357DWa, 2);
            c28357DWa.A0H = C74E.A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28358DWb2 = c28357DWa;
        } else {
            if (z5) {
                DWZ dwz = new DWZ();
                dwz.A00 = context;
                dwz.A06 = abstractC90674Kz;
                dwz.A04 = fbUserSession;
                dwz.A05 = c62082rd;
                dwz.A0M = interfaceC90084Ig;
                dwz.A0L = mailboxThreadSourceKey;
                dwz.A0J = c143526nJ;
                dwz.A0G = interfaceC30161EAv;
                dwz.A0K = interfaceC164637mW;
                dwz.A0R = function0;
                dwz.A0E = bro;
                dwz.A0F = mailboxThreadSourceKey.A00;
                Integer num2 = C0RG.A0C;
                dwz.A0P = A05(num2, dwz, 21);
                dwz.A0B = AbstractC29061Hl.A02(fbUserSession, 82700);
                dwz.A0D = AbstractC29061Hl.A02(fbUserSession, 66035);
                dwz.A0O = A05(num2, dwz, 20);
                dwz.A0Q = A05(num2, dwz, 22);
                dwz.A0C = C273518x.A00(81928);
                dwz.A0H = (C22693Apt) C1C7.A05(fbUserSession, 82420);
                dwz.A07 = C273318u.A00(69308);
                dwz.A09 = C273518x.A00(67782);
                dwz.A0A = AbstractC93734aB.A0Y();
                dwz.A08 = C273518x.A00(68515);
                dwz.A0N = new CHH(dwz, 1);
                dwz.A0I = C74E.A02;
                c28358DWb = dwz;
            } else {
                C28358DWb c28358DWb3 = new C28358DWb();
                c28358DWb3.A00 = context;
                c28358DWb3.A06 = abstractC90674Kz;
                c28358DWb3.A04 = fbUserSession;
                c28358DWb3.A05 = c62082rd;
                c28358DWb3.A0M = interfaceC90084Ig;
                c28358DWb3.A0L = mailboxThreadSourceKey;
                c28358DWb3.A0J = c143526nJ;
                c28358DWb3.A0G = interfaceC30161EAv;
                c28358DWb3.A0K = interfaceC164637mW;
                c28358DWb3.A0R = function0;
                c28358DWb3.A0E = bro;
                c28358DWb3.A0F = mailboxThreadSourceKey.A00;
                Integer num3 = C0RG.A0C;
                c28358DWb3.A0P = A05(num3, c28358DWb3, 17);
                c28358DWb3.A0B = AbstractC29061Hl.A02(fbUserSession, 82700);
                c28358DWb3.A0D = AbstractC29061Hl.A02(fbUserSession, 66035);
                c28358DWb3.A0O = A05(num3, c28358DWb3, 16);
                c28358DWb3.A0Q = A05(num3, c28358DWb3, 18);
                c28358DWb3.A0C = C273518x.A00(81928);
                c28358DWb3.A0H = (C22693Apt) C1C7.A05(fbUserSession, 82420);
                c28358DWb3.A07 = C273318u.A00(69308);
                c28358DWb3.A09 = C273518x.A00(67782);
                c28358DWb3.A0A = AbstractC93734aB.A0Y();
                c28358DWb3.A08 = C273518x.A00(68515);
                c28358DWb3.A0N = new CHH(c28358DWb3, 0);
                c28358DWb3.A0I = C74E.A02;
                c28358DWb = c28358DWb3;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28358DWb2 = c28358DWb;
        }
        return c28358DWb2;
    }

    public static final String A04(Integer num) {
        if (num == null) {
            return "thread_header";
        }
        int iIntValue = num.intValue();
        return iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? iIntValue == 4 ? AbstractC36434HSp.A00(282) : "thread_header" : "bottom_left" : "top_right" : "top_left";
    }

    public static C0K4 A05(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22392Aks(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C03R A06(C144316oc c144316oc) {
        boolean z;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) c144316oc.A0r.A00(ThreadViewAiBotParamsMetadata.A10);
        boolean z2 = false;
        if (threadViewAiBotParamsMetadata != null && threadViewAiBotParamsMetadata.A0P) {
            z2 = true;
        }
        final C144576p3 c144576p3 = (C144576p3) c144316oc.A11.getValue();
        C02M.A05("MessagesContainerViewCreator.createView", 77391710);
        try {
            C02M.A05("MessagesContainerViewComponentCreator_DataFetchHelper#onCreate", -1420140369);
            C0M4 c0m4 = c144576p3.A0C.A00;
            C112185Nj c112185Nj = (C112185Nj) c0m4.get();
            ThreadKey threadKey = c144576p3.A0E;
            c112185Nj.A02(threadKey, "msys_thread_view_fetch_on_view_create_start", threadKey.A0z().hashCode());
            C25W.A01(null, new MessageListDataFetchStart(threadKey, threadKey.A0z().hashCode()));
            C25W.A01(null, new MessagesContainerCreateViewStart(threadKey.A0z().hashCode()));
            C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagescontainer.MessagesContainerCreateViewStart(threadKey));
            FbUserSession fbUserSession = c144576p3.A07;
            C1CO.A08();
            try {
                c144576p3.A0A.A00.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549195811434L)) {
                    z = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325549196532334L) ? false : true;
                }
                String str = "lithoView";
                if (((Boolean) c144576p3.A0H.getValue()).booleanValue()) {
                    NQ2 nq2 = c144576p3.A02;
                    if (nq2 == null) {
                        str = "surfaceHelper";
                    } else {
                        LithoView lithoViewA0A = nq2.A0A(c144576p3.A05);
                        c144576p3.A00 = lithoViewA0A;
                        if (z) {
                            if (lithoViewA0A != null) {
                                ComponentTree componentTree = lithoViewA0A.A00;
                                if (componentTree == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                componentTree.A0R((C6F5) ((C1723583c) C272118f.A01(68568)).A00.getValue());
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                LithoView lithoView = new LithoView(c144576p3.A0D);
                c144576p3.A00 = lithoView;
                C144586p4 c144586p4 = c144576p3.A0F;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (!mobileConfigUnsafeContext.Ac4(36323255681962097L)) {
                    boolean z3 = mobileConfigUnsafeContext.Ac4(36320678704464606L);
                    final C145996rf c145996rf = new C145996rf(lithoView, c144586p4, z3, z);
                    C62082rd c62082rd = c144576p3.A08;
                    Context context = c144576p3.A05;
                    final InterfaceC164817mo interfaceC164817moA01 = AbstractC145366qZ.A01(context, C120185lX.A00(context, C1CL.A02(fbUserSession), c144576p3.A0G));
                    C24750yX.A0C(interfaceC164817moA01);
                    c62082rd.getLifecycle().addObserver(new C187338rb(interfaceC164817moA01, 2));
                    c144576p3.A01 = interfaceC164817moA01;
                    c62082rd.getLifecycle().addObserver(new DefaultLifecycleObserver(c145996rf, interfaceC164817moA01) { // from class: X.6rn
                        public final InterfaceC163837l8 A00;
                        public final InterfaceC164817mo A01;

                        {
                            this.A01 = interfaceC164817moA01;
                            this.A00 = c145996rf;
                        }

                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public void onCreate(LifecycleOwner lifecycleOwner) {
                            this.A01.D1s(this.A00);
                        }

                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public void onDestroy(LifecycleOwner lifecycleOwner) {
                            this.A01.Cp7(this.A00);
                        }

                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                        }

                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                        }

                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                        }

                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                        public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                        }
                    });
                }
                c144576p3.A08.getLifecycle().addObserver(new C187338rb(c144576p3, 0));
                ((C112185Nj) c0m4.get()).A02(threadKey, "msys_thread_view_fetch_on_view_create_end", threadKey.A0z().hashCode());
                C25W.A01(null, new MessageListDataFetchEnd(threadKey.A0z().hashCode()));
                C02M.A00(-1599945066);
                LithoView lithoView2 = c144576p3.A00;
                if (lithoView2 != null) {
                    lithoView2.A03 = new InterfaceC75733dX() { // from class: X.6s3
                        @Override // p000X.InterfaceC75733dX
                        public final void CLO() throws ClassNotFoundException {
                            C144576p3 c144576p32 = c144576p3;
                            if (c144576p32.A04 && !c144576p32.A03 && c144576p32.A0F.A0s) {
                                c144576p32.A03 = true;
                                EnumC40731qI enumC40731qIA00 = AbstractC40711qG.A00(c144576p32.A05);
                                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c144576p32.A0B.A00.get();
                                FbUserSession fbUserSession2 = c144576p32.A07;
                                ThreadKey threadKey2 = c144576p32.A0E;
                                messagingPerformanceLogger.A0T(fbUserSession2, threadKey2, enumC40731qIA00, null, null);
                                C0M4 c0m42 = c144576p32.A09.A00;
                                ((C29321Iv) c0m42.get()).A05(5505032, (short) 2);
                                ((C29321Iv) c0m42.get()).A05(937170214, (short) 2);
                                MessageListOnFrameDrawn messageListOnFrameDrawn = new MessageListOnFrameDrawn(false, threadKey2.A0z().hashCode());
                                C140056gy c140056gyA00 = AbstractC141026ih.A00();
                                c140056gyA00.A0C = threadKey2.A06.toString();
                                c140056gyA00.A07 = enumC40731qIA00.name();
                                C25W.A01(c140056gyA00, messageListOnFrameDrawn);
                                C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagelist.MessageListOnFrameDrawn(threadKey2));
                            }
                        }
                    };
                    c144576p3.A06.getLifecycle().addObserver(new C63932v1(c144576p3, 0));
                    C25W.A01(null, new MessagesContainerCreateViewEnd(threadKey.A0z().hashCode()));
                    C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.threadview.event.messagescontainer.MessagesContainerCreateViewEnd(threadKey));
                    LithoView lithoView3 = c144576p3.A00;
                    if (lithoView3 != null) {
                        C02M.A00(-1481167356);
                        c144316oc.A0y.add(lithoView3);
                        c144316oc.A08 = lithoView3;
                        lithoView3.setId(R.id._name_removed__res_0x7f0b0f01);
                        lithoView3.setLayoutParams(new FrameLayout.LayoutParams(-1, z2 ? -1 : -2));
                        Context context2 = c144316oc.A0L;
                        View view = new View(context2);
                        view.setId(A18);
                        c144316oc.A03 = view;
                        FrameLayout frameLayout = new FrameLayout(context2);
                        frameLayout.setId(R.id._name_removed__res_0x7f0b0f02);
                        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        frameLayout.addView(lithoView3);
                        return new C03R(c144316oc.A0n, frameLayout);
                    }
                }
                C24750yX.A0O("lithoView");
                throw C0RU.createAndThrow();
            } catch (Throwable th) {
                ((C112185Nj) c0m4.get()).A02(threadKey, "msys_thread_view_fetch_on_view_create_end", C18O.A03(threadKey));
                C25W.A01(null, new MessageListDataFetchEnd(C18O.A03(threadKey)));
                C02M.A00(2051095474);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(83262246);
            throw th2;
        }
    }

    public static final void A07(C144316oc c144316oc, boolean z) {
        DraggableViewContainer draggableViewContainer = c144316oc.A05;
        if (draggableViewContainer == null || c144316oc.A07 == null) {
            return;
        }
        C53898QiE c53898QiE = c144316oc.A0E;
        boolean zA1Z = false;
        boolean z2 = c53898QiE != null ? c53898QiE.A03 : false;
        if (z && !z2 && A02(c144316oc).A0o()) {
            zA1Z = AbstractC93754aD.A1Z(C1CO.A08(), 36321052366095440L);
        }
        C3Iq c3Iq = c144316oc.A0C;
        if (c3Iq != null) {
            ((C145246qI) C273418w.A0D(c3Iq.A08)).A0B(Boolean.valueOf(zA1Z));
        }
        draggableViewContainer.A0F = !zA1Z;
    }

    public static final boolean A08(C144316oc c144316oc) {
        return (((Boolean) C272118f.A01(131145)).booleanValue() || TriState.YES == AbstractC272018e.A05(66263)) && A02(c144316oc).A0o() && C18N.A1X(C1CO.A08(), 36321052364194890L);
    }

    public static final boolean A09(C144316oc c144316oc) {
        MibThreadInitParamsMetadata mibThreadInitParamsMetadata;
        HeterogeneousMap heterogeneousMap = c144316oc.A0r;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
        return (threadViewAiBotParamsMetadata != null && threadViewAiBotParamsMetadata.A0T) || ((mibThreadInitParamsMetadata = (MibThreadInitParamsMetadata) heterogeneousMap.A00(MibThreadInitParamsMetadata.A0Q)) != null && mibThreadInitParamsMetadata.A0K);
    }

    @Override // p000X.InterfaceC21955AdE
    public void Clz() {
        if (this.A09 != null) {
            ((C145216qE) C273418w.A0D(((C145206qC) C273418w.A0D(this.A0X)).A01)).A01();
        }
    }
}
