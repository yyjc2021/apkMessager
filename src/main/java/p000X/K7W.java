package p000X;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.facebook.common.callercontext.ContextChain;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7W implements InterfaceC164557mN {
    public InterfaceC90384Js A00;
    public HTa A01;
    public InterfaceC164987n6 A02;
    public InterfaceC164837mq A03;
    public J73 A04;
    public C1076553s A05;
    public InterfaceC162187iK A06;
    public Executor A07;
    public Executor A08;
    public Function3 A09;

    /* JADX WARN: Multi-variable type inference failed */
    public static final C37952I1w A00(Drawable drawable, C53F c53f) {
        if (!(drawable instanceof Animatable)) {
            return new C37952I1w(drawable, C24750yX.areEqual(((HTG) c53f).A01, InterfaceC84623wX.A03));
        }
        Animatable animatable = (Animatable) drawable;
        boolean z = c53f.A0J;
        C24750yX.A0G(animatable, 2);
        C37949I1t c37949I1t = new C37949I1t(drawable, false);
        c37949I1t.A00 = animatable;
        c37949I1t.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37949I1t;
    }

    public static final void A01(Resources resources, C41970Jsh c41970Jsh, C53F c53f) {
        C24750yX.A0G(c41970Jsh, 0);
        Drawable drawableA00 = c53f.A0A;
        int i = c53f.A02;
        if (drawableA00 == null) {
            drawableA00 = i != 0 ? AbstractC41814Jo7.A00(resources, i) : null;
        }
        AbstractC40272J7r abstractC40272J7rA02 = AbstractC41814Jo7.A02(drawableA00);
        C53V c53v = c41970Jsh.A04;
        JZA jza = c41970Jsh.A03;
        C41970Jsh.A01(c41970Jsh.A01, c41970Jsh.A02, c41970Jsh, c41970Jsh.A0B.A02, jza, c53v, abstractC40272J7rA02);
    }

    public static final void A02(Resources resources, C41970Jsh c41970Jsh, C53F c53f) throws Resources.NotFoundException {
        C53V c53v;
        C24750yX.A0G(c41970Jsh, 0);
        AbstractC40272J7r abstractC40272J7rA01 = AbstractC41814Jo7.A01(resources, c53f.A0B, c53f.A0I, c53f.A03);
        JZA jza = null;
        if (abstractC40272J7rA01 == null) {
            c41970Jsh.A03(true);
            return;
        }
        InterfaceC84623wX interfaceC84623wX = c53f.A0E;
        C40714JPh c40714JPh = interfaceC84623wX != null ? new C40714JPh(c53f.A07, interfaceC84623wX) : null;
        if (c53f.A0O) {
            c53v = ((HTG) c53f).A05;
            jza = ((HTG) c53f).A04;
        } else {
            c53v = null;
        }
        C41970Jsh.A01(c41970Jsh.A01, c41970Jsh.A02, c41970Jsh, c40714JPh, jza, c53v, abstractC40272J7rA01);
    }

    public static final void A03(Resources resources, C37127Hiy c37127Hiy, C53F c53f) {
        Drawable drawableA00 = c53f.A0C;
        int i = c53f.A04;
        if (drawableA00 == null) {
            drawableA00 = i != 0 ? AbstractC41814Jo7.A00(resources, i) : null;
        }
        if (drawableA00 == null) {
            C41970Jsh c41970Jsh = c37127Hiy.A05;
            if (c41970Jsh != null) {
                c41970Jsh.A03(true);
            }
            c37127Hiy.A05 = null;
            return;
        }
        C41970Jsh c41970Jsh2 = c37127Hiy.A05;
        if (c41970Jsh2 == null) {
            c41970Jsh2 = new C41970Jsh(c37127Hiy.A0P, c37127Hiy.A0Q);
            c37127Hiy.A05 = c41970Jsh2;
        }
        AbstractC40407JCy.A00(drawableA00, 0.0f);
        C37952I1w c37952I1w = new C37952I1w(drawableA00, false);
        InterfaceC84623wX interfaceC84623wX = c53f.A0F;
        C40714JPh c40714JPh = interfaceC84623wX != null ? new C40714JPh(null, interfaceC84623wX) : null;
        C53V c53v = c41970Jsh2.A04;
        C41970Jsh.A01(c41970Jsh2.A01, c41970Jsh2.A02, c41970Jsh2, c40714JPh, c41970Jsh2.A03, c53v, c37952I1w);
    }

    private final void A04(Drawable drawable, C1075753k c1075753k, C37127Hiy c37127Hiy, long j) {
        C111725Lp c111725LpA00 = AbstractC41552JjU.A00(null, null, c37127Hiy);
        C41970Jsh c41970Jsh = c37127Hiy.A0L;
        C53F c53f = c1075753k.A03;
        C24750yX.A0G(c41970Jsh, 0);
        C37952I1w c37952I1w = new C37952I1w(drawable, false);
        InterfaceC84623wX interfaceC84623wX = ((HTG) c53f).A01;
        PointF pointF = ((HTG) c53f).A00;
        C24750yX.A0G(interfaceC84623wX, 0);
        C40714JPh c40714JPh = new C40714JPh(pointF, interfaceC84623wX);
        C53V c53v = ((HTG) c53f).A05;
        C41970Jsh.A01(c53f.A05, c41970Jsh.A02, c41970Jsh, c40714JPh, ((HTG) c53f).A04, c53v, c37952I1w);
        C5LU c5lu = c37127Hiy.A0J;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        InterfaceC75343ct interfaceC75343ct = C54572by.A03;
        Map mapA0E = c111725LpA00.A0F;
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        c5lu.C5j(c37127Hiy.AXc(), c111725LpA00, c1075753k, new C5M3(interfaceC75343ct, mapA0E, intrinsicWidth, intrinsicHeight, 0), 7, j);
        J73 j73 = this.A04;
        if (j73 != null) {
            j73.A00(c37127Hiy);
        }
    }

    public static final void A05(C37127Hiy c37127Hiy, C53F c53f) {
        AbstractC40272J7r abstractC40272J7rA02 = AbstractC41814Jo7.A02(c53f.A08);
        C41970Jsh c41970Jsh = c37127Hiy.A03;
        if (abstractC40272J7rA02 == null) {
            if (c41970Jsh != null) {
                c41970Jsh.A03(true);
            }
            c37127Hiy.A03 = null;
            return;
        }
        if (c41970Jsh == null) {
            c41970Jsh = new C41970Jsh(c37127Hiy.A0P, c37127Hiy.A0Q);
            c37127Hiy.A03 = c41970Jsh;
        }
        InterfaceC84623wX interfaceC84623wX = ((HTG) c53f).A01;
        PointF pointF = ((HTG) c53f).A00;
        C24750yX.A0G(interfaceC84623wX, 0);
        C40714JPh c40714JPh = new C40714JPh(pointF, interfaceC84623wX);
        C53V c53v = ((HTG) c53f).A05;
        JZA jza = c41970Jsh.A03;
        C41970Jsh.A01(c41970Jsh.A01, c41970Jsh.A02, c41970Jsh, c40714JPh, jza, c53v, abstractC40272J7rA02);
    }

    private final boolean A06(C2D2 c2d2, C1075753k c1075753k, C37127Hiy c37127Hiy) {
        C4LQ c4lq;
        C4LQ c4lq2;
        if (!C2B6.A04()) {
            try {
                if (!C2D2.A06(c2d2) || c2d2 == null || (c4lq = (C4LQ) c2d2.A09()) == null) {
                    return false;
                }
                c37127Hiy.A07 = true;
                c37127Hiy.A0H.D61(c2d2.A07(), C37127Hiy.A0W[1]);
                AbstractC40406JCx.A00(c1075753k.A00, c37127Hiy.A0L, c1075753k.A03, c4lq, this.A09);
                c37127Hiy.invalidateSelf();
                C4LF c4lfAsR = c4lq.AsR();
                C5LU c5lu = c37127Hiy.A0J;
                c5lu.A01(c37127Hiy.A01, c2d2);
                c5lu.C5j(c37127Hiy.AXc(), AbstractC41552JjU.A00(c2d2, null, c37127Hiy), c1075753k, c4lfAsR, 6, c37127Hiy.A00);
                J73 j73 = this.A04;
                if (j73 != null) {
                    j73.A00(c37127Hiy);
                }
                c2d2.close();
                return true;
            } finally {
            }
        }
        C2B6.A03("KFrescoController#setActualImage");
        try {
            try {
                if (!C2D2.A06(c2d2) || c2d2 == null || (c4lq2 = (C4LQ) c2d2.A09()) == null) {
                    return false;
                }
                c37127Hiy.A07 = true;
                c37127Hiy.A0H.D61(c2d2.A07(), C37127Hiy.A0W[1]);
                AbstractC40406JCx.A00(c1075753k.A00, c37127Hiy.A0L, c1075753k.A03, c4lq2, this.A09);
                c37127Hiy.invalidateSelf();
                C4LF c4lfAsR2 = c4lq2.AsR();
                C5LU c5lu2 = c37127Hiy.A0J;
                c5lu2.A01(c37127Hiy.A01, c2d2);
                c5lu2.C5j(c37127Hiy.AXc(), AbstractC41552JjU.A00(c2d2, null, c37127Hiy), c1075753k, c4lfAsR2, 6, c37127Hiy.A00);
                J73 j732 = this.A04;
                if (j732 != null) {
                    j732.A00(c37127Hiy);
                }
                c2d2.close();
                return true;
            } finally {
            }
        } finally {
            C2B6.A02();
        }
    }

    private final boolean A07(C1075753k c1075753k, C37127Hiy c37127Hiy) {
        if (!C2B6.A04()) {
            return this.A01.A0S() ? c1075753k.A00(c37127Hiy.A02, c37127Hiy.BRS()) : c1075753k.equals(c37127Hiy.A02);
        }
        C2B6.A03("KFrescoController#isAlreadyLoadingImage");
        try {
            return this.A01.A0S() ? c1075753k.A00(c37127Hiy.A02, c37127Hiy.BRS()) : c1075753k.equals(c37127Hiy.A02);
        } finally {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC164557mN
    public Drawable AK9(String str) {
        if (!C2B6.A04()) {
            InterfaceC164987n6 interfaceC164987n6 = this.A02;
            HTa hTa = this.A01;
            C37127Hiy c37127Hiy = new C37127Hiy(interfaceC164987n6, hTa.A0J(), hTa.A0I(), hTa.A0H(), hTa.A0G());
            C1077354a c1077354a = (C1077354a) this.A00.get();
            if (c1077354a != null) {
                C5LU c5lu = c37127Hiy.A0J;
                c5lu.A05 = c1077354a;
                C5LU.A00(c5lu);
            }
            return c37127Hiy;
        }
        C2B6.A03("KFrescoController#createDrawable");
        try {
            InterfaceC164987n6 interfaceC164987n62 = this.A02;
            HTa hTa2 = this.A01;
            C37127Hiy c37127Hiy2 = new C37127Hiy(interfaceC164987n62, hTa2.A0J(), hTa2.A0I(), hTa2.A0H(), hTa2.A0G());
            C1077354a c1077354a2 = (C1077354a) this.A00.get();
            if (c1077354a2 != null) {
                C5LU c5lu2 = c37127Hiy2.A0J;
                c5lu2.A05 = c1077354a2;
                C5LU.A00(c5lu2);
            }
            return c37127Hiy2;
        } finally {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC164557mN
    public boolean ATM(Rect rect, ContextChain contextChain, InterfaceC44428KwW interfaceC44428KwW, C7n7 c7n7, C1075753k c1075753k, InterfaceC164837mq interfaceC164837mq, InterfaceC60151UAv interfaceC60151UAv, Object obj) throws Resources.NotFoundException {
        K7V k7v;
        C37952I1w c37952I1w;
        Drawable drawableA00;
        K7V k7v2;
        C37952I1w c37952I1w2;
        Drawable drawableA002;
        boolean zA0Q = C24750yX.A0Q(0, c7n7, c1075753k);
        if (!C2B6.A04()) {
            if (c7n7 instanceof C37127Hiy) {
                C37127Hiy c37127Hiy = (C37127Hiy) c7n7;
                boolean z = c37127Hiy.A08;
                boolean z2 = c37127Hiy.A09;
                if (z || !A07(c1075753k, c37127Hiy)) {
                    if (c37127Hiy.A07) {
                        c37127Hiy.A0I.C25(c7n7);
                    }
                    long jIncrementAndGet = AbstractC111705Ln.A00.incrementAndGet();
                    c37127Hiy.A02();
                    if (z) {
                        c37127Hiy.A08 = z;
                    }
                    if (z2) {
                        c37127Hiy.A09 = z2;
                    }
                    c37127Hiy.A02 = c1075753k;
                    c37127Hiy.A06 = obj;
                    C5LU c5lu = c37127Hiy.A0J;
                    c5lu.A04 = interfaceC60151UAv;
                    c5lu.A03 = this.A03;
                    c5lu.A02 = interfaceC164837mq;
                    if (interfaceC44428KwW != null) {
                        k7v2 = new K7V();
                        k7v2.A00 = interfaceC44428KwW;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        k7v2 = null;
                    }
                    c5lu.A01 = k7v2;
                    C5LU.A00(c5lu);
                    c37127Hiy.A00 = jIncrementAndGet;
                    c37127Hiy.A01 = rect;
                    C53F c53f = c1075753k.A03;
                    c5lu.CXV(AbstractC41552JjU.A00(null, null, c37127Hiy), c1075753k, obj, jIncrementAndGet);
                    c37127Hiy.A0I.C8o(c7n7);
                    C41970Jsh c41970Jsh = c37127Hiy.A0M;
                    Resources resources = c1075753k.A00;
                    A01(resources, c41970Jsh, c53f);
                    A05(c37127Hiy, c53f);
                    InterfaceC162197iL interfaceC162197iL = c1075753k.A04;
                    if (interfaceC162197iL instanceof C5M1) {
                        C2D2 c2d2A03 = C2D2.A03(AbstractC54852cS.A00(((C5M1) interfaceC162197iL).A00, C42364K4s.A00, C54572by.A03));
                        C24750yX.A0C(c2d2A03);
                        return A06(c2d2A03, c1075753k, c37127Hiy);
                    }
                    if (interfaceC162197iL instanceof C5M2) {
                        drawableA002 = ((C5M2) interfaceC162197iL).A00;
                    } else if (interfaceC162197iL instanceof C1078054i) {
                        drawableA002 = ((C1078054i) interfaceC162197iL).A00(resources);
                    } else if (!A06(this.A05.A00(c1075753k), c1075753k, c37127Hiy)) {
                        C41970Jsh c41970Jsh2 = c37127Hiy.A0N;
                        A02(resources, c41970Jsh2, c53f);
                        AbstractC40272J7r abstractC40272J7r = c41970Jsh2.A05;
                        Drawable drawable = null;
                        if ((abstractC40272J7r instanceof C37952I1w) && (c37952I1w2 = (C37952I1w) abstractC40272J7r) != null) {
                            drawable = c37952I1w2.A02;
                        }
                        c5lu.CKF(drawable, c1075753k, jIncrementAndGet);
                        A03(resources, c37127Hiy, c53f);
                        this.A07.execute(new RunnableC43111KYh(c7n7, c1075753k, this, obj, jIncrementAndGet));
                        c37127Hiy.A07 = zA0Q;
                        c37127Hiy.invalidateSelf();
                        J73 j73 = this.A04;
                        if (j73 != null) {
                            j73.A00(c37127Hiy);
                            return false;
                        }
                    }
                    A04(drawableA002, c1075753k, c37127Hiy, jIncrementAndGet);
                    return zA0Q;
                }
                Handler handler = C41652JlB.A00;
                RunnableC43196Kae runnableC43196Kae = c37127Hiy.A0O;
                handler.removeCallbacks(runnableC43196Kae);
                C41652JlB.A01.A01(runnableC43196Kae);
                return zA0Q;
            }
            AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
            return false;
        }
        C2B6.A03("KFrescoController#fetch");
        try {
            if (c7n7 instanceof C37127Hiy) {
                C37127Hiy c37127Hiy2 = (C37127Hiy) c7n7;
                boolean z3 = c37127Hiy2.A08;
                boolean z4 = c37127Hiy2.A09;
                if (z3 || !A07(c1075753k, c37127Hiy2)) {
                    if (c37127Hiy2.A07) {
                        c37127Hiy2.A0I.C25(c7n7);
                    }
                    long jIncrementAndGet2 = AbstractC111705Ln.A00.incrementAndGet();
                    c37127Hiy2.A02();
                    if (z3) {
                        c37127Hiy2.A08 = z3;
                    }
                    if (z4) {
                        c37127Hiy2.A09 = z4;
                    }
                    c37127Hiy2.A02 = c1075753k;
                    c37127Hiy2.A06 = obj;
                    C5LU c5lu2 = c37127Hiy2.A0J;
                    c5lu2.A04 = interfaceC60151UAv;
                    c5lu2.A03 = this.A03;
                    c5lu2.A02 = interfaceC164837mq;
                    if (interfaceC44428KwW != null) {
                        k7v = new K7V();
                        k7v.A00 = interfaceC44428KwW;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        k7v = null;
                    }
                    c5lu2.A01 = k7v;
                    C5LU.A00(c5lu2);
                    c37127Hiy2.A00 = jIncrementAndGet2;
                    c37127Hiy2.A01 = rect;
                    C53F c53f2 = c1075753k.A03;
                    c5lu2.CXV(AbstractC41552JjU.A00(null, null, c37127Hiy2), c1075753k, obj, jIncrementAndGet2);
                    c37127Hiy2.A0I.C8o(c7n7);
                    C41970Jsh c41970Jsh3 = c37127Hiy2.A0M;
                    Resources resources2 = c1075753k.A00;
                    A01(resources2, c41970Jsh3, c53f2);
                    A05(c37127Hiy2, c53f2);
                    InterfaceC162197iL interfaceC162197iL2 = c1075753k.A04;
                    if (interfaceC162197iL2 instanceof C5M1) {
                        C2D2 c2d2A032 = C2D2.A03(AbstractC54852cS.A00(((C5M1) interfaceC162197iL2).A00, C42364K4s.A00, C54572by.A03));
                        C24750yX.A0C(c2d2A032);
                        zA0Q = A06(c2d2A032, c1075753k, c37127Hiy2);
                    } else {
                        if (interfaceC162197iL2 instanceof C5M2) {
                            drawableA00 = ((C5M2) interfaceC162197iL2).A00;
                        } else if (interfaceC162197iL2 instanceof C1078054i) {
                            drawableA00 = ((C1078054i) interfaceC162197iL2).A00(resources2);
                        } else if (!A06(this.A05.A00(c1075753k), c1075753k, c37127Hiy2)) {
                            C41970Jsh c41970Jsh4 = c37127Hiy2.A0N;
                            A02(resources2, c41970Jsh4, c53f2);
                            AbstractC40272J7r abstractC40272J7r2 = c41970Jsh4.A05;
                            Drawable drawable2 = null;
                            if ((abstractC40272J7r2 instanceof C37952I1w) && (c37952I1w = (C37952I1w) abstractC40272J7r2) != null) {
                                drawable2 = c37952I1w.A02;
                            }
                            c5lu2.CKF(drawable2, c1075753k, jIncrementAndGet2);
                            A03(resources2, c37127Hiy2, c53f2);
                            this.A07.execute(new RunnableC43111KYh(c7n7, c1075753k, this, obj, jIncrementAndGet2));
                            c37127Hiy2.A07 = zA0Q;
                            c37127Hiy2.invalidateSelf();
                            J73 j732 = this.A04;
                            if (j732 != null) {
                                j732.A00(c37127Hiy2);
                            }
                        }
                        A04(drawableA00, c1075753k, c37127Hiy2, jIncrementAndGet2);
                    }
                } else {
                    Handler handler2 = C41652JlB.A00;
                    RunnableC43196Kae runnableC43196Kae2 = c37127Hiy2.A0O;
                    handler2.removeCallbacks(runnableC43196Kae2);
                    C41652JlB.A01.A01(runnableC43196Kae2);
                }
                return zA0Q;
            }
            AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
            return false;
        } finally {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmo(C7n7 c7n7) {
        C24750yX.A0G(c7n7, 0);
        if (!C2B6.A04()) {
            if (!(c7n7 instanceof C37127Hiy)) {
                AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
                return;
            }
            C41652JlB c41652JlB = C41652JlB.A02;
            C37127Hiy c37127Hiy = (C37127Hiy) c7n7;
            long jA03 = this.A01.A03();
            C24750yX.A0G(c37127Hiy, 0);
            RunnableC43196Kae runnableC43196Kae = c37127Hiy.A0O;
            c37127Hiy.A0I.CRY(c37127Hiy);
            C41652JlB.A00.postDelayed(runnableC43196Kae, jA03);
            return;
        }
        C2B6.A03("KFrescoController#releaseDelayed");
        try {
            if (c7n7 instanceof C37127Hiy) {
                C41652JlB c41652JlB2 = C41652JlB.A02;
                C37127Hiy c37127Hiy2 = (C37127Hiy) c7n7;
                long jA032 = this.A01.A03();
                C24750yX.A0G(c37127Hiy2, 0);
                RunnableC43196Kae runnableC43196Kae2 = c37127Hiy2.A0O;
                c37127Hiy2.A0I.CRY(c37127Hiy2);
                C41652JlB.A00.postDelayed(runnableC43196Kae2, jA032);
            } else {
                AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
            }
        } finally {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmq(C7n7 c7n7) {
        C24750yX.A0G(c7n7, 0);
        if (!C2B6.A04()) {
            if (!(c7n7 instanceof C37127Hiy)) {
                AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
                return;
            }
            C37127Hiy c37127Hiy = (C37127Hiy) c7n7;
            C41652JlB c41652JlB = C41652JlB.A02;
            C24750yX.A0G(c37127Hiy, 0);
            c37127Hiy.A0I.COr(c37127Hiy);
            c37127Hiy.A02();
            return;
        }
        C2B6.A03("KFrescoController#releaseImmediately");
        try {
            if (c7n7 instanceof C37127Hiy) {
                C41652JlB c41652JlB2 = C41652JlB.A02;
                C37127Hiy c37127Hiy2 = (C37127Hiy) c7n7;
                C24750yX.A0G(c37127Hiy2, 0);
                c37127Hiy2.A0I.COr(c37127Hiy2);
                c37127Hiy2.A02();
            } else {
                AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
            }
        } finally {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmt(C7n7 c7n7) {
        C24750yX.A0G(c7n7, 0);
        if (!C2B6.A04()) {
            if (c7n7 instanceof C37127Hiy) {
                C41652JlB.A02.A00((C37127Hiy) c7n7);
                return;
            } else {
                AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
                return;
            }
        }
        C2B6.A03("KFrescoController#release");
        try {
            if (c7n7 instanceof C37127Hiy) {
                C41652JlB.A02.A00((C37127Hiy) c7n7);
            } else {
                AbstractC36441HSw.A0j(c7n7, "Drawable not supported ");
            }
        } finally {
            C2B6.A02();
        }
    }
}
