package com.facebook.litho;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.litho.ComponentTree;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC061004r;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11190Tg;
import p000X.AbstractC18130li;
import p000X.AbstractC29641Kf;
import p000X.AbstractC36434HSp;
import p000X.AbstractC41751sD;
import p000X.AbstractC42311tU;
import p000X.AbstractC42901uW;
import p000X.AbstractC44311x6;
import p000X.AbstractC45101yV;
import p000X.AbstractC45231yj;
import p000X.AbstractC465823e;
import p000X.AbstractC49512Gc;
import p000X.AbstractC49922Ht;
import p000X.AbstractC64162vT;
import p000X.AbstractC82123rU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass050;
import p000X.AnonymousClass209;
import p000X.AnonymousClass260;
import p000X.AnonymousClass493;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1071651o;
import p000X.C127385zM;
import p000X.C1288064z;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1GB;
import p000X.C1H9;
import p000X.C1HA;
import p000X.C20B;
import p000X.C20C;
import p000X.C20F;
import p000X.C20G;
import p000X.C20H;
import p000X.C20I;
import p000X.C20O;
import p000X.C20P;
import p000X.C20Q;
import p000X.C24750yX;
import p000X.C2G5;
import p000X.C2G6;
import p000X.C2HB;
import p000X.C2I8;
import p000X.C2IE;
import p000X.C2JH;
import p000X.C2Nt;
import p000X.C2OC;
import p000X.C3R9;
import p000X.C41681s6;
import p000X.C41761sE;
import p000X.C44291x3;
import p000X.C44301x5;
import p000X.C44331xB;
import p000X.C45111yW;
import p000X.C465623c;
import p000X.C466423l;
import p000X.C46V;
import p000X.C479929i;
import p000X.C47K;
import p000X.C49K;
import p000X.C4BC;
import p000X.C4BD;
import p000X.C4BP;
import p000X.C4BQ;
import p000X.C4I3;
import p000X.C51062Nr;
import p000X.C51072Ns;
import p000X.C52052Sj;
import p000X.C52122Sr;
import p000X.C57162hE;
import p000X.C5UG;
import p000X.C5UH;
import p000X.C61792r9;
import p000X.C63622uN;
import p000X.C64642wM;
import p000X.C64652wN;
import p000X.C64J;
import p000X.C66062yv;
import p000X.C69923If;
import p000X.C74343ax;
import p000X.C76983hm;
import p000X.C81993rC;
import p000X.HandlerC44511xU;
import p000X.InterfaceC127355zJ;
import p000X.InterfaceC44258Ktf;
import p000X.InterfaceC44806L6l;
import p000X.InterfaceC76693fn;
import p000X.InterfaceC78153k7;
import p000X.InterfaceC873444p;
import p000X.InterfaceC874245b;
import p000X.InterfaceC879247s;
import p000X.InterfaceC880648j;
import p000X.InterfaceC88454Ae;
import p000X.InterfaceC89364Et;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class ComponentTree implements C4BP, InterfaceC89364Et, C49K, C4BQ, C4BC, InterfaceC880648j, InterfaceC879247s {
    public static final ThreadLocal A0i = new ThreadLocal();
    public static volatile Looper A0j;
    public int A00;
    public int A01;
    public int A02;
    public C1GB A03;
    public C69923If A04;
    public C2HB A05;
    public C2HB A06;
    public LithoView A07;
    public InterfaceC78153k7 A08;
    public C2G5 A09;
    public C45111yW A0A;
    public InterfaceC873444p A0B;
    public String A0C;
    public List A0D;
    public boolean A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public C1288064z A0J;
    public C465623c A0K;
    public C127385zM A0L;
    public C45111yW A0M;
    public C20H A0N;
    public C20H A0O;
    public InterfaceC873444p A0P;
    public List A0Q;
    public boolean A0R;
    public boolean A0S;
    public final int A0T;
    public final AccessibilityManager A0U;
    public final C41681s6 A0V;
    public final C45111yW A0W;
    public final C20B A0X;
    public final Runnable A0Y;
    public final C20C A0Z;
    public final C20O A0a;
    public final Object A0b;
    public final Object A0c;
    public final Object A0d;
    public final List A0f;
    public final List A0g;
    public volatile C44331xB A0h;
    public boolean A0E = false;
    public final Object A0e = new Object();

    public ComponentTree(AnonymousClass209 anonymousClass209) {
        LifecycleOwner c20p;
        LifecycleOwner lifecycleOwner;
        Looper mainLooper = Looper.getMainLooper();
        C24750yX.A0G(mainLooper, 1);
        this.A0B = new HandlerC44511xU(mainLooper);
        this.A0Y = new Runnable() { // from class: X.20A
            public static final String __redex_internal_original_name = "ComponentTree$$ExternalSyntheticLambda11";

            public /* synthetic */ C20A() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ComponentTree.A08(this.A00);
            }
        };
        this.A0b = new Object();
        this.A0c = new Object();
        this.A0d = new Object();
        this.A0g = new ArrayList();
        this.A0f = new ArrayList();
        this.A0G = -1;
        this.A00 = -1;
        this.A02 = -1;
        this.A01 = -1;
        this.A0X = new C20B();
        this.A0Z = new C20C(this);
        this.A03 = anonymousClass209.A03;
        int andIncrement = anonymousClass209.A00;
        andIncrement = andIncrement == -1 ? C20F.A09.getAndIncrement() : andIncrement;
        this.A0T = andIncrement;
        C20G c20g = new C20G(andIncrement);
        A0N(anonymousClass209.A04);
        Context context = anonymousClass209.A01;
        C41761sE c41761sE = new C41761sE(c20g, anonymousClass209.A08, AbstractC41751sD.A00(context));
        C20H c20h = anonymousClass209.A07;
        c20h = c20h == null ? new C20H(null) : c20h;
        this.A0O = c20h;
        if (c41761sE.A01.A0X) {
            this.A0N = new C20H(c20h);
        } else {
            this.A0N = c20h;
        }
        this.A0a = AnonymousClass050.USE_INCREMENTAL_MOUNT_HELPER ? new C20O(this) : null;
        this.A0P = anonymousClass209.A0A;
        this.A0B = AbstractC29641Kf.A00(this.A0B);
        InterfaceC44258Ktf c3re = AnonymousClass050.customLayoutHandlerProvider;
        c3re = c3re == null ? new InterfaceC44258Ktf() { // from class: X.3RE
            @Override // p000X.InterfaceC44258Ktf
            public InterfaceC873444p BBV() {
                Looper looperA00 = ComponentTree.A00();
                C24750yX.A0G(looperA00, 1);
                return new HandlerC44511xU(looperA00);
            }
        } : c3re;
        InterfaceC873444p interfaceC873444p = this.A0P;
        this.A0P = AbstractC29641Kf.A00(interfaceC873444p == null ? c3re.BBV() : interfaceC873444p);
        C4BP c4bp = anonymousClass209.A06;
        c4bp = c4bp == null ? this : c4bp;
        C45111yW c45111yW = anonymousClass209.A0D;
        this.A0W = c45111yW;
        if (c45111yW == null || (c20p = (LifecycleOwner) c45111yW.A00(C20Q.A00)) == null) {
            c20p = new C20P(null);
        } else if (c20p instanceof C20P) {
            C20P c20p2 = (C20P) c20p;
            synchronized (c20p2) {
                lifecycleOwner = c20p2.A00;
            }
            c20p = new C20P(lifecycleOwner);
        }
        C45111yW c45111yW2 = new C45111yW();
        InterfaceC88454Ae interfaceC88454Ae = C20Q.A00;
        C24750yX.A0G(interfaceC88454Ae, 0);
        Map map = c45111yW2.A00;
        C24750yX.A0B(map);
        map.put(interfaceC88454Ae, c20p);
        this.A0A = c45111yW2;
        if (AnonymousClass050.customPoolScopesEnabled) {
            InterfaceC88454Ae interfaceC88454Ae2 = AbstractC49922Ht.A00;
            InterfaceC874245b interfaceC874245b = anonymousClass209.A09;
            C24750yX.A0G(interfaceC88454Ae2, 0);
            C24750yX.A0B(map);
            map.put(interfaceC88454Ae2, interfaceC874245b);
        }
        C45111yW c45111yW3 = this.A0W;
        C45111yW c45111yW4 = c45111yW3 == null ? new C45111yW() : AbstractC45101yV.A00(c45111yW3);
        c45111yW4.A02(this.A0A);
        this.A0M = c45111yW4;
        LifecycleOwner lifecycleOwner2 = anonymousClass209.A02;
        if (lifecycleOwner2 != null && AnonymousClass050.defaultInstance.A0M) {
            A03(lifecycleOwner2, this);
        }
        C24750yX.A0G(c4bp, 1);
        C41681s6 c41681s6 = new C41681s6(context, c41761sE, new C20F(this, this, this, c4bp, this, this, this.A0T), anonymousClass209.A05, null, null, "root");
        this.A0V = c41681s6;
        if (anonymousClass209.A08.A02 != null) {
            Looper looperA00 = A00();
            C24750yX.A0G(looperA00, 1);
            this.A04 = new C69923If(c41681s6, new HandlerC44511xU(looperA00), new C63622uN(this, 1), new C74343ax(), this.A0T, anonymousClass209.A08.A0B);
        }
        InterfaceC78153k7 interfaceC78153k7 = c41681s6.A04;
        if (interfaceC78153k7 != null) {
            A0P(interfaceC78153k7);
        }
        this.A0U = (AccessibilityManager) c41681s6.A0C.getSystemService("accessibility");
    }

    public static synchronized Looper A00() {
        if (A0j == null) {
            HandlerThread handlerThread = new HandlerThread("ComponentLayoutThread", AnonymousClass050.DEFAULT_BACKGROUND_THREAD_PRIORITY);
            AbstractC11190Tg.A00(handlerThread);
            handlerThread.start();
            A0j = handlerThread.getLooper();
        }
        return A0j;
    }

    public static AnonymousClass209 A01(C1GB c1gb, C41681s6 c41681s6) {
        AnonymousClass209 anonymousClass209 = new AnonymousClass209(c41681s6);
        if (c1gb != null) {
            anonymousClass209.A03 = c1gb;
        }
        return anonymousClass209;
    }

    public static AnonymousClass209 A02(C41681s6 c41681s6) {
        C3R9 c3r9;
        InterfaceC78153k7 interfaceC78153k7 = c41681s6.A04;
        if (interfaceC78153k7 == null) {
            c3r9 = null;
        } else {
            c3r9 = new C3R9();
            c3r9.A00 = new C1071651o(C0RG.A00);
            interfaceC78153k7.A6H(c3r9);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        AnonymousClass209 anonymousClass209 = new AnonymousClass209(C41681s6.A02(c41681s6));
        anonymousClass209.A05 = c3r9;
        return anonymousClass209;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 com.facebook.litho.ComponentTree) */
    public static synchronized void A03(final LifecycleOwner lifecycleOwner, ComponentTree componentTree) {
        synchronized (componentTree) {
            C45111yW c45111yW = componentTree.A0M;
            if (c45111yW == null) {
                throw AnonymousClass001.A0R("The treePropContainer cannot be null");
            }
            InterfaceC88454Ae interfaceC88454Ae = C20Q.A00;
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) c45111yW.A00(interfaceC88454Ae);
            if (lifecycleOwner2 instanceof C20P) {
                final C20P c20p = (C20P) lifecycleOwner2;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    c20p.A00(lifecycleOwner);
                } else {
                    componentTree.A0B.Chm(new Runnable() { // from class: X.3Xn
                        public static final String __redex_internal_original_name = "ComponentTree$$ExternalSyntheticLambda4";

                        @Override // java.lang.Runnable
                        public final void run() {
                            c20p.A00(lifecycleOwner);
                        }
                    }, "LifecycleOwnerWrapper.setDelegate");
                }
            } else {
                C24750yX.A0G(interfaceC88454Ae, 0);
                Map map = c45111yW.A00;
                C24750yX.A0B(map);
                map.put(interfaceC88454Ae, lifecycleOwner);
            }
        }
    }

    public static void A04(C1GB c1gb, ComponentTree componentTree, C44301x5 c44301x5, C45111yW c45111yW, int i, int i2, int i3, int i4, boolean z) {
        C1GB c479929i = c1gb;
        if (c1gb == null) {
            c479929i = new C479929i();
        }
        componentTree.A06(c479929i, c44301x5, c45111yW, null, i, i2, i3, i4, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C1GB c1gb, ComponentTree componentTree, C44301x5 c44301x5, C45111yW c45111yW, String str, int i, int i2, int i3) {
        boolean z;
        boolean z2;
        String string;
        synchronized (componentTree) {
            if (c1gb == null) {
                return;
            }
            int i4 = componentTree.A0I;
            componentTree.A0I = i4 + 1;
            C20H c20hA0F = componentTree.A0F();
            C2G5 c2g5 = componentTree.A09;
            C41681s6 c41681s6 = componentTree.A0V;
            C41681s6 c41681s62 = new C41681s6(c41681s6, c45111yW);
            if (c1gb.mBuilderContextName != null) {
                Context context = c41681s6.A0C;
                if (!C1GB.getBuilderContextName(context).equals(c1gb.mBuilderContextName)) {
                    String builderContextName = C1GB.getBuilderContextName(context);
                    String str2 = c1gb.mBuilderContextName;
                    String simpleName = c1gb.getSimpleName();
                    C51062Nr c51062NrA00 = C51072Ns.A00(C51062Nr.A08, componentTree.A06);
                    if (c51062NrA00 == null) {
                        string = null;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        C76983hm.A00(C76983hm.A00, c51062NrA00, sb, 0);
                        string = sb.toString();
                    }
                    C2Nt.A00(C0RG.A01, "ComponentTree:CTContextIsDifferentFromRootBuilderContext", AbstractC10760Rg.A16("ComponentTree context is different from root builder context, ComponentTree context=", builderContextName, ", root builder context=", str2, ", root=", simpleName, ", ContextTree=", string));
                }
            }
            if (i == 0 || i == 2 || i == 4) {
                z = true;
            } else {
                z = false;
                if (i == 6) {
                }
            }
            C2G6 c2g6A00 = AbstractC465823e.A00(new C4BD(c1gb, c41681s62, c2g5, c20hA0F, str, i4, componentTree.A0T, i, !z) { // from class: X.23d
                public final int A00;
                public final int A01;
                public final C1GB A02;
                public final C41681s6 A03;
                public final C2G5 A04;
                public final C20H A05;
                public final String A06;
                public final int A07;

                public C465723d(C1GB c1gb2, C41681s6 c41681s622, C2G5 c2g52, C20H c20hA0F2, String str3, int i42, int i5, int i6, boolean z3) {
                    super(i5, z3);
                    this.A03 = c41681s622;
                    this.A02 = c1gb2;
                    this.A05 = c20hA0F2;
                    this.A04 = c2g52;
                    this.A01 = i42;
                    this.A00 = i5;
                    this.A06 = str3;
                    this.A07 = i6;
                }

                private final HashMap A00() {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("root", AnonymousClass001.A0Y(this.A02));
                    mapA0w.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, Integer.valueOf(this.A01));
                    mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, C3DR.A00(this.A07));
                    mapA0w.put("attribution", this.A06);
                    return mapA0w;
                }

                @Override // p000X.C4BD
                public /* bridge */ /* synthetic */ InterfaceC88704Bn A03() {
                    Integer numA01 = C1H9.A01("Litho.ComponentTree.Resolve");
                    if (numA01 != null) {
                        C1H9.A04("Litho.ComponentTree.Resolve", String.valueOf(this.A00), A00(), numA01.intValue());
                    }
                    try {
                        C41681s6 c41681s63 = this.A03;
                        return C23g.A00(this.A02, c41681s63, this.A04, this, this.A05, this.A06, this.A01, this.A00);
                    } finally {
                        if (numA01 != null) {
                            C18P.A1H(numA01);
                        }
                    }
                }

                @Override // p000X.C4BD
                public /* bridge */ /* synthetic */ InterfaceC88704Bn A04(InterfaceC88704Bn interfaceC88704Bn) {
                    C2G5 c2g52 = (C2G5) interfaceC88704Bn;
                    Integer numA01 = C1H9.A01("Litho.ComponentTree.Resume");
                    if (numA01 != null) {
                        C1H9.A04("Litho.ComponentTree.Resume", String.valueOf(this.A00), A00(), numA01.intValue());
                    }
                    try {
                        if (c2g52 != null) {
                            return C23g.A01(c2g52, this.A06);
                        }
                        throw AnonymousClass001.A0O();
                    } finally {
                        if (numA01 != null) {
                            C18P.A1H(numA01);
                        }
                    }
                }

                @Override // p000X.C4BD
                public String A05() {
                    return "resolve";
                }

                @Override // p000X.C4BD
                public boolean A07(C4BD c4bd) {
                    if (!(c4bd instanceof C465723d)) {
                        return false;
                    }
                    C465723d c465723d = (C465723d) c4bd;
                    return this.A02.mId == c465723d.A02.mId && this.A03.A07 == c465723d.A03.A07;
                }
            }, componentTree.A0d, componentTree.A0g, i6);
            C2G5 c2g52 = (C2G5) c2g6A00.A00;
            if (c2g52 == null) {
                boolean z3 = C0RG.A01 == c2g6A00.A01;
                synchronized (componentTree) {
                    z2 = i42 == componentTree.A0I - 1;
                }
                if (z3 && z2) {
                    componentTree.A07(c1gb2, c44301x5, c45111yW, str3, i6, i2, i3, true);
                    return;
                }
                return;
            }
            synchronized (componentTree) {
                C2G5 c2g53 = componentTree.A09;
                if (c2g53 == null || c2g53.A00 < c2g52.A00) {
                    componentTree.A09 = c2g52;
                    C20H c20hAfE = componentTree.AfE();
                    if (c20hAfE != null) {
                        c20hAfE.A0B(c2g52.A07);
                    }
                }
            }
            componentTree.A0A(c2g52, c44301x5, i6, i2, i3, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:422:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0197 A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:340:0x0005, B:342:0x0021, B:344:0x0029, B:345:0x002e, B:347:0x0034, B:349:0x0043, B:352:0x004d, B:353:0x0051, B:355:0x0057, B:356:0x0059, B:358:0x005f, B:360:0x0067, B:363:0x006f, B:365:0x0074, B:366:0x0079, B:368:0x007e, B:391:0x00f2, B:392:0x00f6, B:396:0x0117, B:397:0x0137, B:399:0x013d, B:395:0x0105, B:373:0x0095, B:375:0x009f, B:377:0x00af, B:379:0x00c1, B:381:0x00d0, B:383:0x00df, B:386:0x00e6, B:400:0x0141, B:413:0x015f, B:415:0x0165, B:417:0x016d, B:419:0x0175, B:440:0x019f, B:444:0x01a9, B:446:0x01b3, B:485:0x022a, B:451:0x01be, B:453:0x01c2, B:455:0x01c6, B:457:0x01ca, B:459:0x01ce, B:461:0x01d6, B:471:0x01ee, B:472:0x01f3, B:473:0x01f6, B:475:0x0203, B:470:0x01e8, B:464:0x01db, B:476:0x0205, B:477:0x020d, B:439:0x019d, B:437:0x0197, B:438:0x019a, B:405:0x014a, B:408:0x0152, B:409:0x0158, B:411:0x015b, B:486:0x0234), top: B:491:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x019a A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:340:0x0005, B:342:0x0021, B:344:0x0029, B:345:0x002e, B:347:0x0034, B:349:0x0043, B:352:0x004d, B:353:0x0051, B:355:0x0057, B:356:0x0059, B:358:0x005f, B:360:0x0067, B:363:0x006f, B:365:0x0074, B:366:0x0079, B:368:0x007e, B:391:0x00f2, B:392:0x00f6, B:396:0x0117, B:397:0x0137, B:399:0x013d, B:395:0x0105, B:373:0x0095, B:375:0x009f, B:377:0x00af, B:379:0x00c1, B:381:0x00d0, B:383:0x00df, B:386:0x00e6, B:400:0x0141, B:413:0x015f, B:415:0x0165, B:417:0x016d, B:419:0x0175, B:440:0x019f, B:444:0x01a9, B:446:0x01b3, B:485:0x022a, B:451:0x01be, B:453:0x01c2, B:455:0x01c6, B:457:0x01ca, B:459:0x01ce, B:461:0x01d6, B:471:0x01ee, B:472:0x01f3, B:473:0x01f6, B:475:0x0203, B:470:0x01e8, B:464:0x01db, B:476:0x0205, B:477:0x020d, B:439:0x019d, B:437:0x0197, B:438:0x019a, B:405:0x014a, B:408:0x0152, B:409:0x0158, B:411:0x015b, B:486:0x0234), top: B:491:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x019d A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:340:0x0005, B:342:0x0021, B:344:0x0029, B:345:0x002e, B:347:0x0034, B:349:0x0043, B:352:0x004d, B:353:0x0051, B:355:0x0057, B:356:0x0059, B:358:0x005f, B:360:0x0067, B:363:0x006f, B:365:0x0074, B:366:0x0079, B:368:0x007e, B:391:0x00f2, B:392:0x00f6, B:396:0x0117, B:397:0x0137, B:399:0x013d, B:395:0x0105, B:373:0x0095, B:375:0x009f, B:377:0x00af, B:379:0x00c1, B:381:0x00d0, B:383:0x00df, B:386:0x00e6, B:400:0x0141, B:413:0x015f, B:415:0x0165, B:417:0x016d, B:419:0x0175, B:440:0x019f, B:444:0x01a9, B:446:0x01b3, B:485:0x022a, B:451:0x01be, B:453:0x01c2, B:455:0x01c6, B:457:0x01ca, B:459:0x01ce, B:461:0x01d6, B:471:0x01ee, B:472:0x01f3, B:473:0x01f6, B:475:0x0203, B:470:0x01e8, B:464:0x01db, B:476:0x0205, B:477:0x020d, B:439:0x019d, B:437:0x0197, B:438:0x019a, B:405:0x014a, B:408:0x0152, B:409:0x0158, B:411:0x015b, B:486:0x0234), top: B:491:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x01be A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:340:0x0005, B:342:0x0021, B:344:0x0029, B:345:0x002e, B:347:0x0034, B:349:0x0043, B:352:0x004d, B:353:0x0051, B:355:0x0057, B:356:0x0059, B:358:0x005f, B:360:0x0067, B:363:0x006f, B:365:0x0074, B:366:0x0079, B:368:0x007e, B:391:0x00f2, B:392:0x00f6, B:396:0x0117, B:397:0x0137, B:399:0x013d, B:395:0x0105, B:373:0x0095, B:375:0x009f, B:377:0x00af, B:379:0x00c1, B:381:0x00d0, B:383:0x00df, B:386:0x00e6, B:400:0x0141, B:413:0x015f, B:415:0x0165, B:417:0x016d, B:419:0x0175, B:440:0x019f, B:444:0x01a9, B:446:0x01b3, B:485:0x022a, B:451:0x01be, B:453:0x01c2, B:455:0x01c6, B:457:0x01ca, B:459:0x01ce, B:461:0x01d6, B:471:0x01ee, B:472:0x01f3, B:473:0x01f6, B:475:0x0203, B:470:0x01e8, B:464:0x01db, B:476:0x0205, B:477:0x020d, B:439:0x019d, B:437:0x0197, B:438:0x019a, B:405:0x014a, B:408:0x0152, B:409:0x0158, B:411:0x015b, B:486:0x0234), top: B:491:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x01c2 A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:340:0x0005, B:342:0x0021, B:344:0x0029, B:345:0x002e, B:347:0x0034, B:349:0x0043, B:352:0x004d, B:353:0x0051, B:355:0x0057, B:356:0x0059, B:358:0x005f, B:360:0x0067, B:363:0x006f, B:365:0x0074, B:366:0x0079, B:368:0x007e, B:391:0x00f2, B:392:0x00f6, B:396:0x0117, B:397:0x0137, B:399:0x013d, B:395:0x0105, B:373:0x0095, B:375:0x009f, B:377:0x00af, B:379:0x00c1, B:381:0x00d0, B:383:0x00df, B:386:0x00e6, B:400:0x0141, B:413:0x015f, B:415:0x0165, B:417:0x016d, B:419:0x0175, B:440:0x019f, B:444:0x01a9, B:446:0x01b3, B:485:0x022a, B:451:0x01be, B:453:0x01c2, B:455:0x01c6, B:457:0x01ca, B:459:0x01ce, B:461:0x01d6, B:471:0x01ee, B:472:0x01f3, B:473:0x01f6, B:475:0x0203, B:470:0x01e8, B:464:0x01db, B:476:0x0205, B:477:0x020d, B:439:0x019d, B:437:0x0197, B:438:0x019a, B:405:0x014a, B:408:0x0152, B:409:0x0158, B:411:0x015b, B:486:0x0234), top: B:491:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:455:0x01c6 A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:340:0x0005, B:342:0x0021, B:344:0x0029, B:345:0x002e, B:347:0x0034, B:349:0x0043, B:352:0x004d, B:353:0x0051, B:355:0x0057, B:356:0x0059, B:358:0x005f, B:360:0x0067, B:363:0x006f, B:365:0x0074, B:366:0x0079, B:368:0x007e, B:391:0x00f2, B:392:0x00f6, B:396:0x0117, B:397:0x0137, B:399:0x013d, B:395:0x0105, B:373:0x0095, B:375:0x009f, B:377:0x00af, B:379:0x00c1, B:381:0x00d0, B:383:0x00df, B:386:0x00e6, B:400:0x0141, B:413:0x015f, B:415:0x0165, B:417:0x016d, B:419:0x0175, B:440:0x019f, B:444:0x01a9, B:446:0x01b3, B:485:0x022a, B:451:0x01be, B:453:0x01c2, B:455:0x01c6, B:457:0x01ca, B:459:0x01ce, B:461:0x01d6, B:471:0x01ee, B:472:0x01f3, B:473:0x01f6, B:475:0x0203, B:470:0x01e8, B:464:0x01db, B:476:0x0205, B:477:0x020d, B:439:0x019d, B:437:0x0197, B:438:0x019a, B:405:0x014a, B:408:0x0152, B:409:0x0158, B:411:0x015b, B:486:0x0234), top: B:491:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x01d6 A[Catch: all -> 0x0236, TryCatch #0 {, blocks: (B:340:0x0005, B:342:0x0021, B:344:0x0029, B:345:0x002e, B:347:0x0034, B:349:0x0043, B:352:0x004d, B:353:0x0051, B:355:0x0057, B:356:0x0059, B:358:0x005f, B:360:0x0067, B:363:0x006f, B:365:0x0074, B:366:0x0079, B:368:0x007e, B:391:0x00f2, B:392:0x00f6, B:396:0x0117, B:397:0x0137, B:399:0x013d, B:395:0x0105, B:373:0x0095, B:375:0x009f, B:377:0x00af, B:379:0x00c1, B:381:0x00d0, B:383:0x00df, B:386:0x00e6, B:400:0x0141, B:413:0x015f, B:415:0x0165, B:417:0x016d, B:419:0x0175, B:440:0x019f, B:444:0x01a9, B:446:0x01b3, B:485:0x022a, B:451:0x01be, B:453:0x01c2, B:455:0x01c6, B:457:0x01ca, B:459:0x01ce, B:461:0x01d6, B:471:0x01ee, B:472:0x01f3, B:473:0x01f6, B:475:0x0203, B:470:0x01e8, B:464:0x01db, B:476:0x0205, B:477:0x020d, B:439:0x019d, B:437:0x0197, B:438:0x019a, B:405:0x014a, B:408:0x0152, B:409:0x0158, B:411:0x015b, B:486:0x0234), top: B:491:0x0005 }] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A06(C1GB c1gb, C44301x5 c44301x5, C45111yW c45111yW, String str, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        C1GB c1gb2;
        C2HB c2hb;
        C1GB c1gb3;
        C20H c20hAfE;
        String str2;
        String str3;
        C1GB c1gbMakeShallowCopyWithNewId = c1gb;
        synchronized (this) {
            C1HA c1ha = C1HA.A05;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1ha.compareTo(C1H9.A00()) >= 0) {
                Set set = C1H9.A00;
                if (!set.isEmpty()) {
                    ?? A0t = 0;
                    for (Object obj : set) {
                        String[] strArr = ((AnonymousClass493) obj).A00;
                        if (AbstractC061004r.A0I("Litho.RenderRequest", strArr) || AbstractC061004r.A0I("*", strArr)) {
                            if (A0t == 0) {
                                A0t = AnonymousClass001.A0t();
                            }
                            A0t.add(obj);
                        }
                    }
                    if (A0t == 0) {
                        A0t = C17700kr.A00;
                    }
                    if (!A0t.isEmpty()) {
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        String str4 = str;
                        if ((str == null || str.length() <= 0) && C1H9.A00().compareTo(c1ha) > 0) {
                            StackTraceElement[] stackTrace = new RuntimeException().getStackTrace();
                            C24750yX.A0F(stackTrace);
                            int length = stackTrace.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    break;
                                }
                                StackTraceElement stackTraceElement = stackTrace[i5];
                                String className = stackTraceElement.getClassName();
                                C24750yX.A0C(className);
                                if (!AbstractC18130li.A0V(className, "com.facebook.litho.ComponentTree", false)) {
                                    String className2 = stackTraceElement.getClassName();
                                    C24750yX.A0C(className2);
                                    if (AbstractC18130li.A0V(className2, "com.facebook.litho.debug.", false)) {
                                        continue;
                                    } else {
                                        String className3 = stackTraceElement.getClassName();
                                        C24750yX.A0C(className3);
                                        if (!AbstractC18130li.A0V(className3, "com.facebook.rendercore.debug", false)) {
                                            String string = stackTraceElement.toString();
                                            if (string != null) {
                                                str4 = string;
                                            }
                                        }
                                    }
                                }
                                i5++;
                            }
                        }
                        switch (i3) {
                            case 0:
                            case 1:
                                str2 = "set-root";
                                break;
                            case 2:
                            case 3:
                                str2 = "set-size";
                                break;
                            case 4:
                            case 5:
                                str2 = "update-state";
                                break;
                            default:
                                str2 = "measure";
                                break;
                        }
                        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, str2);
                        switch (i3) {
                            case 0:
                            case 2:
                            case 4:
                            case 6:
                                str3 = "sync";
                                break;
                            case 1:
                            case 3:
                            case 5:
                            default:
                                str3 = "async";
                                break;
                        }
                        linkedHashMapA10.put("execution-mode", str3);
                        linkedHashMapA10.put("attribution", str4);
                        linkedHashMapA10.put("root", c1gb != null ? AnonymousClass001.A0Y(c1gbMakeShallowCopyWithNewId) : StrictModeDI.empty);
                        C18N.A1O("forced", z2, linkedHashMapA10);
                        if (i != -1 || i2 != -1) {
                            linkedHashMapA10.put("widthSpec", AbstractC44311x6.A00(i));
                            linkedHashMapA10.put("heightSpec", AbstractC44311x6.A00(i2));
                        }
                        linkedHashMapA10.put("stack", AbstractC82123rU.A00());
                        C81993rC c81993rC = new C81993rC(c1ha, "Litho.RenderRequest", String.valueOf(this.A0T), linkedHashMapA10, jCurrentTimeMillis);
                        Iterator it = A0t.iterator();
                        while (it.hasNext()) {
                            C18O.A1J(c81993rC, it);
                        }
                    }
                }
            }
            if (!this.A0S) {
                if (i3 != 0 && i3 != 1) {
                    if (c1gb != null) {
                        c1gbMakeShallowCopyWithNewId = c1gbMakeShallowCopyWithNewId.makeShallowCopyWithNewId();
                    }
                    if (c1gbMakeShallowCopyWithNewId != null) {
                    }
                    if (c45111yW != null) {
                    }
                    if (i != -1) {
                    }
                    if (i2 != -1) {
                    }
                    if (c1gbMakeShallowCopyWithNewId == null) {
                    }
                    if (!z5) {
                    }
                    if (!z6) {
                    }
                    c2hb = this.A05;
                    if (!z2) {
                        if (c2hb.A0A.A01.mId == c1gb2.mId) {
                            if (c44301x5 != null) {
                            }
                        }
                    }
                    if (z5) {
                    }
                    if (z6) {
                    }
                    if (z3) {
                    }
                    if (z2) {
                        this.A03 = c1gb3.makeShallowCopyWithNewId();
                    }
                    if (z4) {
                    }
                    int i6 = this.A02;
                    int i7 = this.A01;
                    C1GB c1gb4 = this.A03;
                    C45111yW c45111yW2 = this.A0M;
                    if (!z) {
                    }
                    A07(c1gb4, c44301x5, c45111yW2, str, i3, i6, i7, z);
                }
                int i8 = this.A0G;
                if (i8 >= 0 && i4 < 0) {
                    throw AnonymousClass001.A0P("Setting an unversioned root after calling setVersionedRootAndSizeSpec is not supported. If this ComponentTree takes its version from a parent tree make sure to always call setVersionedRootAndSizeSpec");
                }
                if (i8 <= i4) {
                    this.A0G = i4;
                    if (c1gb != null && (c20hAfE = AfE()) != null && (c20hAfE.A04.A08() || c20hAfE.A03.A08())) {
                        c1gbMakeShallowCopyWithNewId = c1gbMakeShallowCopyWithNewId.makeShallowCopyWithNewId();
                    }
                    z3 = c1gbMakeShallowCopyWithNewId != null;
                    z4 = c45111yW != null;
                    z5 = i != -1;
                    z6 = i2 != -1;
                    c1gb2 = c1gbMakeShallowCopyWithNewId == null ? c1gbMakeShallowCopyWithNewId : this.A03;
                    int i9 = !z5 ? i : this.A02;
                    int i10 = !z6 ? i2 : this.A01;
                    c2hb = this.A05;
                    if (!z2 && c1gb2 != null && c2hb != null) {
                        if (c2hb.A0A.A01.mId == c1gb2.mId && c2hb.A03(i9, i10)) {
                            if (c44301x5 != null) {
                                C2I8 c2i8 = c2hb.A09;
                                c44301x5.A00 = c2i8.A00;
                                c44301x5.A01 = c2i8.A03;
                            }
                        }
                    }
                    if (z5) {
                        this.A02 = i;
                    }
                    if (z6) {
                        this.A01 = i2;
                    }
                    if (z3) {
                        this.A03 = c1gbMakeShallowCopyWithNewId;
                    }
                    if (z2 && (c1gb3 = this.A03) != null) {
                        this.A03 = c1gb3.makeShallowCopyWithNewId();
                    }
                    if (z4) {
                        C45111yW c45111yW3 = this.A0W;
                        C45111yW c45111yWA00 = c45111yW3 == null ? null : AbstractC45101yV.A00(c45111yW3);
                        if (c45111yW != null) {
                            if (c45111yWA00 == null) {
                                c45111yWA00 = new C45111yW();
                            }
                            c45111yWA00.A02(c45111yW);
                        } else if (c45111yWA00 == null) {
                            c45111yWA00 = new C45111yW();
                        }
                        c45111yWA00.A02(this.A0A);
                        if (!c45111yWA00.equals(this.A0M)) {
                            this.A0M = c45111yWA00;
                        }
                    }
                    int i62 = this.A02;
                    int i72 = this.A01;
                    C1GB c1gb42 = this.A03;
                    C45111yW c45111yW22 = this.A0M;
                    if (!z && c44301x5 != null) {
                        throw AnonymousClass001.A0L("The layout can't be calculated asynchronously if we need the Size back");
                    }
                    A07(c1gb42, c44301x5, c45111yW22, str, i3, i62, i72, z);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A07(C1GB c1gb, C44301x5 c44301x5, C45111yW c45111yW, String str, int i, int i2, int i3, boolean z) {
        C2G5 c2g5;
        boolean z2;
        int i4;
        synchronized (this) {
            c2g5 = this.A09;
        }
        boolean z3 = true;
        if (i == 0 && i2 == -1) {
            z2 = true;
            i4 = 1;
            if (i3 != -1) {
            }
        } else {
            z2 = z;
            i4 = i;
        }
        if (c2g5 != null) {
            if (!C24750yX.areEqual(c2g5.A02.A07, c45111yW) && c45111yW != null) {
                z3 = false;
            }
            if (c2g5.A01 == c1gb && z3) {
                A0A(c2g5, c44301x5, i4, i2, i3, false);
                return;
            }
        }
        Object obj = this.A0b;
        synchronized (obj) {
            C465623c c465623c = this.A0K;
            if (c465623c != null) {
                this.A0P.Co1(c465623c);
                this.A0K = null;
            }
        }
        if (!z2) {
            A05(c1gb, this, c44301x5, c45111yW, str, i4, i2, i3);
            return;
        }
        synchronized (obj) {
            this.A0K = new C46V(c1gb, this, c45111yW, str, i4, i2, i3) { // from class: X.23c
                public static final String __redex_internal_original_name = "ComponentTree$DoResolveRunnable";
                public final int A00;
                public final int A01;
                public final int A02;
                public final C1GB A03;
                public final C45111yW A04;
                public final String A05;
                public final /* synthetic */ ComponentTree A06;

                public C465623c(C1GB c1gb2, ComponentTree this, C45111yW c45111yW2, String str2, int i42, int i22, int i32) {
                    this.A06 = this;
                    this.A01 = i42;
                    this.A03 = c1gb2;
                    this.A04 = c45111yW2;
                    this.A02 = i22;
                    this.A00 = i32;
                    this.A05 = str2;
                }

                @Override // p000X.C46V
                public void A00() {
                    ComponentTree componentTree = this.A06;
                    int i5 = this.A01;
                    ComponentTree.A05(this.A03, componentTree, null, this.A04, this.A05, i5, this.A02, this.A00);
                }
            };
            String strA0Z = "";
            if (this.A0P.Bc3()) {
                strA0Z = "doResolve ";
                C1GB c1gb2 = this.A03;
                if (c1gb2 != null) {
                    strA0Z = AbstractC10760Rg.A0Z("doResolve ", c1gb2.getSimpleName());
                }
            }
            this.A0P.Chm(this.A0K, strA0Z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(ComponentTree componentTree) {
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        AbstractC42311tU.A00();
        if (zBc3) {
            ComponentsSystrace.A01("backgroundLayoutStateUpdated");
        }
        synchronized (componentTree) {
            if (componentTree.A03 == null) {
                if (zBc3) {
                    ComponentsSystrace.A00();
                }
                return;
            }
            if (componentTree.A05 == null) {
                throw AnonymousClass001.A0T("Unexpected null mCommittedLayoutState");
            }
            boolean zA0D = componentTree.A0D();
            if (zA0D) {
                C44331xB c44331xB = componentTree.A0h;
                if (c44331xB != null) {
                    C44291x3.A0M(c44331xB.A00, 0);
                    componentTree.A0h = null;
                }
                if (componentTree.A0F && !componentTree.A0R) {
                    int measuredWidth = componentTree.A07.getMeasuredWidth();
                    int measuredHeight = componentTree.A07.getMeasuredHeight();
                    LithoView lithoView = componentTree.A07;
                    if (lithoView.A09 || lithoView.getMeasuredHeight() != 0 || lithoView.getMeasuredWidth() != 0) {
                        C2HB c2hb = componentTree.A06;
                        if (c2hb != null) {
                            C2I8 c2i8 = c2hb.A09;
                            if (c2i8.A03 == measuredWidth && c2i8.A00 == measuredHeight) {
                                componentTree.A07.A0x();
                            } else {
                                componentTree.A07.requestLayout();
                            }
                        }
                    }
                }
            }
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(ComponentTree componentTree, C2G5 c2g5, C44301x5 c44301x5, int i, int i2, int i3) {
        C2HB c2hb;
        C20H c20h;
        InterfaceC44806L6l interfaceC44806L6l;
        int i4;
        C2G5 c2g52;
        boolean z;
        ArrayList arrayList;
        int i5;
        int i6;
        boolean z2;
        synchronized (componentTree) {
            c2hb = componentTree.A05;
            c20h = new C20H(c2g5.A07);
            interfaceC44806L6l = c2hb != null ? c2hb.A09.A07 : null;
            i4 = componentTree.A0H;
            componentTree.A0H = i4 + 1;
        }
        if (i2 == -1 && i3 == -1) {
            return;
        }
        C2HB c2hb2 = (C2HB) AbstractC465823e.A00(new C4BD(interfaceC44806L6l, c2hb, c2g5, c20h, i2, i3, componentTree.A0T, i4, i) { // from class: X.2Ga
            public final int A00;
            public final int A01;
            public final int A02;
            public final int A03;
            public final int A04;
            public final InterfaceC44806L6l A05;
            public final C2HB A06;
            public final C2G5 A07;
            public final C20H A08;

            public C49492Ga(InterfaceC44806L6l interfaceC44806L6l2, C2HB c2hb3, C2G5 c2g53, C20H c20h2, int i22, int i32, int i7, int i42, int i8) {
                super(i7, false);
                this.A07 = c2g53;
                this.A06 = c2hb3;
                this.A05 = interfaceC44806L6l2;
                this.A04 = i22;
                this.A00 = i32;
                this.A02 = i7;
                this.A08 = c20h2;
                this.A03 = i42;
                this.A01 = i8;
            }

            @Override // p000X.C4BD
            public int A02() {
                return this.A02;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r1v7, types: [X.0kr] */
            /* JADX WARN: Type inference failed for: r1v8 */
            /* JADX WARN: Type inference failed for: r1v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r5v3, types: [X.0kr] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
            @Override // p000X.C4BD
            public /* bridge */ /* synthetic */ InterfaceC88704Bn A03() {
                C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                long jA00 = AbstractC49552Gg.A00(this.A04, this.A00);
                Set set = C1H9.A00;
                if (!set.isEmpty()) {
                    ?? A0q = 0;
                    ?? A0q2 = 0;
                    for (Object obj : set) {
                        String[] strArr = ((AnonymousClass493) obj).A00;
                        if (AbstractC061004r.A0I("Litho.ComponentTree.Layout", strArr) || AbstractC061004r.A0I("*", strArr)) {
                            A0q2 = C18O.A0q(A0q2);
                            A0q2.add(obj);
                        }
                    }
                    if (A0q2 == 0) {
                        A0q2 = C17700kr.A00;
                    }
                    if (!A0q2.isEmpty()) {
                        for (Object obj2 : A0q2) {
                            if (obj2 instanceof C81963r9) {
                                A0q = C18O.A0q(A0q);
                                A0q.add(obj2);
                            }
                        }
                        if (A0q == 0) {
                            A0q = C17700kr.A00;
                        }
                        C24750yX.A0K(A0q, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.rendercore.debug.TraceListener<kotlin.Any?>>");
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        C2G5 c2g53 = this.A07;
                        linkedHashMapA10.put("root", AnonymousClass001.A0Y(c2g53.A01));
                        linkedHashMapA10.put("sizeConstraints", C49502Gb.A04(jA00));
                        int i7 = this.A03;
                        linkedHashMapA10.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, Integer.valueOf(i7));
                        linkedHashMapA10.put(Property.SYMBOL_Z_ORDER_SOURCE, C3DR.A00(this.A01));
                        ArrayList arrayListA1R = AnonymousClass177.A1R(A0q);
                        Iterator it = A0q.iterator();
                        while (it.hasNext()) {
                            C18P.A1N("Litho.ComponentTree.Layout", arrayListA1R, it);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jNanoTime = System.nanoTime();
                        int i8 = this.A02;
                        C2HB c2hbA00 = AbstractC49572Gi.A00(this.A05, this.A06, c2g53, this, this.A08, i7, i8, jA00);
                        C91774Qf c91774Qf = new C91774Qf("Litho.ComponentTree.Layout", String.valueOf(i8), linkedHashMapA10, jCurrentTimeMillis, System.nanoTime() - jNanoTime);
                        int i9 = 0;
                        for (Object obj3 : A0q) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            ((C81963r9) obj3).A03(c91774Qf, arrayListA1R.get(i9));
                            i9 = i10;
                        }
                        Iterator it2 = A0q2.iterator();
                        while (it2.hasNext()) {
                            C18O.A1J(c91774Qf, it2);
                        }
                        return c2hbA00;
                    }
                }
                C2G5 c2g54 = this.A07;
                int i11 = this.A03;
                int i12 = this.A02;
                return AbstractC49572Gi.A00(this.A05, this.A06, c2g54, this, this.A08, i11, i12, jA00);
            }

            @Override // p000X.C4BD
            public /* bridge */ /* synthetic */ InterfaceC88704Bn A04(InterfaceC88704Bn interfaceC88704Bn) {
                throw AnonymousClass001.A0q("LayoutTreeFuture cannot be resumed.");
            }

            @Override // p000X.C4BD
            public String A05() {
                return "layout";
            }

            @Override // p000X.C4BD
            public boolean A07(C4BD c4bd) {
                if (!(c4bd instanceof C49492Ga)) {
                    return false;
                }
                C49492Ga c49492Ga = (C49492Ga) c4bd;
                return this.A04 == c49492Ga.A04 && this.A00 == c49492Ga.A00 && C24750yX.areEqual(this.A07, c49492Ga.A07);
            }
        }, componentTree.A0c, componentTree.A0f, i8).A00;
        if (c2hb2 != null) {
            if (c44301x5 != null) {
                C2I8 c2i8 = c2hb2.A09;
                c44301x5.A01 = c2i8.A03;
                c44301x5.A00 = c2i8.A00;
            }
            synchronized (componentTree) {
                c2g52 = componentTree.A09;
            }
            if (c2g53 == c2g52) {
                C1GB c1gb = c2g53.A01;
                synchronized (componentTree) {
                    if (i42 <= componentTree.A00 || c2hb2.A04 || !A0E(componentTree, c2hb2, componentTree.A02, componentTree.A01)) {
                        z = false;
                    } else {
                        componentTree.A00 = i42;
                        c2hb2.A01();
                        componentTree.A05 = c2hb2;
                        c2hb2.A04 = true;
                        C1H9.A05("Litho.LayoutCommitted", new C63622uN(componentTree, 0), new Function1() { // from class: X.2IC
                            public final /* synthetic */ int A00;
                            public final /* synthetic */ int A01;
                            public final /* synthetic */ C2HB A02;

                            public /* synthetic */ C2IC(C2HB c2hb22, int i42, int i8) {
                                i = i42;
                                i = i8;
                                c2hb = c2hb22;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i7 = i;
                                int i8 = i;
                                C2HB c2hb3 = c2hb;
                                Map map = (Map) obj;
                                C18N.A1N(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, map, i7);
                                map.put(Property.SYMBOL_Z_ORDER_SOURCE, C3DR.A00(i8));
                                C2I8 c2i82 = c2hb3.A09;
                                map.put(Property.ICON_TEXT_FIT_WIDTH, Integer.valueOf(c2i82.A03));
                                map.put(Property.ICON_TEXT_FIT_HEIGHT, Integer.valueOf(c2i82.A00));
                                return C0Es.A00;
                            }
                        });
                        z = true;
                    }
                    C20H c20h2 = c2hb22.A0C;
                    arrayList = null;
                    if (z) {
                        C20H c20hAfE = componentTree.AfE();
                        if (c20hAfE != null) {
                            c20hAfE.A0A(c20h2);
                            Set set = c2hb22.A0A.A08;
                            LithoView lithoView = componentTree.A07;
                            if (lithoView != null && !set.isEmpty()) {
                                Set set2 = ((BaseMountingView) lithoView).A0K;
                                synchronized (set2) {
                                    set2.addAll(set);
                                }
                            }
                        }
                        if (componentTree.A0D != null) {
                            C2I8 c2i82 = c2hb22.A09;
                            i5 = c2i82.A03;
                            i6 = c2i82.A00;
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        for (C57162hE c57162hE : c2hb22.A09.A0K.keySet()) {
                            c57162hE.A01 = componentTree;
                            c57162hE.A00 = componentTree;
                        }
                        List list = componentTree.A0D;
                        if (list != null) {
                            arrayList = new ArrayList(list);
                        }
                    } else {
                        i5 = 0;
                        i6 = 0;
                    }
                }
                if (z) {
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C47K c47k = (C47K) it.next();
                            if (i8 != 5) {
                                z2 = false;
                                if (i8 == 4) {
                                    z2 = true;
                                }
                            }
                            c47k.CTw(i42, i5, i6, z2);
                        }
                    }
                    InterfaceC873444p interfaceC873444p = componentTree.A0B;
                    Runnable runnable = componentTree.A0Y;
                    interfaceC873444p.Co1(runnable);
                    if (AbstractC42311tU.A01()) {
                        A08(componentTree);
                    } else {
                        interfaceC873444p.Chm(runnable, interfaceC873444p.Bc3() ? "postBackgroundLayoutStateUpdated" : "");
                    }
                    C69923If c69923If = componentTree.A04;
                    if (c69923If != null) {
                        if (componentTree.A0V.A03.A01.A00 && "ComponentLayoutThread".equals(Thread.currentThread().getName())) {
                            c69923If.A04.run();
                            return;
                        }
                        InterfaceC873444p interfaceC873444p2 = c69923If.A03;
                        String strA0Z = interfaceC873444p2.Bc3() ? AbstractC10760Rg.A0Z("preallocateLayout ", c1gb.getSimpleName()) : "";
                        C24750yX.A0G(strA0Z, 0);
                        Runnable runnable2 = c69923If.A04;
                        interfaceC873444p2.Co1(runnable2);
                        interfaceC873444p2.Chm(runnable2, strA0Z);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.64z] */
    private void A0A(final C2G5 c2g5, C44301x5 c44301x5, final int i, final int i2, final int i3, boolean z) {
        boolean z2;
        if (i == 0 || i == 2 || i == 4 || i == 6) {
            z2 = true;
        } else {
            z2 = false;
            if (c44301x5 != null) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Cannot generate output for async layout calculation (source = ", ")", i));
            }
        }
        Object obj = this.A0b;
        synchronized (obj) {
            C1288064z c1288064z = this.A0J;
            if (c1288064z != null) {
                this.A0P.Co1(c1288064z);
                this.A0J = null;
            }
        }
        if (z2 || z) {
            A09(this, c2g5, c44301x5, i, i2, i3);
            return;
        }
        synchronized (obj) {
            this.A0J = new C46V(c2g5, i, i2, i3) { // from class: X.64z
                public static final String __redex_internal_original_name = "ComponentTree$DoLayoutRunnable";
                public final int A00;
                public final int A01;
                public final int A02;
                public final C2G5 A03;

                {
                    this.A03 = c2g5;
                    this.A01 = i;
                    this.A02 = i2;
                    this.A00 = i3;
                }

                @Override // p000X.C46V
                public void A00() {
                    ComponentTree.A09(this.A04, this.A03, null, this.A01, this.A02, this.A00);
                }
            };
            String strA0Z = "";
            if (this.A0P.Bc3()) {
                strA0Z = "doLayout ";
                C1GB c1gb = this.A03;
                if (c1gb != null) {
                    strA0Z = AbstractC10760Rg.A0Z("doLayout ", c1gb.getSimpleName());
                }
            }
            this.A0P.Chm(this.A0J, strA0Z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.5zM] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.5zM] */
    private void A0B(final String str) {
        InterfaceC873444p handlerC44511xU;
        AbstractC45231yj.A05.addAndGet(1L);
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            Log.w(AbstractC36434HSp.A00(195), "You cannot update state synchronously from a thread without a looper, using the default background layout thread instead");
            synchronized (this.A0e) {
                C127385zM c127385zM = this.A0L;
                if (c127385zM != null) {
                    this.A0P.Co1(c127385zM);
                }
                this.A0L = new C46V(str) { // from class: X.5zM
                    public static final String __redex_internal_original_name = "ComponentTree$UpdateStateSyncRunnable";
                    public final String A00;

                    {
                        this.A00 = str;
                    }

                    @Override // p000X.C46V
                    public void A00() {
                        this.A01.A0S(false, this.A00);
                    }
                };
                this.A0P.Chm(this.A0L, this.A0P.Bc3() ? AbstractC10760Rg.A0Z("updateStateSyncNoLooper ", str) : "");
            }
            return;
        }
        ThreadLocal threadLocal = A0i;
        Reference reference = (Reference) threadLocal.get();
        if (reference == null || (handlerC44511xU = (InterfaceC873444p) reference.get()) == null) {
            handlerC44511xU = new HandlerC44511xU(looperMyLooper);
            threadLocal.set(new WeakReference(handlerC44511xU));
        }
        C1H9.A05("Litho.StateUpdateEnqueued", new C5UG(this), new C5UH(this, str, true));
        synchronized (this.A0e) {
            C127385zM c127385zM2 = this.A0L;
            if (c127385zM2 != null) {
                handlerC44511xU.Co1(c127385zM2);
            }
            this.A0L = new C46V(str) { // from class: X.5zM
                public static final String __redex_internal_original_name = "ComponentTree$UpdateStateSyncRunnable";
                public final String A00;

                {
                    this.A00 = str;
                }

                @Override // p000X.C46V
                public void A00() {
                    this.A01.A0S(false, this.A00);
                }
            };
            handlerC44511xU.Chm(this.A0L, handlerC44511xU.Bc3() ? AbstractC10760Rg.A0Z("updateStateSync ", str) : "");
        }
    }

    private void A0C(String str) {
        C1H9.A05("Litho.StateUpdateEnqueued", new C5UG(this), new C5UH(this, str, false));
        C20C c20c = this.A0Z;
        if (c20c.A02.getAndIncrement() == 0) {
            AtomicReference atomicReference = c20c.A04;
            if (atomicReference.get() != null) {
                c20c.A03.set(str);
                ((Choreographer) atomicReference.get()).postFrameCallback(c20c.A00);
            }
        }
    }

    private boolean A0D() {
        C2HB c2hb;
        C2HB c2hb2 = this.A05;
        if (c2hb2 == null || c2hb2 == (c2hb = this.A06)) {
            return false;
        }
        this.A06 = c2hb2;
        C20H c20h = this.A0O;
        Set set = c2hb2.A0A.A08;
        C41681s6 c41681s6 = this.A0V;
        C24750yX.A0G(c41681s6, 0);
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C2IE c2ie = new C2IE(set, this.A0T, anonymousClass050.A0N);
        Runnable runnableDI0 = null;
        if (c20h != null) {
            try {
                runnableDI0 = c20h.A06.DI0(c2ie, c2hb2.A09.A0D);
                if (anonymousClass050.A0X) {
                    c20h.A0B(c2hb2.A0A.A07);
                    c20h.A0A(c2hb2.A0C);
                }
                runnableDI0.run();
            } catch (Throwable th) {
                if (runnableDI0 != null) {
                    runnableDI0.run();
                }
                throw th;
            }
        }
        if ((c2hb == null || (c2hb.A0A.A01 instanceof C479929i)) && (c2hb2.A0A.A01 instanceof C479929i)) {
            return false;
        }
        if (c20h != null) {
            List list = c2hb2.A03;
            c2hb2.A03 = null;
            if (list != null) {
                c20h.A0D(list);
            }
        }
        LithoView lithoView = this.A07;
        if (lithoView != null) {
            ((BaseMountingView) lithoView).A09 = true;
            ((BaseMountingView) lithoView).A0G.setEmpty();
        }
        return true;
    }

    public static boolean A0E(ComponentTree componentTree, C2HB c2hb, int i, int i2) {
        return c2hb != null && c2hb.A03(i, i2) && C466423l.A01(componentTree.A0U) == c2hb.A0F;
    }

    public synchronized C20H A0F() {
        C20H c20h;
        C2HB c2hb;
        C20H c20hAfE = AfE();
        c20h = c20hAfE == null ? new C20H(null) : new C20H(c20hAfE);
        C41681s6 c41681s6 = this.A0V;
        C24750yX.A0G(c41681s6, 0);
        if (c41681s6.A03.A01.A0X && (c2hb = this.A06) != null) {
            c20h.A08(c2hb);
        }
        return c20h;
    }

    public synchronized String A0G() {
        C1GB c1gb;
        c1gb = this.A03;
        return c1gb == null ? null : c1gb.getSimpleName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00c4 A[Catch: all -> 0x00e9, TRY_LEAVE, TryCatch #3 {all -> 0x00e9, blocks: (B:163:0x000b, B:165:0x000f, B:167:0x001b, B:169:0x0021, B:171:0x0025, B:173:0x002b, B:174:0x0032, B:176:0x0038, B:178:0x003c, B:179:0x0044, B:191:0x0077, B:192:0x0079, B:193:0x007c, B:190:0x006c, B:180:0x0048, B:182:0x004c, B:184:0x0050, B:185:0x0058, B:187:0x0067, B:186:0x005c, B:194:0x0081, B:198:0x008c, B:200:0x009e, B:202:0x00a4, B:204:0x00aa, B:206:0x00ae, B:208:0x00b4, B:210:0x00b8, B:212:0x00be, B:213:0x00c4, B:220:0x00e8, B:195:0x0082, B:197:0x008b, B:216:0x00cc, B:217:0x00e5), top: B:231:0x000b, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0H() {
        List list;
        C66062yv c66062yv;
        AbstractC42311tU.A00();
        LithoView lithoView = this.A07;
        if (lithoView == null) {
            throw AnonymousClass001.A0P("Trying to attach a ComponentTree without a set View");
        }
        this.A0E = true;
        try {
            C20O c20o = this.A0a;
            if (c20o != null) {
                ComponentTree componentTree = c20o.A02;
                if (componentTree.A0V.A03.A01.A0O) {
                    AnonymousClass050 anonymousClass050A0g = lithoView.A0g();
                    if (anonymousClass050A0g != null && anonymousClass050A0g.A0J) {
                        c20o.A01 = true;
                        if (c20o.A00 == null) {
                            c20o.A00 = AnonymousClass001.A0u(2);
                        }
                    }
                    for (final ViewParent parent = lithoView.getParent(); parent != null; parent = parent.getParent()) {
                        if (parent instanceof ViewPager) {
                            ViewPager viewPager = (ViewPager) parent;
                            final C64J c64j = new C64J(viewPager, componentTree);
                            try {
                                viewPager.A0U(c64j);
                            } catch (ConcurrentModificationException unused) {
                                ((View) parent).postOnAnimation(new Runnable() { // from class: X.3Xp
                                    public static final String __redex_internal_original_name = "IncrementalMountHelper$onAttach$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ((ViewPager) parent).A0U(c64j);
                                    }
                                });
                            }
                            list = c20o.A03;
                            c66062yv = c64j;
                        } else {
                            if (c20o.A01 && (parent instanceof ViewPager2)) {
                                ViewPager2 viewPager2 = (ViewPager2) parent;
                                final C66062yv c66062yv2 = new C66062yv(viewPager2, componentTree);
                                try {
                                    viewPager2.A07(c66062yv2);
                                } catch (ConcurrentModificationException unused2) {
                                    ((View) parent).postOnAnimation(new Runnable() { // from class: X.3Xq
                                        public static final String __redex_internal_original_name = "IncrementalMountHelper$onAttach$2";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ((ViewPager2) parent).A07(c66062yv2);
                                        }
                                    });
                                }
                                list = c20o.A00;
                                if (list != null) {
                                    c66062yv = c66062yv2;
                                }
                            }
                        }
                        list.add(c66062yv);
                    }
                }
            }
            synchronized (this) {
                this.A0F = true;
                A0D();
                if (this.A03 == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Trying to attach a ComponentTree with a null root. Is released: ");
                    sbA0k.append(this.A0S);
                    sbA0k.append(", Released Component name is: ");
                    throw AnonymousClass001.A0Q(this.A0C, sbA0k);
                }
            }
            int measuredWidth = this.A07.getMeasuredWidth();
            int measuredHeight = this.A07.getMeasuredHeight();
            LithoView lithoView2 = this.A07;
            if (lithoView2.A09 || lithoView2.getMeasuredHeight() != 0 || lithoView2.getMeasuredWidth() != 0) {
                C2HB c2hb = this.A06;
                if (c2hb != null) {
                    C2I8 c2i8 = c2hb.A09;
                    if (c2i8.A03 == measuredWidth && c2i8.A00 == measuredHeight) {
                        LithoView lithoView3 = this.A07;
                        if (!((BaseMountingView) lithoView3).A09) {
                            ((BaseMountingView) lithoView3).A0J.A0E();
                        }
                    } else {
                        this.A07.requestLayout();
                    }
                }
            }
        } finally {
            this.A0E = false;
        }
    }

    public void A0I() {
        List<C66062yv> list;
        AbstractC42311tU.A00();
        C20O c20o = this.A0a;
        if (c20o != null) {
            List<C64J> list2 = c20o.A03;
            for (final C64J c64j : list2) {
                c64j.A00.clear();
                final ViewPager viewPager = (ViewPager) c64j.A01.get();
                if (viewPager != null) {
                    viewPager.postOnAnimation(new Runnable() { // from class: X.64P
                        public static final String __redex_internal_original_name = "IncrementalMountHelper$ViewPagerListener$release$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            viewPager.A0V(c64j);
                        }
                    });
                }
            }
            list2.clear();
            if (c20o.A01 && (list = c20o.A00) != null) {
                for (final C66062yv c66062yv : list) {
                    c66062yv.A00.clear();
                    final ViewPager2 viewPager2 = (ViewPager2) c66062yv.A01.get();
                    if (viewPager2 != null) {
                        viewPager2.postOnAnimation(new Runnable() { // from class: X.3Xo
                            public static final String __redex_internal_original_name = "IncrementalMountHelper$ViewPager2Listener$release$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewPager2 viewPager22 = viewPager2;
                                viewPager22.A05.A00.remove(c66062yv);
                            }
                        });
                    }
                }
                list.clear();
            }
        }
        synchronized (this) {
            this.A0F = false;
        }
    }

    public void A0J() {
        AbstractC42311tU.A00();
        LithoView lithoView = this.A07;
        if (lithoView != null && ((BaseMountingView) lithoView).A0A) {
            throw AnonymousClass001.A0P("Releasing a ComponentTree that is currently being mounted");
        }
        synchronized (this) {
            C20C c20c = this.A0Z;
            c20c.A02.set(0);
            c20c.A05.A0B.Co1(c20c.A01);
            AtomicReference atomicReference = c20c.A04;
            if (atomicReference.get() != null) {
                ((Choreographer) atomicReference.get()).removeFrameCallback(c20c.A00);
            }
            this.A0B.Co1(this.A0Y);
            Object obj = this.A0b;
            synchronized (obj) {
                try {
                    C465623c c465623c = this.A0K;
                    if (c465623c != null) {
                        this.A0P.Co1(c465623c);
                        this.A0K = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (obj) {
                try {
                    C1288064z c1288064z = this.A0J;
                    if (c1288064z != null) {
                        this.A0P.Co1(c1288064z);
                        this.A0J = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (this.A0e) {
                try {
                    C127385zM c127385zM = this.A0L;
                    if (c127385zM != null) {
                        this.A0P.Co1(c127385zM);
                        this.A0L = null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            synchronized (this.A0d) {
                try {
                    List list = this.A0g;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((C4BD) it.next()).A06();
                    }
                    list.clear();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            synchronized (this.A0c) {
                try {
                    List list2 = this.A0f;
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((C4BD) it2.next()).A06();
                    }
                    list2.clear();
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            C69923If c69923If = this.A04;
            if (c69923If != null) {
                c69923If.A03.Co1(c69923If.A04);
            }
            C1GB c1gb = this.A03;
            if (c1gb != null) {
                this.A0C = c1gb.getSimpleName();
            }
            LithoView lithoView2 = this.A07;
            if (lithoView2 != null) {
                lithoView2.A13(null);
            }
            this.A0S = true;
            this.A03 = null;
            try {
                C2HB c2hb = this.A05;
                if (c2hb != null) {
                    C20B c20b = this.A0X;
                    C24750yX.A0G(c20b, 0);
                    C64652wN c64652wN = c2hb.A09.A0A;
                    if (c64652wN != null) {
                        C0K4 c0k4 = c64652wN.A00;
                        if (!((Map) c0k4.getValue()).isEmpty()) {
                            Iterator itA0v = C18O.A0v((Map) c0k4.getValue());
                            while (itA0v.hasNext()) {
                                Object obj2 = ((Map) c0k4.getValue()).get(itA0v.next());
                                if (obj2 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C64642wM c64642wM = (C64642wM) obj2;
                                List list3 = c64642wM.A03;
                                int size = list3.size();
                                for (int i = 0; i < size; i++) {
                                    AnonymousClass260 anonymousClass260 = (AnonymousClass260) list3.get(i);
                                    C41681s6 c41681s6 = anonymousClass260.A05;
                                    C24750yX.A0K(anonymousClass260.A04, "null cannot be cast to non-null type com.facebook.litho.SpecGeneratedComponent");
                                    c20b.A00(c64642wM.A02, c41681s6.A0O());
                                }
                            }
                        }
                    }
                }
                this.A0X.A00.clear();
                C20H c20h = this.A0O;
                if (c20h != null) {
                    C4I3 c4i3 = c20h.A06;
                    c20h.A05();
                    if (c4i3 != null) {
                        c4i3.BuR();
                    }
                }
                this.A06 = null;
                this.A05 = null;
                this.A0N = null;
                this.A0O = null;
                this.A0D = null;
                this.A09 = null;
            } catch (Throwable th6) {
                throw th6;
            }
        }
        List list4 = this.A0Q;
        if (list4 != null) {
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                AbstractC42901uW.A03(null, ((C2OC) it3.next()).A00.A01);
            }
            this.A0Q = null;
        }
    }

    public void A0K(int i, int i2) {
        A06(null, null, null, null, i, i2, 3, -1, true, false);
    }

    public void A0L(C1GB c1gb) {
        A04(c1gb, this, null, null, -1, -1, 0, -1, false);
    }

    public void A0M(C1GB c1gb) {
        A04(c1gb, this, null, null, -1, -1, 1, -1, true);
    }

    public void A0N(C47K c47k) {
        if (c47k != null) {
            synchronized (this) {
                List arrayList = this.A0D;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.A0D = arrayList;
                }
                arrayList.add(c47k);
            }
        }
    }

    public void A0O(C47K c47k) {
        if (c47k != null) {
            synchronized (this) {
                List list = this.A0D;
                if (list != null) {
                    list.remove(c47k);
                }
            }
        }
    }

    public synchronized void A0P(InterfaceC78153k7 interfaceC78153k7) {
        LifecycleOwner lifecycleOwnerAw5;
        if (this.A08 != null) {
            throw AnonymousClass001.A0P("Already subscribed");
        }
        this.A08 = interfaceC78153k7;
        interfaceC78153k7.A6H(this);
        if (!AnonymousClass050.defaultInstance.A0M && (interfaceC78153k7 instanceof InterfaceC127355zJ) && (lifecycleOwnerAw5 = ((InterfaceC127355zJ) interfaceC78153k7).Aw5()) != null) {
            A03(lifecycleOwnerAw5, this);
        }
    }

    public void A0Q(C44301x5 c44301x5, int i, int i2) {
        A06(null, c44301x5, null, null, i, i2, 2, -1, false, false);
    }

    public void A0R(InterfaceC873444p interfaceC873444p) {
        synchronized (this.A0e) {
            C127385zM c127385zM = this.A0L;
            if (c127385zM != null) {
                this.A0P.Co1(c127385zM);
            }
        }
        InterfaceC44258Ktf c3re = AnonymousClass050.customLayoutHandlerProvider;
        if (c3re == null) {
            c3re = new InterfaceC44258Ktf() { // from class: X.3RE
                @Override // p000X.InterfaceC44258Ktf
                public InterfaceC873444p BBV() {
                    Looper looperA00 = ComponentTree.A00();
                    C24750yX.A0G(looperA00, 1);
                    return new HandlerC44511xU(looperA00);
                }
            };
        }
        if (interfaceC873444p == null) {
            interfaceC873444p = c3re.BBV();
        }
        this.A0P = AbstractC29641Kf.A00(interfaceC873444p);
    }

    public void A0S(boolean z, String str) {
        synchronized (this) {
            if (this.A03 == null) {
                return;
            }
            C20C c20c = this.A0Z;
            c20c.A02.set(0);
            AtomicReference atomicReference = c20c.A04;
            if (atomicReference.get() != null) {
                ((Choreographer) atomicReference.get()).removeFrameCallback(c20c.A00);
            }
            A06(this.A03, null, null, str, -1, -1, z ? 5 : 4, -1, z, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0T(int[] iArr, int i, int i2, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        AbstractC42311tU.A00();
        this.A0R = true;
        try {
            synchronized (this) {
                try {
                    if (A0E(this, this.A05, i, i2)) {
                        A0D();
                    }
                    C2HB c2hb = this.A06;
                    if (c2hb == null || AbstractC49512Gc.A03(c2hb.A09.A04) != i) {
                        z2 = false;
                    } else {
                        z2 = true;
                        if (AbstractC49512Gc.A02(this.A06.A09.A04) != i2) {
                        }
                    }
                    C2HB c2hb2 = this.A06;
                    C1GB c1gb = this.A03;
                    int i4 = c1gb != null ? c1gb.mId : -1;
                    if (c2hb2 != null && c2hb2.A0A.A01.mId == i4 && c2hb2.A03(i, i2)) {
                        z3 = true;
                        if (C466423l.A01(this.A0U) != c2hb2.A0F) {
                        }
                    } else {
                        z3 = false;
                    }
                    if ((this.A0V.A03.A01.A0R && z2) || z3) {
                        C2I8 c2i8 = this.A06.A09;
                        iArr[0] = c2i8.A03;
                        iArr[1] = c2i8.A00;
                        z4 = false;
                    } else {
                        C1H9.A05("RenderOnMainThreadStarted", new C63622uN(this, 2), new Function1() { // from class: X.2Cw
                            public final /* synthetic */ int A00;
                            public final /* synthetic */ int A01;
                            public final /* synthetic */ C2HB A03;

                            public /* synthetic */ C48732Cw(C2HB c2hb3, int i5, int i22) {
                                c2hb = c2hb3;
                                i = i5;
                                i = i22;
                            }

                            public static final String A00(int i5) {
                                String str;
                                if (i5 == -1) {
                                    return "NONE";
                                }
                                int mode = View.MeasureSpec.getMode(i5);
                                int size = View.MeasureSpec.getSize(i5);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                if (mode == Integer.MIN_VALUE) {
                                    str = "AT_MOST ";
                                } else if (mode == 0) {
                                    str = "UNSPECIFIED ";
                                } else if (mode != 1073741824) {
                                    sbA0k.append(mode);
                                    str = " ";
                                } else {
                                    str = "EXACTLY ";
                                }
                                sbA0k.append(str);
                                sbA0k.append(size);
                                return sbA0k.toString();
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                ComponentTree componentTree = this.A02;
                                C2HB c2hb3 = c2hb;
                                int i5 = i;
                                int i6 = i;
                                Map map = (Map) obj;
                                C1GB c1gb2 = componentTree.A03;
                                map.put("root", c1gb2 != null ? c1gb2.getSimpleName() : "");
                                map.put("breadcrumb", null);
                                map.put("has_main_thread_layout_state", Boolean.valueOf(AnonymousClass001.A1S(c2hb3)));
                                map.put("size_specs_match", true);
                                map.put("id_match", true);
                                if (c2hb3 != null) {
                                    C1GB c1gb3 = componentTree.A03;
                                    int i7 = c1gb3 != null ? c1gb3.mId : -1;
                                    int i8 = c2hb3.A0A.A01.mId;
                                    boolean zA03 = c2hb3.A03(i5, i6);
                                    boolean z5 = (i8 == i7 || i7 == -1) ? false : true;
                                    if (!zA03) {
                                        C18N.A1O("size_specs_match", false, map);
                                        long j = c2hb3.A09.A04;
                                        map.put("current_width_spec", Integer.valueOf(AbstractC49512Gc.A03(j)));
                                        map.put("current_height_spec", Integer.valueOf(AbstractC49512Gc.A02(j)));
                                        map.put("current_size_constraint", AbstractC10760Rg.A0x("w: ", A00(AbstractC49512Gc.A03(j)), ", h: ", A00(AbstractC49512Gc.A02(j))));
                                        C18N.A1N("widthSpec", map, i5);
                                        C18N.A1N("heightSpec", map, i6);
                                        map.put("size_constraint", AbstractC10760Rg.A0x("w: ", A00(i5), ", h: ", A00(i6)));
                                    }
                                    if (!z5) {
                                        C18N.A1O("id_match", false, map);
                                        C18N.A1N("root_id", map, i7);
                                        C18N.A1N("current_root_id", map, i8);
                                    }
                                }
                                return C0Es.A00;
                            }
                        });
                        z4 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z4 || z) {
                C44301x5 c44301x5 = new C44301x5();
                A06(null, c44301x5, null, null, i5, i22, 6, -1, false, z);
                synchronized (this) {
                    try {
                        if (this.A0S) {
                            throw AnonymousClass001.A0T("Tree is released during measure!");
                        }
                        A0D();
                        C2HB c2hb3 = this.A06;
                        if (c2hb3 != null) {
                            C2I8 c2i82 = c2hb3.A09;
                            iArr[0] = c2i82.A03;
                            i3 = c2i82.A00;
                        } else {
                            iArr[0] = c44301x5.A01;
                            i3 = c44301x5.A00;
                        }
                        iArr[1] = i3;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                A06(null, null, null, null, i5, i22, 7, -1, true, false);
            }
        } finally {
            this.A0R = false;
        }
    }

    @Override // p000X.C49K
    public void A78(C2OC c2oc) {
        AbstractC42311tU.A00();
        List arrayList = this.A0Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A0Q = arrayList;
        }
        arrayList.add(c2oc);
    }

    @Override // p000X.C4BP
    public synchronized AbstractC64162vT A99(AbstractC64162vT abstractC64162vT, String str, boolean z) {
        C20H c20hBLf = BLf();
        if (this.A03 == null || c20hBLf == null) {
            return abstractC64162vT;
        }
        return c20hBLf.A02(abstractC64162vT, str, z);
    }

    @Override // p000X.C4BP
    public boolean ADg(C2JH c2jh, Object obj, boolean z) {
        C20H c20hAfE = AfE();
        if (c20hAfE == null) {
            return false;
        }
        C24750yX.A0G(c2jh, 0);
        return c20hAfE.A0E(c2jh, new C61792r9(obj, 5), z);
    }

    @Override // p000X.C4BP
    public boolean ADh(C2JH c2jh, Function1 function1, boolean z) {
        C20H c20hAfE = AfE();
        if (c20hAfE == null) {
            return false;
        }
        return c20hAfE.A0E(c2jh, function1, z);
    }

    @Override // p000X.C4BP
    public synchronized Object AdD(Object obj, String str, int i, boolean z) {
        C20H c20h;
        if (this.A0S || (c20h = this.A0O) == null) {
            return null;
        }
        return c20h.A03(obj, str, i, z);
    }

    @Override // p000X.C4BC
    public synchronized C20H AfE() {
        return this.A0N;
    }

    @Override // p000X.C4BP
    public C52052Sj An1(C57162hE c57162hE, int i) {
        C20H c20h = this.A0O;
        if (c20h == null) {
            return null;
        }
        return c20h.A00(c57162hE, i);
    }

    @Override // p000X.C4BP
    public C52052Sj An2(String str) {
        C20H c20h = this.A0O;
        if (c20h == null) {
            return null;
        }
        return c20h.A01(str);
    }

    @Override // p000X.InterfaceC89364Et
    public View B19() {
        return this.A07;
    }

    @Override // p000X.C4BC
    public synchronized C20H BLf() {
        return this.A0O;
    }

    @Override // p000X.C4BP
    public boolean BXe() {
        C20H c20hBLf = BLf();
        if (c20hBLf == null) {
            return false;
        }
        return c20hBLf.A05.A01;
    }

    @Override // p000X.C49K
    public synchronized boolean BaW() {
        return this.A0S;
    }

    @Override // p000X.C4BQ
    public void CG4(Integer num) {
        LithoView lithoView;
        boolean z;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            lithoView = this.A07;
            if (lithoView == null) {
                return;
            } else {
                z = true;
            }
        } else {
            if (iIntValue != 1) {
                A0J();
                InterfaceC78153k7 interfaceC78153k7 = this.A08;
                if (interfaceC78153k7 != null) {
                    interfaceC78153k7.Cos(this);
                    this.A08 = null;
                    return;
                }
                return;
            }
            lithoView = this.A07;
            if (lithoView == null) {
                return;
            } else {
                z = false;
            }
        }
        lithoView.A0s(z);
    }

    @Override // p000X.C4BP
    public synchronized void Ck0(Object obj, Object obj2, String str, int i, boolean z) {
        C20H c20h;
        if (!this.A0S && (c20h = this.A0O) != null) {
            c20h.A0C(obj, obj2, str, i, z);
        }
    }

    @Override // p000X.C4BP
    public void CpO(String str, boolean z) {
        C20H c20hAfE = AfE();
        if (this.A0S || c20hAfE == null) {
            return;
        }
        C24750yX.A0G(str, 0);
        C20I c20i = z ? c20hAfE.A03 : c20hAfE.A04;
        synchronized (c20i) {
            c20i.A06.remove(str);
        }
    }

    @Override // p000X.C4BP
    public void Cz5(boolean z) {
        C20H c20hBLf = BLf();
        if (c20hBLf != null) {
            c20hBLf.A05.A01 = z;
        }
    }

    @Override // p000X.C4BP
    public final void DIA(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        synchronized (this) {
            if (this.A03 == null) {
                return;
            }
            C20H c20hAfE = AfE();
            if (c20hAfE != null) {
                c20hAfE.A07(interfaceC76693fn, c2jh, z);
            }
            AbstractC45231yj.A04.addAndGet(1L);
            A0C(str);
        }
    }

    @Override // p000X.C4BP
    public final void DIB(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        synchronized (this) {
            if (this.A03 == null) {
                return;
            }
            C20H c20hAfE = AfE();
            if (c20hAfE != null) {
                c20hAfE.A07(interfaceC76693fn, c2jh, z);
            }
            A0B(str);
        }
    }

    @Override // p000X.C4BP
    public void DJH(C52122Sr c52122Sr, String str, String str2, boolean z) {
        synchronized (this) {
            if (this.A03 == null) {
                return;
            }
            C20H c20hAfE = AfE();
            if (c20hAfE != null) {
                c20hAfE.A09(c52122Sr, str, false, z);
            }
            AbstractC45231yj.A04.addAndGet(1L);
            A0C(str2);
        }
    }

    @Override // p000X.C4BP
    public synchronized void DJI(C52122Sr c52122Sr, String str, boolean z) {
        if (this.A03 != null) {
            C20H c20hAfE = AfE();
            C20H c20hBLf = BLf();
            C41681s6 c41681s6 = this.A0V;
            C24750yX.A0G(c41681s6, 0);
            if (c41681s6.A03.A01.A0X) {
                if (c20hAfE != null && c20hBLf != null) {
                    c20hAfE.A09(c52122Sr, str, false, z);
                    C24750yX.A0G(c52122Sr, 1);
                    C20I c20i = z ? c20hBLf.A03 : c20hBLf.A04;
                    synchronized (c20i) {
                        Map map = c20i.A04;
                        List arrayList = (List) map.get(str);
                        if (arrayList == null) {
                            arrayList = new ArrayList(4);
                            map.put(str, arrayList);
                        }
                        arrayList.add(c52122Sr);
                    }
                }
            } else if (c20hBLf != null) {
                c20hBLf.A09(c52122Sr, str, true, z);
            }
        }
    }

    @Override // p000X.C4BP
    public void DJJ(C52122Sr c52122Sr, String str, String str2, boolean z) {
        synchronized (this) {
            if (this.A03 == null) {
                return;
            }
            C20H c20hAfE = AfE();
            if (c20hAfE != null) {
                try {
                    c20hAfE.A09(c52122Sr, str, false, z);
                } catch (Exception e) {
                    C41681s6 c41681s6 = this.A0V;
                    c41681s6.A03.A01.A01.A02(c41681s6, e);
                    throw C0RU.createAndThrow();
                }
            }
            A0B(str2);
        }
    }

    public LithoView getLithoView() {
        return this.A07;
    }
}
