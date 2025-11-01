package com.facebook.litho;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Deprecated;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC41751sD;
import p000X.AbstractC42111su;
import p000X.AbstractC42171t9;
import p000X.AbstractC42201tE;
import p000X.AbstractC42311tU;
import p000X.AbstractC45231yj;
import p000X.AbstractC51872Rq;
import p000X.AbstractC65272xU;
import p000X.AnonymousClass001;
import p000X.AnonymousClass050;
import p000X.AnonymousClass488;
import p000X.B51;
import p000X.BSk;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C123385rQ;
import p000X.C18N;
import p000X.C18P;
import p000X.C1HA;
import p000X.C20H;
import p000X.C20L;
import p000X.C20X;
import p000X.C20Y;
import p000X.C20Z;
import p000X.C24750yX;
import p000X.C26753Cj0;
import p000X.C28901Gt;
import p000X.C2HB;
import p000X.C2IB;
import p000X.C2IT;
import p000X.C2JH;
import p000X.C2JP;
import p000X.C2JQ;
import p000X.C2Nt;
import p000X.C2S3;
import p000X.C3HC;
import p000X.C41671s5;
import p000X.C41681s6;
import p000X.C41761sE;
import p000X.C42101st;
import p000X.C42121sv;
import p000X.C42131sw;
import p000X.C42181tA;
import p000X.C459220a;
import p000X.C459320b;
import p000X.C459420c;
import p000X.C459520d;
import p000X.C459620e;
import p000X.C460020i;
import p000X.C460120j;
import p000X.C49F;
import p000X.C65182xJ;
import p000X.C79313mN;
import p000X.InterfaceC163547kd;
import p000X.InterfaceC75373cw;
import p000X.InterfaceC75923eB;
import p000X.InterfaceC75933eC;
import p000X.InterfaceC88734Bq;
import p000X.InterfaceC89594Fw;

/* loaded from: classes2.dex */
public abstract class BaseMountingView extends ComponentHost implements InterfaceC75923eB, InterfaceC75933eC, InterfaceC75373cw {
    public int A00;
    public int A01;
    public int A02;
    public LifecycleOwner A03;
    public C20X A04;
    public C26753Cj0 A05;
    public Deque A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final int A0F;
    public final Rect A0G;
    public final Rect A0H;
    public final C42101st A0I;
    public final C42131sw A0J;
    public final Set A0K;
    public static final C41671s5 A0M = new C41671s5();
    public static final Rect A0L = new Rect();

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseMountingView(Context context, AttributeSet attributeSet) {
        C24750yX.A0G(context, 1);
        Context context2 = new C41681s6(context).A0C;
        C24750yX.A0C(context2);
        super(context2, attributeSet, null);
        this.A0G = new Rect();
        this.A01 = -1;
        this.A00 = -1;
        C42101st c42101st = new C42101st(this);
        this.A0I = c42101st;
        this.A0J = new C42131sw(c42101st, this, ComponentsSystrace.A00);
        this.A0H = new Rect();
        this.A0F = AbstractC42201tE.A00(this);
        this.A0K = new LinkedHashSet();
    }

    public static final int A08(BaseMountingView baseMountingView, C2IT c2it, final AnonymousClass488 anonymousClass488, int i, boolean z) {
        C20L c20l;
        if (c2it != null) {
            C20H c20hA0f = baseMountingView.A0f();
            if (c20hA0f == null || (c20l = c20hA0f.A05) == null || !c20l.A00) {
                C2S3 c2s3 = c2it.A00;
                if (c2s3 != null) {
                    final C2HB c2hbA0e = baseMountingView.A0e();
                    if (c2hbA0e == null) {
                        throw C18N.A0j();
                    }
                    InterfaceC89594Fw interfaceC89594Fw = AbstractC51872Rq.A01;
                    return (int) c2s3.A04.CsE(new C123385rQ(c2hbA0e.A0B, anonymousClass488), new InterfaceC163547kd(c2hbA0e, anonymousClass488) { // from class: X.2xT
                        public final C2HB A00;
                        public final AnonymousClass488 A01;

                        {
                            this.A00 = c2hbA0e;
                            this.A01 = anonymousClass488;
                        }

                        @Override // p000X.InterfaceC163547kd
                        public C123475rZ AZ7(C123385rQ c123385rQ) {
                            throw AnonymousClass001.A0p();
                        }

                        @Override // p000X.InterfaceC163547kd
                        public float Ahz(C123385rQ c123385rQ) {
                            return this.A01.AVu((C2I1) this.A00.A09.A05.A06(0L));
                        }
                    });
                }
            } else if (!z) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1s5] */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.fragment.app.Fragment] */
    private final void A09() {
        LifecycleOwner lifecycleOwnerA00;
        if (this.A08) {
            return;
        }
        this.A08 = true;
        C41671s5 c41671s5A02 = A0M;
        if (AnonymousClass050.defaultInstance.A0G) {
            try {
                c41671s5A02 = C0X0.A02(this);
                lifecycleOwnerA00 = c41671s5A02;
            } catch (IllegalStateException unused) {
                Context context = getContext();
                C24750yX.A0C(context);
                lifecycleOwnerA00 = C41671s5.A00(context, c41671s5A02);
            }
        } else {
            lifecycleOwnerA00 = ViewTreeLifecycleOwner.get(this);
        }
        if (lifecycleOwnerA00 != null && !C24750yX.areEqual(this.A03, lifecycleOwnerA00)) {
            LifecycleOwner lifecycleOwner = this.A03;
            this.A03 = lifecycleOwnerA00;
            A0q(lifecycleOwner, lifecycleOwnerA00);
        }
        A0i();
    }

    private final void A0A() {
        if (A0u() && (getParent() instanceof View)) {
            Object parent = getParent();
            C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.View");
            int width = ((View) parent).getWidth();
            Object parent2 = getParent();
            C24750yX.A0K(parent2, "null cannot be cast to non-null type android.view.View");
            int height = ((View) parent2).getHeight();
            int translationX = (int) getTranslationX();
            int translationY = (int) getTranslationY();
            int top = getTop() + translationY;
            int bottom = getBottom() + translationY;
            int left = getLeft() + translationX;
            int right = getRight() + translationX;
            Rect rect = this.A0G;
            if (left < 0 || top < 0 || right > width || bottom > height || rect.left < 0 || rect.top < 0 || rect.right > width || rect.bottom > height || rect.width() != getWidth() || rect.height() != getHeight()) {
                Rect rect2 = new Rect();
                if (getLocalVisibleRect(rect2)) {
                    Bmr(rect2, true);
                }
            }
        }
    }

    private final synchronized void A0B() {
        C26753Cj0 c26753Cj0 = this.A05;
        if (c26753Cj0 != null) {
            B51 b51 = c26753Cj0.A00;
            int height = b51.A00;
            if (height == 0) {
                height = getHeight();
                b51.A00 = height;
            }
            B51.A01(new BSk(b51.A01.A02, height != getHeight()), b51);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0C(Rect rect) {
        boolean z;
        Rect rect2;
        C2HB c2hbA0e;
        C20L c20l;
        AbstractC42311tU.A00();
        AnonymousClass050 anonymousClass050A0g = A0g();
        if (anonymousClass050A0g != null) {
            z = anonymousClass050A0g.A0H;
        }
        if (A0u()) {
            if (z && C24750yX.areEqual(rect, this.A0G)) {
                return;
            }
            if (rect == null) {
                rect2 = new Rect();
                if (!getLocalVisibleRect(rect2)) {
                }
                A0p(rect2, true);
            }
            rect2 = new Rect(rect);
            if ((!z || rect == null || !rect.isEmpty()) && ((c2hbA0e = A0e()) == null || !c2hbA0e.A09.A0R)) {
                if (!A0u()) {
                    return;
                }
                C20H c20hA0f = A0f();
                if ((c20hA0f != null && (c20l = c20hA0f.A05) != null && c20l.A00) || c2hbA0e == null) {
                    return;
                }
                if ((c2hbA0e.A00 == null || rect2.height() != 0) && (c2hbA0e.A01 == null || rect2.width() != 0)) {
                    return;
                }
            }
            A0p(rect2, true);
        }
    }

    private final void A0D(Rect rect) {
        if (A0e() == null || !A0w()) {
            return;
        }
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("BaseMountingView.processVisibilityOutputs");
            }
            C2HB c2hbA0e = A0e();
            if (c2hbA0e == null) {
                Log.w("BaseMountingView", "Main Thread Layout state is not found");
            } else {
                c2hbA0e.A05 = true;
                C20X c20x = this.A04;
                if (c20x != null) {
                    if (rect == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    boolean z = this.A09;
                    C42131sw c42131sw = c20x.A06;
                    C20Z c20z = c42131sw.A01;
                    if (c20z != null) {
                        c20z.A03();
                    }
                    C459220a c459220a = c20x.A05;
                    if (c459220a != null) {
                        if (!z) {
                            Object obj = c459220a.A01;
                            if (obj instanceof C49F) {
                                ((C49F) obj).CeV(rect, c459220a);
                            }
                        } else if (C460020i.A05(c459220a)) {
                            C460020i.A02(rect, c20x.A05, true);
                        }
                    }
                    C20Z c20z2 = c42131sw.A01;
                    if (c20z2 != null) {
                        c20z2.A02();
                    }
                }
                Rect rect2 = this.A0G;
                if (rect == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                rect2.set(rect);
            }
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A00();
            }
        } catch (Throwable th) {
            C18P.A0u();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:251:0x007a A[Catch: Exception -> 0x026a, all -> 0x028a, TryCatch #2 {Exception -> 0x026a, blocks: (B:221:0x0011, B:223:0x0017, B:227:0x001e, B:229:0x0022, B:230:0x0026, B:231:0x002a, B:233:0x0032, B:234:0x0033, B:235:0x0041, B:242:0x0060, B:243:0x0061, B:245:0x0068, B:247:0x006c, B:249:0x0076, B:273:0x00d9, B:274:0x00e5, B:295:0x0147, B:296:0x0148, B:298:0x0163, B:322:0x01d5, B:363:0x0266, B:364:0x0269, B:323:0x01d9, B:326:0x01e5, B:328:0x01f3, B:330:0x01fe, B:332:0x0206, B:334:0x0213, B:335:0x0219, B:337:0x021d, B:339:0x0223, B:340:0x0227, B:342:0x0238, B:345:0x0241, B:251:0x007a, B:253:0x0088, B:254:0x008d, B:256:0x0091, B:257:0x0096, B:259:0x009a, B:260:0x009f, B:262:0x00a3, B:263:0x00a8, B:265:0x00ac, B:266:0x00b1, B:268:0x00b5, B:269:0x00ba, B:272:0x00d1, B:355:0x025a, B:357:0x0260, B:360:0x0263), top: B:390:0x0011, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0142 A[EDGE_INSN: B:293:0x0142->B:406:0x00ea BREAK  A[LOOP:2: B:283:0x010a->B:294:0x0144]] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0E(Rect rect, boolean z) {
        C20L c20l;
        Set setA0x;
        C42131sw c42131sw;
        Class<?> cls;
        Class<?> cls2;
        int i;
        C2HB c2hbA0e = A0e();
        if (c2hbA0e == null || A0G()) {
            return;
        }
        boolean z2 = this.A09;
        try {
            try {
                C20H c20hA0f = A0f();
                C20L c20l2 = c20hA0f != null ? c20hA0f.A05 : null;
                if (c20l2 != null && !c20l2.A00) {
                    c20l2.A01 = true;
                    c20l2.A00 = true;
                }
                this.A0A = true;
                Set set = this.A0K;
                synchronized (set) {
                    try {
                        setA0x = AbstractC12100Xa.A0x(set);
                        set.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C2IB c2ibA01 = c2hbA0e.A01();
                C42101st c42101st = this.A0I;
                C2JQ c2jq = C2JP.A00;
                C2JQ c2jq2 = new C2JQ(6);
                synchronized (c42101st) {
                    try {
                        Iterator it = setA0x.iterator();
                        while (it.hasNext()) {
                            C2JQ c2jq3 = (C2JQ) c42101st.A00.A04((C2JH) it.next());
                            if (c2jq3 != null) {
                                c2jq2.A08(c2jq3);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                A0n();
                C20X c20x = this.A04;
                if (c20x == null) {
                    throw C18N.A0j();
                }
                if (c2jq2.A01 == 0) {
                    c42131sw = this.A0J;
                    if (!C24750yX.areEqual(c42131sw.A02, c2ibA01) || c42131sw.A03) {
                        Object objA0h = A0h();
                        c2hbA0e.A05 = z;
                        C459220a c459220a = c20x.A03;
                        if (c459220a != null) {
                            c459220a.A01.A0B(rect, c459220a, c2hbA0e);
                        }
                        C459220a c459220a2 = c20x.A04;
                        if (c459220a2 != null) {
                            c459220a2.A01.A0B(rect, c459220a2, c2hbA0e);
                        }
                        C459220a c459220a3 = c20x.A01;
                        if (c459220a3 != null) {
                            c459220a3.A01.A0B(rect, c459220a3, c2hbA0e);
                        }
                        C459220a c459220a4 = c20x.A00;
                        if (c459220a4 != null) {
                            c459220a4.A01.A0B(rect, c459220a4, c2hbA0e);
                        }
                        C459220a c459220a5 = c20x.A05;
                        if (c459220a5 != null) {
                            c459220a5.A01.A0B(rect, c459220a5, c2hbA0e);
                        }
                        C459220a c459220a6 = c20x.A02;
                        if (c459220a6 != null) {
                            c459220a6.A01.A0B(rect, c459220a6, c2hbA0e);
                        }
                        c42131sw = this.A0J;
                        c42131sw.A0J(c2jq2, c2ibA01);
                        AbstractC45231yj.A03.addAndGet(1L);
                        A0r(objA0h);
                        C20H c20hA0f2 = A0f();
                        if (z2 && c20hA0f2 != null) {
                            c2hbA0e.A0C.A08(c2hbA0e);
                            c20hA0f2.A08(c2hbA0e);
                        }
                    }
                }
                long[] jArr = AbstractC42171t9.A00;
                C42181tA c42181tA = new C42181tA();
                C42121sv c42121sv = AbstractC42111su.A01;
                C42181tA.A01(c42181tA, 6);
                synchronized (c42101st) {
                    Iterator it2 = setA0x.iterator();
                    while (it2.hasNext()) {
                        C42181tA c42181tA2 = (C42181tA) c42101st.A01.A04((C2JH) it2.next());
                        if (c42181tA2 != null) {
                            long[] jArr2 = c42181tA2.A02;
                            long[] jArr3 = c42181tA2.A03;
                            int length = jArr3.length - 2;
                            if (length >= 0) {
                                while (true) {
                                    long j = jArr3[i];
                                    if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                                        for (int i3 = 0; i3 < i2; i3++) {
                                            if ((255 & j) < 128) {
                                                c42181tA.A03(jArr2[(i << 3) + i3]);
                                            }
                                            j >>= 8;
                                        }
                                        if (i2 == 8) {
                                            i = i != length ? i + 1 : 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                InterfaceC88734Bq interfaceC88734Bq = c42131sw.A08;
                if (interfaceC88734Bq.Bc3()) {
                    interfaceC88734Bq.ABK("MountState.invalidateHosts");
                    try {
                        long[] jArr4 = c42181tA.A02;
                        long[] jArr5 = c42181tA.A03;
                        int length2 = jArr5.length - 2;
                        if (length2 >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j2 = jArr5[i4];
                                if ((j2 & ((j2 ^ (-1)) << 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8 - (((i4 - length2) ^ (-1)) >>> 31);
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        if ((j2 & 255) < 128) {
                                            long j3 = jArr4[(i4 << 3) + i6];
                                            Object objA0D = c42131sw.A0D(j3);
                                            if (objA0D instanceof AbstractC65272xU) {
                                                ((AbstractC65272xU) objA0D).invalidate();
                                            } else {
                                                C28901Gt.A01(C1HA.A02, "MountState.invalidateHosts", AbstractC10760Rg.A0u("Expecting content with id=", " to be a Host but got ", (objA0D == null || (cls2 = objA0D.getClass()) == null) ? null : cls2.getSimpleName(), j3), null);
                                            }
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i5 != 8) {
                                        break;
                                    } else if (i4 == length2) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                        }
                        interfaceC88734Bq.ART();
                    } catch (Throwable th3) {
                        interfaceC88734Bq.ART();
                        throw th3;
                    }
                } else {
                    long[] jArr6 = c42181tA.A02;
                    long[] jArr7 = c42181tA.A03;
                    int length3 = jArr7.length - 2;
                    if (length3 >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j4 = jArr7[i7];
                            if ((((j4 ^ (-1)) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i8 = 8 - (((i7 - length3) ^ (-1)) >>> 31);
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if ((j4 & 255) < 128) {
                                        long j5 = jArr6[(i7 << 3) + i9];
                                        Object objA0D2 = c42131sw.A0D(j5);
                                        if (objA0D2 instanceof AbstractC65272xU) {
                                            ((View) objA0D2).invalidate();
                                        } else {
                                            C28901Gt.A01(C1HA.A02, "MountState.invalidateHosts", AbstractC10760Rg.A0u("Expecting content with id=", " to be a Host but got ", (objA0D2 == null || (cls = objA0D2.getClass()) == null) ? null : cls.getSimpleName(), j5), null);
                                        }
                                    }
                                    j4 >>= 8;
                                }
                                if (i8 != 8) {
                                    break;
                                } else if (i7 == length3) {
                                    break;
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                if (!(this instanceof LithoView)) {
                    throw new C79313mN(null, null, null, e);
                }
            }
        } finally {
            C20H c20hA0f3 = A0f();
            if (c20hA0f3 != null && (c20l = c20hA0f3.A05) != null) {
                c20l.A01 = false;
            }
            this.A09 = false;
            this.A0A = false;
            if (z2) {
                A0B();
            }
        }
    }

    public static final void A0F(BaseMountingView baseMountingView, boolean z, boolean z2) {
        C459220a c459220a;
        AbstractC42311tU.A00();
        if (!baseMountingView.A0u()) {
            return;
        }
        baseMountingView.A07 = true;
        baseMountingView.A0C = z2;
        boolean zA0G = baseMountingView.A0G();
        baseMountingView.A0E = z;
        if (!z) {
            ArrayList arrayListA01 = C41671s5.A01(baseMountingView.A0J);
            int size = arrayListA01.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    ((BaseMountingView) arrayListA01.get(size)).A0t(false, z2);
                    if (i < 0) {
                        break;
                    } else {
                        size = i;
                    }
                }
            }
            C20X c20x = baseMountingView.A04;
            if (c20x == null || (c459220a = c20x.A05) == null) {
                return;
            }
            C460020i.A03(c459220a);
            return;
        }
        AnonymousClass050 anonymousClass050A0g = baseMountingView.A0g();
        if (anonymousClass050A0g != null && anonymousClass050A0g.A0H && !baseMountingView.A08) {
            return;
        }
        if (zA0G) {
            baseMountingView.Bmq();
        } else {
            Rect rect = baseMountingView.A0H;
            if (baseMountingView.getLocalVisibleRect(rect)) {
                baseMountingView.A0D(rect);
            }
        }
        ArrayList arrayListA012 = C41671s5.A01(baseMountingView.A0J);
        int size2 = arrayListA012.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            ((BaseMountingView) arrayListA012.get(size2)).A0t(true, z2);
            if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }

    private final boolean A0G() {
        return this.A0C && this.A07 && !this.A0E;
    }

    @Override // com.facebook.litho.ComponentHost
    public void A0b(int i, int i2, int i3, int i4) {
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("BaseMountingView.performLayout");
            }
            if (A0u()) {
                A0o(i, i2, i3, i4);
                if (!A0x()) {
                    Bmq();
                    C41671s5.A02(A0M, this);
                }
            }
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A00();
            }
        } catch (Throwable th) {
            C18P.A0u();
            throw th;
        }
    }

    @Override // com.facebook.litho.ComponentHost
    public boolean A0d() {
        if (A0u() && this.A0A) {
            return false;
        }
        return !super.A0F;
    }

    public C2HB A0e() {
        return ((C65182xJ) this).A00;
    }

    public C20H A0f() {
        return ((C65182xJ) this).A01;
    }

    public AnonymousClass050 A0g() {
        C41761sE c41761sE;
        C2HB c2hb = ((C65182xJ) this).A00;
        if (c2hb == null || (c41761sE = c2hb.A0A.A02.A03) == null) {
            return null;
        }
        return c41761sE.A01;
    }

    public Object A0h() {
        return null;
    }

    public void A0i() {
        this.A0J.A0E();
    }

    public void A0j() {
        AnonymousClass050 anonymousClass050A0g = A0g();
        if (anonymousClass050A0g != null && anonymousClass050A0g.A0H && !this.A0B && !hasTransientState() && A0v()) {
            A0C(A0L);
        }
        this.A0J.A0F();
    }

    public final void A0k() {
        C2HB c2hbA0e;
        C20X c20x;
        C459220a c459220a;
        if (!this.A09 || !A0u() || (c2hbA0e = A0e()) == null || c2hbA0e.A0B == null || (c20x = this.A04) == null || (c459220a = c20x.A04) == null) {
            return;
        }
        C459320b.A01(c2hbA0e, c459220a);
    }

    @NeverInline
    public final void A0l() {
        C459220a c459220a;
        C459220a c459220a2;
        C20X c20x = this.A04;
        if (c20x != null && (c459220a2 = c20x.A05) != null) {
            C460020i.A03(c459220a2);
        }
        C20X c20x2 = this.A04;
        if (c20x2 == null || (c459220a = c20x2.A04) == null) {
            return;
        }
        ((C459520d) c459220a.A02).A00 = -1;
    }

    @Deprecated(message = "")
    public final void A0m() {
        this.A0J.A0G();
        this.A04 = null;
        this.A0G.setEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0n() {
        C459220a c459220aA0C;
        C459320b c459320b;
        C20X c20x = this.A04;
        if (c20x == null) {
            c20x = new C20X(this.A0J);
            if (c20x.A03 != null) {
                throw AnonymousClass001.A0P("Nested LithoView extension has already been enabled on this coordinator");
            }
            C42131sw c42131sw = c20x.A06;
            c20x.A03 = c42131sw.A0C(new C20Y());
            if (c20x.A04 != null) {
                throw AnonymousClass001.A0P("Transitions have already been enabled on this coordinator.");
            }
            if (AbstractC41751sD.A00) {
                c459320b = C459320b.A01;
                if (c459320b == null) {
                    c459320b = new C459320b("LithoAnimationDebug");
                    C459320b.A01 = c459320b;
                }
            } else {
                c459320b = C459320b.A02;
            }
            c20x.A04 = c42131sw.A0C(c459320b);
            if (AnonymousClass050.isEndToEndTestRun) {
                c20x.A00();
            }
            if (c20x.A00 == null) {
                c20x.A00 = c42131sw.A0C(C459620e.A00);
            }
            this.A04 = c20x;
        }
        if (A0u()) {
            if (A0v()) {
                AnonymousClass050 anonymousClass050A0g = A0g();
                if (anonymousClass050A0g != null) {
                    boolean z = anonymousClass050A0g.A0W;
                    if (c20x.A02 == null) {
                        c459220aA0C = c20x.A06.A0C(z ? C459420c.A00 : C459420c.A01);
                        c20x.A02 = c459220aA0C;
                    }
                    if (A0w()) {
                        C459220a c459220a = c20x.A05;
                        if (c459220a != null) {
                            C20Z c20z = c20x.A06.A01;
                            if (c20z != null) {
                                c20z.A06(c459220a.A01);
                            }
                            c20x.A05 = null;
                        }
                    } else if (c20x.A05 == null) {
                        C459220a c459220aA0C2 = c20x.A06.A0C(C460020i.A00);
                        c20x.A05 = c459220aA0C2;
                        ((C460120j) c459220aA0C2.A02).A01 = this;
                    }
                }
            } else {
                C459220a c459220a2 = c20x.A02;
                if (c459220a2 != null) {
                    C20Z c20z2 = c20x.A06.A01;
                    if (c20z2 != null) {
                        c20z2.A06(c459220a2.A01);
                    }
                    c459220aA0C = null;
                    c20x.A02 = c459220aA0C;
                }
                if (A0w()) {
                }
            }
        }
        C20Z c20z3 = c20x.A06.A01;
        if (c20z3 != null) {
            c20z3.A01 = true;
        }
    }

    public void A0o(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0p(Rect rect, boolean z) {
        String simpleName;
        AbstractC42311tU.A00();
        if (this.A0A) {
            C3HC c3hc = new C3HC(rect, z);
            Deque deque = this.A06;
            if (deque == null) {
                this.A06 = new ArrayDeque();
            } else if (deque.size() > 25) {
                String strViewToString = LithoViewTestHelper.viewToString(this, true);
                if (strViewToString.length() == 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("(");
                    sbA0k.append(getLeft());
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0k.append(getTop());
                    sbA0k.append("-");
                    sbA0k.append(getRight());
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0k.append(getBottom());
                    strViewToString = AnonymousClass001.A0e(")", sbA0k);
                    C24750yX.A0C(strViewToString);
                }
                if (!A0u()) {
                    simpleName = null;
                } else if (this instanceof LithoView) {
                    ComponentTree componentTree = ((LithoView) this).A00;
                    if (componentTree != null) {
                        simpleName = componentTree.A0G();
                    }
                } else {
                    C2HB c2hbA0e = A0e();
                    if (c2hbA0e != null) {
                        simpleName = c2hbA0e.A0A.A01.getSimpleName();
                        C24750yX.A0C(simpleName);
                    } else {
                        simpleName = "";
                    }
                }
                C2Nt.A01(C0RG.A0C, "ComponentTree:ReentrantMountsExceedMaxAttempts", AbstractC10760Rg.A0x("Reentrant mounts exceed max attempts, view=", strViewToString, ", component=", simpleName));
                deque.clear();
                return;
            }
            Deque deque2 = this.A06;
            if (deque2 == null) {
                throw C18N.A0j();
            }
            deque2.add(c3hc);
            return;
        }
        C2HB c2hbA0e2 = A0e();
        if (c2hbA0e2 != null && !A0G()) {
            if (this.A02 <= 0 || !A0u() || !A0v()) {
                this.A0G.set(rect);
                if (this.A09) {
                    C42131sw c42131sw = this.A0J;
                    if (c42131sw.A03) {
                        A0E(rect, z);
                    } else {
                        try {
                            this.A0A = true;
                            c2hbA0e2.A05 = z;
                            C20Z c20z = c42131sw.A01;
                            if (c20z == null) {
                                throw C18N.A0j();
                            }
                            c20z.A04(rect);
                        } finally {
                            this.A0A = false;
                        }
                    }
                }
            } else if (this.A09) {
                rect = new Rect(0, 0, getWidth(), getHeight());
                z = false;
                this.A0G.set(rect);
                if (this.A09) {
                }
            }
        }
        Deque deque3 = this.A06;
        if (deque3 != null) {
            ArrayDeque arrayDeque = new ArrayDeque(deque3);
            Deque deque4 = this.A06;
            if (deque4 == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            deque4.clear();
            while (!arrayDeque.isEmpty()) {
                Object objPollFirst = arrayDeque.pollFirst();
                if (objPollFirst == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                C3HC c3hc2 = (C3HC) objPollFirst;
                this.A09 = true;
                this.A0G.setEmpty();
                A0E(c3hc2.A00, c3hc2.A01);
            }
        }
    }

    public void A0q(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        C65182xJ c65182xJ = (C65182xJ) this;
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
            lifecycle2.removeObserver(c65182xJ);
        }
        if (lifecycleOwner2 == null || (lifecycle = lifecycleOwner2.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(c65182xJ);
    }

    public void A0r(Object obj) {
    }

    public void A0s(boolean z) {
        C459220a c459220a;
        AbstractC42311tU.A00();
        if (A0u()) {
            if (this.A07 || !z) {
                this.A07 = true;
                this.A0C = true;
                boolean zA0G = A0G();
                this.A0E = z;
                if (!z) {
                    C20X c20x = this.A04;
                    if (c20x == null || (c459220a = c20x.A05) == null) {
                        return;
                    }
                    C460020i.A03(c459220a);
                    return;
                }
                AnonymousClass050 anonymousClass050A0g = A0g();
                if (anonymousClass050A0g == null || !anonymousClass050A0g.A0H || this.A08) {
                    if (zA0G) {
                        Bmq();
                        return;
                    }
                    Rect rect = this.A0H;
                    if (getLocalVisibleRect(rect)) {
                        A0D(rect);
                    }
                }
            }
        }
    }

    @Deprecated(message = "")
    public void A0t(boolean z, boolean z2) {
        if (!(this instanceof LithoView)) {
            A0F(this, z, z2);
            return;
        }
        LithoView lithoView = (LithoView) this;
        if (LithoView.A07(lithoView)) {
            C2Nt.A00(C0RG.A00, "lithoView:LithoVisibilityEventsControllerFound", "Setting visibility hint but a LithoVisibilityEventsController was found, ignoring.");
        } else {
            A0F(lithoView, z, z2);
        }
    }

    public boolean A0u() {
        return AnonymousClass001.A1S(((C65182xJ) this).A00);
    }

    public boolean A0v() {
        C2HB c2hb = ((C65182xJ) this).A00;
        if (c2hb != null) {
            return c2hb.A0A.A02.A03.A01.A0O;
        }
        return false;
    }

    public boolean A0w() {
        C2HB c2hb = ((C65182xJ) this).A00;
        if (c2hb != null) {
            return c2hb.A0A.A02.A03.A01.A0a;
        }
        return false;
    }

    public final boolean A0x() {
        if (!this.A09 && !this.A0J.A03) {
            return false;
        }
        try {
            if (ComponentsSystrace.A00.Bc3()) {
                ComponentsSystrace.A01("BaseMountingView::mountComponentIfNeeded");
            }
            if (A0v()) {
                A0C(null);
            } else {
                Rect rect = new Rect();
                getLocalVisibleRect(rect);
                A0p(rect, true);
            }
            if (!ComponentsSystrace.A00.Bc3()) {
                return true;
            }
            ComponentsSystrace.A00();
            return true;
        } catch (Throwable th) {
            C18P.A0u();
            throw th;
        }
    }

    @Override // p000X.InterfaceC75923eB
    public void Bmq() {
        if (A0e() != null) {
            try {
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A01("BaseMountingView.notifyVisibleBoundsChanged");
                }
                A0C(null);
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A00();
                }
            } catch (Throwable th) {
                C18P.A0u();
                throw th;
            }
        }
    }

    @Override // p000X.InterfaceC75933eC
    public void Bmr(Rect rect, boolean z) {
        if (A0e() != null) {
            try {
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A01("BaseMountingView.notifyVisibleBoundsChangedWithRect");
                }
                if (A0v()) {
                    A0p(rect, z);
                } else if (z) {
                    A0D(rect);
                }
                if (ComponentsSystrace.A00.Bc3()) {
                    ComponentsSystrace.A00();
                }
            } catch (Throwable th) {
                C18P.A0u();
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasTransientState() {
        return AnonymousClass050.shouldOverrideHasTransientState ? this.A0D : super.hasTransientState();
    }

    @Override // android.view.View
    public void offsetLeftAndRight(int i) {
        super.offsetLeftAndRight(i);
        A0A();
    }

    @Override // android.view.View
    public void offsetTopAndBottom(int i) {
        super.offsetTopAndBottom(i);
        A0A();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-726227269);
        super.onAttachedToWindow();
        A09();
        C0DX.A0C(-1827561941, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2084887368);
        super.onDetachedFromWindow();
        if (this.A08) {
            this.A08 = false;
            A0j();
            LifecycleOwner lifecycleOwner = this.A03;
            if (lifecycleOwner != null) {
                this.A03 = null;
                A0q(lifecycleOwner, null);
            }
        }
        C0DX.A0C(366563585, iA06);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        this.A0B = false;
        super.onFinishTemporaryDetach();
        A09();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        this.A0B = true;
        super.onStartTemporaryDetach();
        if (this.A08) {
            this.A08 = false;
            A0j();
            LifecycleOwner lifecycleOwner = this.A03;
            if (lifecycleOwner != null) {
                this.A03 = null;
                A0q(lifecycleOwner, null);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (AnonymousClass050.defaultInstance.A0E) {
            if (z) {
                A0F(this, true, true);
            } else {
                A0F(this, false, true);
            }
        }
    }

    @Override // android.view.View
    public void setHasTransientState(boolean z) {
        super.setHasTransientState(z);
        int i = this.A02;
        if (z) {
            if (i == 0 && A0u()) {
                Bmr(new Rect(0, 0, getWidth(), getHeight()), false);
            }
            int i2 = this.A02;
            if (i2 == 0) {
                this.A0D = true;
            }
            this.A02 = i2 + 1;
            return;
        }
        int i3 = i - 1;
        this.A02 = i3;
        if (i3 == 0) {
            this.A0D = false;
            if (A0u()) {
                Bmq();
            }
        }
        if (this.A02 < 0) {
            this.A02 = 0;
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
            A0A();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            A0A();
        }
    }
}
