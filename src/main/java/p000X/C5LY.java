package p000X;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import com.facebook.common.callercontext.ContextChain;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.5LY */
/* loaded from: classes4.dex */
public final class C5LY implements InterfaceC164557mN {
    public static final Map A09;
    public static final Map A0A;
    public final HTa A00;
    public final InterfaceC164837mq A01;
    public final C36446HTd A02;
    public final C1076553s A03;
    public final InterfaceC162177iJ A04;
    public final Executor A05;
    public final InterfaceC90384Js A06;
    public final InterfaceC164987n6 A07;
    public final Executor A08;

    static {
        Map mapA00 = C52792Wy.A00("component_tag", "vito2");
        C24750yX.A0C(mapA00);
        A09 = mapA00;
        HashMap map = new HashMap(2);
        map.put("origin", "memory_bitmap");
        map.put("origin_sub", "shortcut");
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        C24750yX.A0C(mapUnmodifiableMap);
        A0A = mapUnmodifiableMap;
    }

    public C5LY(InterfaceC90384Js interfaceC90384Js, HTa hTa, InterfaceC164987n6 interfaceC164987n6, InterfaceC164837mq interfaceC164837mq, C36446HTd c36446HTd, C1076553s c1076553s, InterfaceC162177iJ interfaceC162177iJ, Executor executor, Executor executor2) {
        C24750yX.A0G(hTa, 1);
        C24750yX.A0G(c36446HTd, 2);
        C24750yX.A0G(executor, 3);
        C24750yX.A0G(c1076553s, 5);
        C24750yX.A0G(interfaceC162177iJ, 7);
        this.A00 = hTa;
        this.A02 = c36446HTd;
        this.A08 = executor;
        this.A05 = executor2;
        this.A03 = c1076553s;
        this.A01 = interfaceC164837mq;
        this.A04 = interfaceC162177iJ;
        this.A06 = interfaceC90384Js;
        this.A07 = interfaceC164987n6;
    }

    public static final C111725Lp A00(C2D2 c2d2, C4AG c4ag, C1075753k c1075753k, AbstractC36450HTk abstractC36450HTk) {
        Map map;
        Uri uri;
        boolean z;
        C111735Lq c111735Lq;
        AnonymousClass432 anonymousClass432 = null;
        Map mapAnh = c2d2 != null ? ((InterfaceC90584Kp) c2d2.A09()).Anh() : null;
        C1075753k c1075753kAsX = abstractC36450HTk.AsX();
        if (c1075753kAsX != null) {
            z = c1075753kAsX.A07;
            C2CD c2cd = c1075753kAsX.A05;
            uri = c2cd != null ? c2cd.A05 : null;
            Object obj = c1075753kAsX.A06.get("image_source_extras");
            map = obj instanceof Map ? (Map) obj : null;
        } else {
            map = null;
            uri = null;
            z = false;
        }
        Map map2 = A09;
        Map map3 = A0A;
        Map map4 = c4ag != null ? ((AbstractC29761Kr) c4ag).A04 : null;
        Rect rect = abstractC36450HTk.A00;
        Drawable drawableA02 = abstractC36450HTk.A02(1);
        InterfaceC84623wX interfaceC84623wX = !(drawableA02 instanceof C111675Lk) ? null : ((C111675Lk) drawableA02).A04;
        Drawable drawableA022 = abstractC36450HTk.A02(1);
        C111725Lp c111725LpA00 = AbstractC111715Lo.A00(!(drawableA022 instanceof C111675Lk) ? null : ((C111675Lk) drawableA022).A03, rect, uri, interfaceC84623wX, abstractC36450HTk.AdS(), map2, map3, map4, map, mapAnh, z);
        Map map5 = c1075753k.A06;
        c111725LpA00.A0A = map5.get("smart_fetch_strategy");
        c111725LpA00.A0B = map5.get("smart_mod_result");
        Object obj2 = map5.get("smart_original_url");
        c111725LpA00.A03 = obj2 instanceof Uri ? (Uri) obj2 : null;
        c111725LpA00.A0C = ((C111585Lb) abstractC36450HTk).A09;
        InterfaceC162197iL interfaceC162197iL = c1075753k.A04;
        c111725LpA00.A07 = interfaceC162197iL;
        if ((interfaceC162197iL instanceof C111735Lq) && (c111735Lq = (C111735Lq) interfaceC162197iL) != null) {
            anonymousClass432 = c111735Lq.A01;
        }
        c111725LpA00.A09 = anonymousClass432;
        return c111725LpA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C2D2 c2d2, C4AG c4ag, C1075753k c1075753k, C5LY c5ly, C111585Lb c111585Lb, boolean z) {
        Drawable drawable;
        Drawable drawableAKA;
        C111725Lp c111725LpA00;
        int i;
        C111675Lk c111675Lk = c111585Lb.A0H;
        C36446HTd c36446HTd = c5ly.A02;
        C53F c53f = c1075753k.A03;
        c36446HTd.A01(c111675Lk, c53f);
        if (c2d2 != null) {
            Resources resources = c1075753k.A00;
            InterfaceC162187iK interfaceC162187iK = c53f.A0G;
            if (interfaceC162187iK == null) {
                interfaceC162187iK = c36446HTd.A00;
            }
            drawableAKA = interfaceC162187iK.AKA(resources, c53f, (C4LQ) c2d2.A09());
            drawable = drawableAKA;
            if (drawableAKA == null) {
            }
            c111675Lk.A03(drawableAKA);
            c111585Lb.A0C(c111675Lk, c2d2);
            if (!z || (i = c53f.A01) <= 0) {
                c111585Lb.A08();
            } else {
                c111585Lb.A0A(i);
            }
            if (c53f.A0J && (drawable instanceof Animatable)) {
                ((Animatable) drawable).start();
            }
            c111725LpA00 = A00(c2d2, c4ag, c1075753k, c111585Lb);
            if (c2d2 != null) {
                C4LQ c4lq = (C4LQ) c2d2.A09();
                c4lfAsR = c4lq != null ? c4lq.AsR() : null;
                c111585Lb.A0J.A01(((AbstractC36450HTk) c111585Lb).A00, c2d2);
            }
            if (c4ag != null || c4ag.BXc()) {
                c111585Lb.A0J.C5j(drawable, c111725LpA00, c1075753k, c4lfAsR, c111585Lb.A00, c111585Lb.AsQ());
                if (c111585Lb.A0D) {
                    c111585Lb.A04 = c111725LpA00;
                }
            } else {
                c111585Lb.A0J.C9x(c1075753k, c4lfAsR, c111585Lb.AsQ());
            }
            c111585Lb.A0I.C8x(c111585Lb);
            c111585Lb.A09((c4ag != null || c4ag.BXc()) ? 1.0f : c4ag.B7m());
            c5ly.A04.DHT(c111725LpA00, c111585Lb);
        }
        drawable = null;
        drawableAKA = C111665Lj.A00;
        c111675Lk.A03(drawableAKA);
        c111585Lb.A0C(c111675Lk, c2d2);
        if (z) {
            c111585Lb.A08();
        }
        if (c53f.A0J) {
            ((Animatable) drawable).start();
        }
        c111725LpA00 = A00(c2d2, c4ag, c1075753k, c111585Lb);
        if (c2d2 != null) {
        }
        if (c4ag != null) {
            c111585Lb.A0J.C5j(drawable, c111725LpA00, c1075753k, c4lfAsR, c111585Lb.A00, c111585Lb.AsQ());
            if (c111585Lb.A0D) {
            }
        }
        c111585Lb.A0I.C8x(c111585Lb);
        c111585Lb.A09((c4ag != null || c4ag.BXc()) ? 1.0f : c4ag.B7m());
        c5ly.A04.DHT(c111725LpA00, c111585Lb);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x003d A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:40:0x0015, B:42:0x0019, B:44:0x001d, B:46:0x0023, B:48:0x002c, B:50:0x0030, B:57:0x004b, B:51:0x0039, B:53:0x003d, B:54:0x0041, B:56:0x0045), top: B:67:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0045 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:40:0x0015, B:42:0x0019, B:44:0x001d, B:46:0x0023, B:48:0x002c, B:50:0x0030, B:57:0x004b, B:51:0x0039, B:53:0x003d, B:54:0x0041, B:56:0x0045), top: B:67:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A02(C1075753k c1075753k, C111585Lb c111585Lb, long j) {
        Drawable c111675Lk;
        int i;
        C36446HTd c36446HTd = this.A02;
        Resources resources = c1075753k.A00;
        C53F c53f = c1075753k.A03;
        if (C2B6.A00().Bc3()) {
            C2B6.A03("HierarcherImpl#buildPlaceholderDrawable");
        }
        try {
            Drawable drawableA00 = c53f.A0B;
            if (drawableA00 == null && (i = c53f.A03) != 0) {
                try {
                    drawableA00 = resources.getDrawable(i);
                } catch (Resources.NotFoundException e) {
                    AbstractC17300kB.A08("HierarcherImpl", "Placeholder drawable not found in Resources", e);
                }
            }
            if (drawableA00 != null) {
                if (c53f.A0O) {
                    drawableA00 = c36446HTd.A00(resources, drawableA00, c53f);
                }
                InterfaceC84623wX interfaceC84623wX = c53f.A0E;
                c111675Lk = interfaceC84623wX == null ? new C111675Lk(drawableA00, interfaceC84623wX) : drawableA00;
            } else {
                Integer num = c53f.A0I;
                if (num != null) {
                    drawableA00 = new ColorDrawable(num.intValue());
                    if (c53f.A0O) {
                    }
                    InterfaceC84623wX interfaceC84623wX2 = c53f.A0E;
                    if (interfaceC84623wX2 == null) {
                    }
                } else {
                    c111675Lk = C111665Lj.A00;
                }
            }
            if (C2B6.A00().Bc3()) {
                C2B6.A02();
            }
            c111585Lb.A03(c111675Lk, 0);
            c111585Lb.A0C(null, null);
            c111585Lb.A0J.CKF(c111675Lk, c1075753k, j);
        } catch (Throwable th) {
            C2B6.A01();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0033 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:43:0x0016, B:45:0x001b, B:47:0x001f, B:48:0x0024, B:50:0x0028, B:52:0x0033, B:54:0x0037, B:55:0x003b, B:57:0x003f), top: B:74:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(C4AG c4ag, C1075753k c1075753k, C111585Lb c111585Lb) {
        Drawable c111675Lk;
        C36446HTd c36446HTd = this.A02;
        Resources resources = c1075753k.A00;
        C53F c53f = c1075753k.A03;
        if (C2B6.A00().Bc3()) {
            C2B6.A03("HierarcherImpl#buildErrorDrawable");
        }
        try {
            Drawable drawableA00 = c53f.A09;
            if (drawableA00 == null) {
                int i = c53f.A00;
                if (i != 0) {
                    drawableA00 = resources.getDrawable(i);
                } else {
                    Integer num = c53f.A0H;
                    if (num != null) {
                        drawableA00 = new ColorDrawable(num.intValue());
                    }
                    C2B6.A01();
                    c111675Lk = null;
                }
                if (drawableA00 == null) {
                }
            } else if (drawableA00 == null) {
                if (c53f.A0N) {
                    drawableA00 = c36446HTd.A00(resources, drawableA00, c53f);
                }
                InterfaceC84623wX interfaceC84623wX = c53f.A0D;
                if (interfaceC84623wX != null) {
                    Matrix matrix = C111655Li.A03;
                    c111675Lk = new C111675Lk(c53f.A06, drawableA00, interfaceC84623wX);
                } else {
                    c111675Lk = drawableA00;
                }
            } else {
                C2B6.A01();
                c111675Lk = null;
            }
            c111585Lb.A09(1.0f);
            c111585Lb.A0C(c111675Lk, null);
            int i2 = c53f.A01;
            if (i2 <= 0) {
                c111585Lb.A08();
            } else {
                c111585Lb.A0A(i2);
            }
            C111725Lp c111725LpA00 = A00((C2D2) c4ag.BAr(), c4ag, c1075753k, c111585Lb);
            if (c4ag.BXc()) {
                c111585Lb.A0J.C4n(c111675Lk, c111725LpA00, c1075753k, c4ag.Anr(), c111585Lb.AsQ());
            } else {
                c111585Lb.A0J.C9u(c1075753k, c4ag.Anr(), c111585Lb.AsQ());
            }
            c111585Lb.A0I.C8n(c111585Lb);
            this.A04.DHT(c111725LpA00, c111585Lb);
        } finally {
            C2B6.A01();
        }
    }

    public void A04(C111585Lb c111585Lb) {
        C1075753k c1075753k = c111585Lb.A05;
        if (c1075753k != null) {
            c111585Lb.A0J.COp(A00(null, null, c1075753k, c111585Lb), c1075753k, c111585Lb.AsQ());
        }
        c111585Lb.A0I.C8w(c111585Lb);
    }

    @Override // p000X.InterfaceC164557mN
    public Drawable AK9(String str) {
        Handler handler = C111585Lb.A0R;
        HTa hTa = this.A00;
        boolean zA0R = hTa.A0R();
        InterfaceC90384Js interfaceC90384Js = this.A06;
        return new C111585Lb(this.A07, interfaceC90384Js != null ? (C1077354a) interfaceC90384Js.get() : null, str, zA0R, hTa.A0J(), hTa.A0I(), hTa.A0H(), hTa.A0G());
    }

    @Override // p000X.InterfaceC164557mN
    public boolean ATM(Rect rect, ContextChain contextChain, InterfaceC44428KwW interfaceC44428KwW, C7n7 c7n7, C1075753k c1075753k, InterfaceC164837mq interfaceC164837mq, InterfaceC60151UAv interfaceC60151UAv, Object obj) throws Resources.NotFoundException {
        Drawable c111675Lk;
        Drawable drawableA00;
        C111725Lp c111725Lp;
        C24750yX.A0G(c7n7, 0);
        C24750yX.A0G(c1075753k, 1);
        if (!(c7n7 instanceof C111585Lb)) {
            AbstractC17300kB.A05("FrescoController2Impl", AnonymousClass001.A0Z(c7n7, "Drawable not supported ", AnonymousClass001.A0k()));
            return false;
        }
        HTa hTa = this.A00;
        if (!hTa.A0L() || !(c1075753k.A04 instanceof AnonymousClass540)) {
            C111585Lb c111585Lb = (C111585Lb) c7n7;
            ((AbstractC36450HTk) c111585Lb).A00 = rect;
            boolean z = c111585Lb.A0C;
            boolean z2 = c111585Lb.A0D;
            if (!z && c111585Lb.A06 == this && c111585Lb.A0B) {
                if (hTa.A0S() ? c1075753k.A00(c111585Lb.A05, c111585Lb.BRS()) : c1075753k.equals(c111585Lb.A05)) {
                    C111585Lb.A0S.A01(c111585Lb);
                    c111585Lb.A0B();
                    if (z2) {
                        C111725Lp c111725LpA00 = A00(null, null, c1075753k, (AbstractC36450HTk) c7n7);
                        C5LU c5lu = c111585Lb.A0J;
                        c5lu.CXV(c111725LpA00, c1075753k, obj, c111585Lb.AsQ());
                        InterfaceC164987n6 interfaceC164987n6 = c111585Lb.A0I;
                        interfaceC164987n6.C8o(c7n7);
                        Drawable drawableAXc = c111585Lb.AXc();
                        if (drawableAXc != null && (c111725Lp = c111585Lb.A04) != null) {
                            Map mapA0w = c111725Lp.A0F;
                            if (mapA0w == null) {
                                mapA0w = AnonymousClass001.A0w();
                            }
                            c5lu.C5j(drawableAXc, c111725Lp, c1075753k, new C5M3(C54572by.A03, mapA0w, drawableAXc.getIntrinsicWidth(), drawableAXc.getIntrinsicHeight(), 0), 7, c111585Lb.AsQ());
                            interfaceC164987n6.C8x(c7n7);
                            return true;
                        }
                    }
                }
            }
            if (c111585Lb.A0B) {
                c111585Lb.A0I.C25(c7n7);
            }
            c111585Lb.close();
            if (z) {
                c111585Lb.A0C = true;
            }
            if (z2) {
                c111585Lb.A0D = z2;
            }
            c111585Lb.A06 = this;
            c111585Lb.A05 = c1075753k;
            c111585Lb.A07 = obj;
            C5LU c5lu2 = c111585Lb.A0J;
            c5lu2.A04 = interfaceC60151UAv;
            c5lu2.A03 = this.A01;
            c5lu2.A02 = interfaceC164837mq;
            if (interfaceC44428KwW != null) {
                c5lu2.A01 = new K7V(interfaceC44428KwW);
                C5LU.A00(c5lu2);
            } else {
                c5lu2.A01 = null;
                C5LU.A00(c5lu2);
            }
            C36446HTd c36446HTd = this.A02;
            Resources resources = c1075753k.A00;
            C53F c53f = c1075753k.A03;
            Drawable drawable = c53f.A0A;
            if (drawable == null) {
                int i = c53f.A02;
                drawable = i == 0 ? null : resources.getDrawable(i);
            }
            c111585Lb.D2R(drawable);
            long jIncrementAndGet = AbstractC111705Ln.A00.incrementAndGet();
            synchronized (c111585Lb) {
                c111585Lb.A01 = jIncrementAndGet;
            }
            AbstractC36450HTk abstractC36450HTk = (AbstractC36450HTk) c7n7;
            C111725Lp c111725LpA002 = A00(null, null, c1075753k, abstractC36450HTk);
            c5lu2.CXV(c111725LpA002, c1075753k, obj, jIncrementAndGet);
            InterfaceC164987n6 interfaceC164987n62 = c111585Lb.A0I;
            interfaceC164987n62.C8o(c7n7);
            InterfaceC162197iL interfaceC162197iL = c1075753k.A04;
            if (interfaceC162197iL instanceof C5M1) {
                C24750yX.A0K(interfaceC162197iL, "null cannot be cast to non-null type com.facebook.fresco.vito.source.BitmapImageSource");
                C2D2 c2d2A03 = C2D2.A03(AbstractC54852cS.A00(((C5M1) interfaceC162197iL).A00, new C4AP() { // from class: X.7c0
                    @Override // p000X.C4AP
                    public /* bridge */ /* synthetic */ void Cml(Object obj2) {
                    }
                }, C54572by.A03));
                C24750yX.A0C(c2d2A03);
                try {
                    c111585Lb.A00 = 5;
                    A01(c2d2A03, null, c1075753k, this, c111585Lb, true);
                    c111585Lb.A0B = true;
                    this.A04.DHT(c111725LpA002, abstractC36450HTk);
                    return true;
                } finally {
                    c2d2A03.close();
                }
            }
            if (interfaceC162197iL instanceof C5M2) {
                C24750yX.A0K(interfaceC162197iL, "null cannot be cast to non-null type com.facebook.fresco.vito.source.DrawableImageSource");
                drawableA00 = ((C5M2) interfaceC162197iL).A00;
            } else {
                if (!(interfaceC162197iL instanceof C1078054i)) {
                    C2D2 c2d2A00 = this.A03.A00(c1075753k);
                    try {
                        if (C2D2.A06(c2d2A00)) {
                            c111585Lb.A00 = 6;
                            A01(c2d2A00, null, c1075753k, this, c111585Lb, true);
                            c111585Lb.A0B = true;
                            this.A04.DHT(c111725LpA002, abstractC36450HTk);
                            return true;
                        }
                        C2D2.A04(c2d2A00);
                        if (C2B6.A00().Bc3()) {
                            C2B6.A03("HierarcherImpl#buildProgressDrawable");
                        }
                        try {
                            int i2 = c53f.A04;
                            if (i2 != 0 || c53f.A0C != null) {
                                Drawable drawable2 = c53f.A0C;
                                if (drawable2 == null) {
                                    drawable2 = resources.getDrawable(i2);
                                }
                                if (drawable2 != null) {
                                    drawable2.setLevel(0);
                                    InterfaceC84623wX interfaceC84623wX = c53f.A0F;
                                    c111675Lk = interfaceC84623wX != null ? new C111675Lk(drawable2, interfaceC84623wX) : drawable2;
                                    if (C2B6.A00().Bc3()) {
                                        C2B6.A02();
                                    }
                                }
                                c111585Lb.A03(c111675Lk, 2);
                                c111585Lb.A09(0.0f);
                                c111585Lb.A06(2);
                                A02(c1075753k, c111585Lb, jIncrementAndGet);
                                this.A08.execute(new Runnable() { // from class: X.5Uf
                                    public static final String __redex_internal_original_name = "FrescoController2Impl$fetch$fetchRunnable$1";
                                    public final /* synthetic */ long A00;
                                    public final /* synthetic */ Rect A01;
                                    public final /* synthetic */ C7n7 A02;
                                    public final /* synthetic */ C1075753k A03;
                                    public final /* synthetic */ C5LY A04;
                                    public final /* synthetic */ Object A05;

                                    public RunnableC113525Uf(Rect rect2, C7n7 c7n72, C1075753k c1075753k2, C5LY this, Object obj2, long jIncrementAndGet2) {
                                        j = jIncrementAndGet2;
                                        c7n7 = c7n72;
                                        c5ly = this;
                                        c1075753k = c1075753k2;
                                        obj = obj2;
                                        rect = rect2;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j = j;
                                        C7n7 c7n72 = c7n7;
                                        C111585Lb c111585Lb2 = (C111585Lb) c7n72;
                                        if (j == c111585Lb2.AsQ()) {
                                            C5LY c5ly = c5ly;
                                            C1076553s c1076553s = c5ly.A03;
                                            C1075753k c1075753k2 = c1075753k;
                                            Object obj2 = obj;
                                            InterfaceC90054Ia interfaceC90054Ia = c111585Lb2.A0K;
                                            Rect rect2 = rect;
                                            C4AG c4agA01 = c1076553s.A01(rect2 != null ? new AnonymousClass431(rect2.width(), rect2.height()) : null, c1075753k2, interfaceC90054Ia, obj2, j);
                                            synchronized (c111585Lb2) {
                                                if (j == c111585Lb2.AsQ()) {
                                                    C4AG c4ag = c111585Lb2.A03;
                                                    if (c4ag != null && c4ag != c4agA01) {
                                                        c4ag.AGF();
                                                    }
                                                    c111585Lb2.A03 = c4agA01;
                                                }
                                            }
                                            c4agA01.DDv((AnonymousClass495) c7n72, c5ly.A05);
                                        }
                                    }
                                });
                                c111585Lb.A0B = true;
                                this.A04.DHT(null, abstractC36450HTk);
                                return false;
                            }
                            if (C2B6.A00().Bc3()) {
                                C2B6.A02();
                            }
                            c111675Lk = null;
                            c111585Lb.A03(c111675Lk, 2);
                            c111585Lb.A09(0.0f);
                            c111585Lb.A06(2);
                            A02(c1075753k2, c111585Lb, jIncrementAndGet2);
                            this.A08.execute(new Runnable() { // from class: X.5Uf
                                public static final String __redex_internal_original_name = "FrescoController2Impl$fetch$fetchRunnable$1";
                                public final /* synthetic */ long A00;
                                public final /* synthetic */ Rect A01;
                                public final /* synthetic */ C7n7 A02;
                                public final /* synthetic */ C1075753k A03;
                                public final /* synthetic */ C5LY A04;
                                public final /* synthetic */ Object A05;

                                public RunnableC113525Uf(Rect rect2, C7n7 c7n72, C1075753k c1075753k2, C5LY this, Object obj2, long jIncrementAndGet2) {
                                    j = jIncrementAndGet2;
                                    c7n7 = c7n72;
                                    c5ly = this;
                                    c1075753k = c1075753k2;
                                    obj = obj2;
                                    rect = rect2;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    long j = j;
                                    C7n7 c7n72 = c7n7;
                                    C111585Lb c111585Lb2 = (C111585Lb) c7n72;
                                    if (j == c111585Lb2.AsQ()) {
                                        C5LY c5ly = c5ly;
                                        C1076553s c1076553s = c5ly.A03;
                                        C1075753k c1075753k2 = c1075753k;
                                        Object obj2 = obj;
                                        InterfaceC90054Ia interfaceC90054Ia = c111585Lb2.A0K;
                                        Rect rect2 = rect;
                                        C4AG c4agA01 = c1076553s.A01(rect2 != null ? new AnonymousClass431(rect2.width(), rect2.height()) : null, c1075753k2, interfaceC90054Ia, obj2, j);
                                        synchronized (c111585Lb2) {
                                            if (j == c111585Lb2.AsQ()) {
                                                C4AG c4ag = c111585Lb2.A03;
                                                if (c4ag != null && c4ag != c4agA01) {
                                                    c4ag.AGF();
                                                }
                                                c111585Lb2.A03 = c4agA01;
                                            }
                                        }
                                        c4agA01.DDv((AnonymousClass495) c7n72, c5ly.A05);
                                    }
                                }
                            });
                            c111585Lb.A0B = true;
                            this.A04.DHT(null, abstractC36450HTk);
                            return false;
                        } catch (Throwable th) {
                            C2B6.A01();
                            throw th;
                        }
                    } finally {
                        C2D2.A04(c2d2A00);
                    }
                }
                C24750yX.A0K(interfaceC162197iL, "null cannot be cast to non-null type com.facebook.fresco.vito.source.DrawableResImageSource");
                drawableA00 = ((C1078054i) interfaceC162197iL).A00(resources);
            }
            C111675Lk c111675Lk2 = c111585Lb.A0H;
            c36446HTd.A01(c111675Lk2, c53f);
            Drawable drawableA002 = c36446HTd.A00(resources, drawableA00, c53f);
            c111675Lk2.A03(drawableA002);
            c111585Lb.A0C(c111675Lk2, null);
            c111585Lb.A08();
            c111585Lb.A00 = 7;
            c111585Lb.A0B = true;
            if (c53f.A0J && (drawableA00 instanceof Animatable)) {
                ((Animatable) drawableA00).start();
            }
            Map map = c111725LpA002.A0F;
            if (map == null) {
                map = new HashMap();
            }
            c5lu2.C5j(drawableA002, c111725LpA002, c1075753k2, new C5M3(C54572by.A03, map, drawableA00.getIntrinsicWidth(), drawableA00.getIntrinsicHeight(), 0), 7, c111585Lb.AsQ());
            interfaceC164987n62.C8x(c111585Lb);
            this.A04.DHT(c111725LpA002, c111585Lb);
            return true;
        }
        C111585Lb c111585Lb2 = (C111585Lb) c7n72;
        c111585Lb2.close();
        InterfaceC164837mq interfaceC164837mq2 = this.A01;
        C5LU c5lu3 = c111585Lb2.A0J;
        c5lu3.A03 = interfaceC164837mq2;
        c5lu3.C2m(obj2);
        Resources resources2 = c1075753k2.A00;
        C53F c53f2 = c1075753k2.A03;
        Drawable drawable3 = c53f2.A0A;
        if (drawable3 == null) {
            int i3 = c53f2.A02;
            drawable3 = i3 == 0 ? null : resources2.getDrawable(i3);
        }
        c111585Lb2.D2R(drawable3);
        A02(c1075753k2, c111585Lb2, Long.MAX_VALUE);
        return true;
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmo(C7n7 c7n7) {
        C24750yX.A0G(c7n7, 0);
        if (!(c7n7 instanceof C111585Lb)) {
            AbstractC17300kB.A05("FrescoController2Impl", AnonymousClass001.A0Z(c7n7, "Drawable not supported ", AnonymousClass001.A0k()));
            return;
        }
        C111585Lb c111585Lb = (C111585Lb) c7n7;
        c111585Lb.A0I.CRY(c7n7);
        long jA03 = this.A00.A03();
        if (c111585Lb.A0A) {
            return;
        }
        C111585Lb.A0R.postDelayed(c111585Lb.A0L, jA03);
        c111585Lb.A0A = true;
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmq(C7n7 c7n7) {
        C5LY c5ly;
        C24750yX.A0G(c7n7, 0);
        if (!(c7n7 instanceof C111585Lb)) {
            AbstractC17300kB.A05("FrescoController2Impl", AnonymousClass001.A0Z(c7n7, "Drawable not supported ", AnonymousClass001.A0k()));
            return;
        }
        C111585Lb c111585Lb = (C111585Lb) c7n7;
        c111585Lb.A0I.COr(c7n7);
        if (!c111585Lb.A0M && (c5ly = c111585Lb.A06) != null) {
            c5ly.A04(c111585Lb);
        }
        c111585Lb.close();
    }

    @Override // p000X.InterfaceC164557mN
    public void Cmt(C7n7 c7n7) {
        C5LY c5ly;
        C24750yX.A0G(c7n7, 0);
        if (!(c7n7 instanceof C111585Lb)) {
            AbstractC17300kB.A05("FrescoController2Impl", AnonymousClass001.A0Z(c7n7, "Drawable not supported ", AnonymousClass001.A0k()));
            return;
        }
        C111585Lb c111585Lb = (C111585Lb) c7n7;
        c111585Lb.A0I.CRZ(c7n7);
        c111585Lb.A0B();
        C111585Lb.A0S.A02(c111585Lb);
        if (c111585Lb.A0M || (c5ly = c111585Lb.A06) == null) {
            return;
        }
        c5ly.A04(c111585Lb);
    }
}
