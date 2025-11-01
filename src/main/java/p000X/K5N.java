package p000X;

import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public abstract class K5N implements InterfaceC44505Kxn, InterfaceC162107iC {
    public static final Map A0H = C52792Wy.A00("component_tag", "drawee");
    public static final Map A0I;
    public Drawable A00;
    public C111595Lc A01;
    public HWO A02;
    public InterfaceC44586Kz6 A03;
    public HWS A04;
    public C40232J5v A05;
    public C113455Tv A06;
    public Object A07;
    public String A08;
    public Executor A09;
    public boolean A0A;
    public C4AG A0B;
    public Object A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public Drawable A0G;

    static {
        HashMap map = new HashMap(2);
        map.put("origin", "memory_bitmap");
        map.put("origin_sub", "shortcut");
        A0I = Collections.unmodifiableMap(map);
    }

    private HWS A03() {
        HWS hws = this.A04;
        if (hws != null) {
            return hws;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("mSettableDraweeHierarchy is null; Caller context: ");
        throw AnonymousClass001.A0P(AnonymousClass001.A0b(this.A07, sbA0k));
    }

    private C111725Lp A04(Uri uri, Map map, Map map2) {
        InterfaceC84623wX interfaceC84623wX;
        PointF pointF;
        C111675Lk c111675Lk;
        C111675Lk c111675Lk2;
        HWS hws = this.A04;
        if (hws != null) {
            if (HWS.A01(hws, 2) instanceof C111675Lk) {
                InterfaceC111635Lg interfaceC111635LgA01 = HWS.A01(hws, 2);
                if (interfaceC111635LgA01 instanceof C111675Lk) {
                    c111675Lk = (C111675Lk) interfaceC111635LgA01;
                } else {
                    Drawable drawableA02 = HWT.A02(interfaceC111635LgA01.CyY(HWT.A00), InterfaceC84623wX.A09);
                    interfaceC111635LgA01.CyY(drawableA02);
                    C0CO.A03(drawableA02, "Parent has no child drawable!");
                    c111675Lk = (C111675Lk) drawableA02;
                }
                interfaceC84623wX = c111675Lk.A04;
            } else {
                interfaceC84623wX = null;
            }
            if (HWS.A01(hws, 2) instanceof C111675Lk) {
                InterfaceC111635Lg interfaceC111635LgA012 = HWS.A01(hws, 2);
                if (interfaceC111635LgA012 instanceof C111675Lk) {
                    c111675Lk2 = (C111675Lk) interfaceC111635LgA012;
                } else {
                    Drawable drawableA022 = HWT.A02(interfaceC111635LgA012.CyY(HWT.A00), InterfaceC84623wX.A09);
                    interfaceC111635LgA012.CyY(drawableA022);
                    C0CO.A03(drawableA022, "Parent has no child drawable!");
                    c111675Lk2 = (C111675Lk) drawableA022;
                }
                pointF = c111675Lk2.A03;
            } else {
                pointF = null;
            }
        } else {
            interfaceC84623wX = null;
            pointF = null;
        }
        Map map3 = A0H;
        Map map4 = A0I;
        HWS hws2 = this.A04;
        return AbstractC111715Lo.A00(pointF, hws2 == null ? null : hws2.A05.getBounds(), uri, interfaceC84623wX, this.A07, map3, map4, map, null, map2, false);
    }

    public static C4LF A05(C2D2 c2d2) {
        C0CO.A04(C2D2.A06(c2d2));
        return ((C4LQ) c2d2.A09()).AsR();
    }

    private void A06() {
        Map map;
        boolean z = this.A0F;
        this.A0F = false;
        this.A0D = false;
        C4AG c4ag = this.A0B;
        Map map2 = null;
        if (c4ag != null) {
            map = ((AbstractC29761Kr) c4ag).A04;
            c4ag.AGF();
            this.A0B = null;
        } else {
            map = null;
        }
        Object obj = this.A0G;
        if (obj != null && (obj instanceof InterfaceC44220Kt2)) {
            ((InterfaceC44220Kt2) obj).APu();
        }
        this.A0G = null;
        Object obj2 = this.A0C;
        if (obj2 != null) {
            Map mapAnh = A05((C2D2) obj2).Anh();
            A0B(this.A0C);
            C2D2.A04((C2D2) this.A0C);
            this.A0C = null;
            map2 = mapAnh;
        }
        if (z) {
            InterfaceC44586Kz6 interfaceC44586Kz6 = this.A03;
            if (interfaceC44586Kz6 == null) {
                interfaceC44586Kz6 = C36444HTb.A00;
            }
            interfaceC44586Kz6.COm(this.A08);
            this.A06.COo(A04(null, map, map2), this.A08);
        }
    }

    /* JADX WARN: Finally extract failed */
    public static void A07(C4AG c4ag, K5N k5n, Object obj, String str, float f, boolean z, boolean z2, boolean z3) {
        C2D2 c2d2;
        Drawable drawableA0K;
        try {
            if (C2B6.A04()) {
                C2B6.A03("AbstractDraweeController#onNewResultInternal");
            }
            if (A0C(c4ag, k5n, str)) {
                k5n.A02.A00(z ? HXC.ON_DATASOURCE_RESULT : HXC.ON_DATASOURCE_RESULT_INT);
                try {
                    AbstractC37853Hys abstractC37853Hys = (AbstractC37853Hys) k5n;
                    if (abstractC37853Hys instanceof C37852Hyr) {
                        c2d2 = (C2D2) obj;
                        drawableA0K = ((C37852Hyr) abstractC37853Hys).A0K(c2d2);
                    } else {
                        c2d2 = (C2D2) obj;
                        drawableA0K = abstractC37853Hys.A0K(c2d2);
                    }
                    Object obj2 = k5n.A0C;
                    Object obj3 = k5n.A0G;
                    k5n.A0C = obj;
                    k5n.A0G = drawableA0K;
                    try {
                        if (z) {
                            k5n.A0B(obj);
                            k5n.A0B = null;
                            k5n.A03().A07(drawableA0K, 1.0f, z2);
                        } else if (z3) {
                            k5n.A0B(obj);
                            k5n.A03().A07(drawableA0K, 1.0f, z2);
                        } else {
                            k5n.A0B(obj);
                            k5n.A03().A07(drawableA0K, f, z2);
                            C4LF c4lfA05 = A05(c2d2);
                            InterfaceC44586Kz6 interfaceC44586Kz6 = k5n.A03;
                            if (interfaceC44586Kz6 == null) {
                                interfaceC44586Kz6 = C36444HTb.A00;
                            }
                            interfaceC44586Kz6.C9v(str, c4lfA05);
                            k5n.A06.C9v(str, c4lfA05);
                            if (obj3 != null && obj3 != drawableA0K && (obj3 instanceof InterfaceC44220Kt2)) {
                                ((InterfaceC44220Kt2) obj3).APu();
                            }
                            if (obj2 != null && obj2 != obj) {
                                k5n.A0B(obj2);
                                C2D2.A04((C2D2) obj2);
                            }
                        }
                        C4LF c4lfA052 = A05(c2d2);
                        InterfaceC44586Kz6 interfaceC44586Kz62 = k5n.A03;
                        if (interfaceC44586Kz62 == null) {
                            interfaceC44586Kz62 = C36444HTb.A00;
                        }
                        interfaceC44586Kz62.C5i(k5n.A0D(), c4lfA052, str);
                        k5n.A06.C5h(k5n.A04(null, c4ag == null ? null : ((AbstractC29761Kr) c4ag).A04, c4lfA052.Anh()), c4lfA052, str);
                        if (obj3 != null) {
                            ((InterfaceC44220Kt2) obj3).APu();
                        }
                        if (obj2 != null) {
                            k5n.A0B(obj2);
                            C2D2.A04((C2D2) obj2);
                        }
                    } catch (Throwable th) {
                        if (obj3 != null && obj3 != drawableA0K && (obj3 instanceof InterfaceC44220Kt2)) {
                            ((InterfaceC44220Kt2) obj3).APu();
                        }
                        if (obj2 != null && obj2 != obj) {
                            k5n.A0B(obj2);
                            C2D2.A04((C2D2) obj2);
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    k5n.A0B(obj);
                    C2D2.A04((C2D2) obj);
                    A08(c4ag, k5n, str, e, z);
                }
            } else {
                k5n.A0B(obj);
                C2D2.A04((C2D2) obj);
                c4ag.AGF();
            }
            if (C2B6.A04()) {
                C2B6.A02();
            }
        } catch (Throwable th2) {
            C2B6.A01();
            throw th2;
        }
    }

    public static void A08(C4AG c4ag, K5N k5n, String str, Throwable th, boolean z) {
        if (C2B6.A04()) {
            C2B6.A03("AbstractDraweeController#onFailureInternal");
        }
        if (A0C(c4ag, k5n, str)) {
            k5n.A02.A00(z ? HXC.ON_DATASOURCE_FAILURE : HXC.ON_DATASOURCE_FAILURE_INT);
            if (z) {
                k5n.A0B = null;
                k5n.A0D = true;
                HWS hws = k5n.A04;
                if (hws != null) {
                    HTj hTj = hws.A03;
                    hTj.A02++;
                    HWS.A03(hws);
                    HWS.A06(hws, hTj.A02(5) == null ? 1 : 5);
                    hTj.A04();
                }
                C111725Lp c111725LpA04 = k5n.A04(null, c4ag == null ? null : ((AbstractC29761Kr) c4ag).A04, null);
                InterfaceC44586Kz6 interfaceC44586Kz6 = k5n.A03;
                if (interfaceC44586Kz6 == null) {
                    interfaceC44586Kz6 = C36444HTb.A00;
                }
                interfaceC44586Kz6.C4d(k5n.A08, th);
                k5n.A06.C4l(c111725LpA04, k5n.A08, th);
            } else {
                InterfaceC44586Kz6 interfaceC44586Kz62 = k5n.A03;
                if (interfaceC44586Kz62 == null) {
                    interfaceC44586Kz62 = C36444HTb.A00;
                }
                interfaceC44586Kz62.C9t(k5n.A08, th);
                k5n.A06.C9s(k5n.A08);
            }
        } else {
            c4ag.AGF();
        }
        if (C2B6.A04()) {
            C2B6.A02();
        }
    }

    private void A09(C4AG c4ag, Object obj) {
        Uri uri;
        C2CD c2cd;
        InterfaceC44586Kz6 interfaceC44586Kz6 = this.A03;
        if (interfaceC44586Kz6 == null) {
            interfaceC44586Kz6 = C36444HTb.A00;
        }
        interfaceC44586Kz6.CXT(this.A08, this.A07);
        C113455Tv c113455Tv = this.A06;
        String str = this.A08;
        Object obj2 = this.A07;
        AbstractC37853Hys abstractC37853Hys = (AbstractC37853Hys) this;
        C2CD c2cd2 = abstractC37853Hys.A07;
        C2CD c2cd3 = abstractC37853Hys.A08;
        C2CD[] c2cdArr = abstractC37853Hys.A0B;
        C24750yX.A0G(C2CD.A0S, 3);
        if ((c2cd2 == null || (uri = c2cd2.A05) == null) && (c2cdArr == null || c2cdArr.length == 0 || (c2cd = c2cdArr[0]) == null || (uri = c2cd.A05) == null)) {
            uri = c2cd3 != null ? c2cd3.A05 : null;
        }
        InterfaceC90584Kp interfaceC90584Kp = (InterfaceC90584Kp) obj;
        c113455Tv.CXU(A04(uri, c4ag == null ? null : ((AbstractC29761Kr) c4ag).A04, interfaceC90584Kp == null ? null : interfaceC90584Kp.Anh()), obj2, str);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.K5N) */
    public static synchronized void A0A(K5N k5n, Object obj, String str) {
        C111595Lc c111595Lc;
        synchronized (k5n) {
            if (C2B6.A04()) {
                C2B6.A03("AbstractDraweeController#init");
            }
            k5n.A02.A00(HXC.ON_INIT_CONTROLLER);
            if (!k5n.A0A && (c111595Lc = k5n.A01) != null) {
                c111595Lc.A01(k5n);
            }
            k5n.A0E = false;
            k5n.A06();
            C40232J5v c40232J5v = k5n.A05;
            if (c40232J5v != null) {
                c40232J5v.A04 = null;
                c40232J5v.A05 = false;
                c40232J5v.A06 = false;
                c40232J5v.A04 = k5n;
            }
            InterfaceC44586Kz6 interfaceC44586Kz6 = k5n.A03;
            if (interfaceC44586Kz6 instanceof Hz2) {
                Hz2 hz2 = (Hz2) interfaceC44586Kz6;
                synchronized (hz2) {
                    hz2.A00.clear();
                }
            } else {
                k5n.A03 = null;
            }
            HWS hws = k5n.A04;
            if (hws != null) {
                hws.A04.A03(hws.A02);
                HWS.A04(hws);
                HWU hwu = k5n.A04.A05;
                hwu.A00 = null;
                hwu.invalidateSelf();
                k5n.A04 = null;
            }
            k5n.A00 = null;
            k5n.A08 = str;
            k5n.A07 = obj;
            C2B6.A01();
        }
    }

    private void A0B(Object obj) {
        C2D2 c2d2;
        if (AbstractC17300kB.A00.BYv(2) && (c2d2 = (C2D2) obj) != null && c2d2.A0A()) {
            synchronized (c2d2.A02) {
            }
        }
    }

    public static boolean A0C(C4AG c4ag, K5N k5n, String str) {
        if (c4ag == null && k5n.A0B == null) {
            return true;
        }
        return str.equals(k5n.A08) && c4ag == k5n.A0B && k5n.A0F;
    }

    public Animatable A0D() {
        Object obj = this.A0G;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    public abstract C4AG A0E();

    public void A0F() {
        C2D2 c2d2AW5;
        InterfaceC90034Hy interfaceC90034Hy;
        if (C2B6.A04()) {
            C2B6.A03("AbstractDraweeController#submitRequest");
        }
        AbstractC37853Hys abstractC37853Hys = (AbstractC37853Hys) this;
        if (C2B6.A04()) {
            C2B6.A03("PipelineDraweeController#getCachedImage");
        }
        try {
            InterfaceC88864Cj interfaceC88864Cj = abstractC37853Hys.A05;
            if (interfaceC88864Cj == null || (interfaceC90034Hy = abstractC37853Hys.A01) == null) {
                C2B6.A01();
                c2d2AW5 = null;
            } else {
                c2d2AW5 = interfaceC88864Cj.AW5(interfaceC90034Hy);
                if (c2d2AW5 != null && !((C54572by) ((C4LQ) c2d2AW5.A09()).B8L()).A01) {
                    c2d2AW5.close();
                    C2B6.A01();
                    c2d2AW5 = null;
                }
            }
            if (c2d2AW5 != null) {
                if (C2B6.A04()) {
                    C2B6.A03("AbstractDraweeController#submitRequest->cache");
                }
                this.A0B = null;
                this.A0F = true;
                this.A0D = false;
                this.A02.A00(HXC.ON_SUBMIT_CACHE_HIT);
                A09(this.A0B, A05(c2d2AW5));
                synchronized (this) {
                }
                A07(this.A0B, this, c2d2AW5, this.A08, 1.0f, true, true, true);
            } else {
                this.A02.A00(HXC.ON_DATASOURCE_SUBMIT);
                HWS hws = this.A04;
                HTj hTj = hws.A03;
                if (hTj.A02(3) != null) {
                    hTj.A02++;
                    HWS.A05(hws, 0.0f);
                    hTj.A05();
                    hTj.A04();
                }
                this.A0F = true;
                this.A0D = false;
                C4AG c4agA0E = A0E();
                this.A0B = c4agA0E;
                A09(c4agA0E, null);
                this.A0B.DDv(new C37847Hym(this, this.A08, this.A0B.BRo()), this.A09);
            }
            if (C2B6.A04()) {
                C2B6.A02();
            }
        } finally {
            C2B6.A01();
        }
    }

    public void A0G(Drawable drawable) {
        this.A00 = drawable;
        HWS hws = this.A04;
        if (hws != null) {
            HWU hwu = hws.A05;
            hwu.A00 = drawable;
            hwu.invalidateSelf();
        }
    }

    public void A0H(InterfaceC44586Kz6 interfaceC44586Kz6) {
        C0CO.A02(interfaceC44586Kz6);
        InterfaceC44586Kz6 interfaceC44586Kz62 = this.A03;
        if (interfaceC44586Kz62 instanceof Hz2) {
            ((C36445HTc) interfaceC44586Kz62).A01(interfaceC44586Kz6);
            return;
        }
        if (interfaceC44586Kz62 != null) {
            if (C2B6.A04()) {
                C2B6.A03("AbstractDraweeController#createInternal");
            }
            Hz2 hz2 = new Hz2();
            hz2.A01(interfaceC44586Kz62);
            hz2.A01(interfaceC44586Kz6);
            C2B6.A01();
            interfaceC44586Kz6 = hz2;
        }
        this.A03 = interfaceC44586Kz6;
    }

    public abstract boolean A0I();

    public abstract boolean A0J();

    @Override // p000X.InterfaceC44505Kxn
    public void Bpd() {
        if (C2B6.A04()) {
            C2B6.A03("AbstractDraweeController#onAttach");
        }
        this.A02.A00(HXC.ON_ATTACH_CONTROLLER);
        C0CO.A02(this.A04);
        this.A01.A01(this);
        this.A0E = true;
        if (!this.A0F) {
            A0F();
        }
        if (C2B6.A04()) {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC44505Kxn
    public void C0D() {
        if (C2B6.A04()) {
            C2B6.A03("AbstractDraweeController#onDetach");
        }
        this.A02.A00(HXC.ON_DETACH_CONTROLLER);
        this.A0E = false;
        this.A01.A02(this);
        if (C2B6.A04()) {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC44505Kxn
    public void Czl(HWS hws) {
        this.A02.A00(hws != null ? HXC.ON_SET_HIERARCHY : HXC.ON_CLEAR_HIERARCHY);
        if (this.A0F) {
            this.A01.A01(this);
            release();
        }
        HWS hws2 = this.A04;
        if (hws2 != null) {
            HWU hwu = hws2.A05;
            hwu.A00 = null;
            hwu.invalidateSelf();
            this.A04 = null;
        }
        if (hws != null) {
            C0CO.A01(Boolean.valueOf(hws instanceof HWS));
            this.A04 = hws;
            Drawable drawable = this.A00;
            HWU hwu2 = hws.A05;
            hwu2.A00 = drawable;
            hwu2.invalidateSelf();
        }
    }

    @Override // p000X.InterfaceC162107iC
    public void release() {
        this.A02.A00(HXC.ON_RELEASE_CONTROLLER);
        C40232J5v c40232J5v = this.A05;
        if (c40232J5v != null) {
            c40232J5v.A05 = false;
            c40232J5v.A06 = false;
        }
        HWS hws = this.A04;
        if (hws != null) {
            hws.A04.A03(hws.A02);
            HWS.A04(hws);
        }
        A06();
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        c82733sbA00.A01("isAttached", this.A0E);
        c82733sbA00.A01("isRequestSubmitted", this.A0F);
        c82733sbA00.A01("hasFetchFailed", this.A0D);
        C2D2 c2d2 = (C2D2) this.A0C;
        C82733sb.A00(c82733sbA00, String.valueOf((c2d2 == null || !c2d2.A0A()) ? 0 : System.identityHashCode(c2d2.A02.A00())), "fetchedImage");
        C82733sb.A00(c82733sbA00, this.A02.toString(), "events");
        return c82733sbA00.toString();
    }
}
