package p000X;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.K9y, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42500K9y implements C4BP, InterfaceC89364Et, InterfaceC44256Ktd, C4BC, InterfaceC880648j {
    public static final InterfaceC873444p A0T;
    public int A00;
    public int A01;
    public Context A02;
    public C2HB A03;
    public C41761sE A04;
    public IXA A05;
    public IXB A06;
    public C20F A07;
    public InterfaceC78153k7 A08;
    public C20G A09;
    public C45111yW A0A;
    public C45111yW A0B;
    public C45111yW A0C;
    public C20H A0D;
    public AnonymousClass050 A0E;
    public AbstractC65272xU A0F;
    public InterfaceC873444p A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public ArrayList A0K;
    public ArrayList A0L;
    public AtomicReference A0M;
    public int A0N;
    public volatile int A0O;
    public volatile C1GB A0P;
    public volatile C2HB A0Q;
    public volatile C2G5 A0R;
    public volatile C49502Gb A0S;

    static {
        Looper mainLooper = Looper.getMainLooper();
        C24750yX.A0C(mainLooper);
        A0T = new HandlerC44511xU(mainLooper);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0010, B:9:0x0027, B:11:0x002b, B:12:0x002d), top: B:19:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0007 A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0010, B:9:0x0027, B:11:0x002b, B:12:0x002d), top: B:19:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0010, B:9:0x0027, B:11:0x002b, B:12:0x002d), top: B:19:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final J6A A00(C1GB c1gb, C42500K9y c42500K9y, C49502Gb c49502Gb, int i) {
        C1GB c1gb2;
        J6A j6a;
        synchronized (c42500K9y) {
            if (c1gb != null) {
                c42500K9y.A0P = c1gb;
                if (c49502Gb != null) {
                    c42500K9y.A0S = new C49502Gb(c49502Gb.A00);
                }
                int i2 = c42500K9y.A0N;
                c42500K9y.A0N = i2 + 1;
                int i3 = c42500K9y.A01;
                c42500K9y.A01 = i3 + 1;
                c1gb2 = (C1GB) c42500K9y.A0M.getAndSet(null);
                if (c1gb2 == null) {
                    c1gb2 = c42500K9y.A0P;
                }
                if (c49502Gb == null) {
                    c49502Gb = c42500K9y.A0S;
                }
                C20H c20h = new C20H(c42500K9y.A0D);
                C2G5 c2g5 = c42500K9y.A0R;
                C45111yW c45111yW = c42500K9y.A0A;
                C24750yX.A0G(c1gb2, 3);
                j6a = new J6A();
                j6a.A02 = i2;
                j6a.A00 = i3;
                j6a.A03 = c1gb2;
                j6a.A07 = c49502Gb;
                j6a.A06 = c20h;
                j6a.A04 = c2g5;
                j6a.A05 = c45111yW;
                j6a.A01 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (c49502Gb != null) {
                }
                int i22 = c42500K9y.A0N;
                c42500K9y.A0N = i22 + 1;
                int i32 = c42500K9y.A01;
                c42500K9y.A01 = i32 + 1;
                c1gb2 = (C1GB) c42500K9y.A0M.getAndSet(null);
                if (c1gb2 == null) {
                }
                if (c49502Gb == null) {
                }
                C20H c20h2 = new C20H(c42500K9y.A0D);
                C2G5 c2g52 = c42500K9y.A0R;
                C45111yW c45111yW2 = c42500K9y.A0A;
                C24750yX.A0G(c1gb2, 3);
                j6a = new J6A();
                j6a.A02 = i22;
                j6a.A00 = i32;
                j6a.A03 = c1gb2;
                j6a.A07 = c49502Gb;
                j6a.A06 = c20h2;
                j6a.A04 = c2g52;
                j6a.A05 = c45111yW2;
                j6a.A01 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        return j6a;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C2G5 A01(J6A j6a, int i) {
        boolean z;
        boolean zA1P;
        C41681s6 c41681s6 = new C41681s6(this.A02, this.A04, this.A07, this.A08, j6a.A05, this.A0B, "TreeRoot");
        int i2 = this.A00;
        C1GB c1gb = j6a.A03;
        C20H c20h = j6a.A06;
        C2G5 c2g5 = j6a.A04;
        int i3 = j6a.A02;
        int i4 = j6a.A01;
        if (i4 != 1) {
            z = i4 == 5;
        }
        C24750yX.A0G(c1gb, 3);
        C24750yX.A0G(c20h, 4);
        IXD ixd = new IXD(i2, z);
        ixd.A02 = c41681s6;
        ixd.A01 = c1gb;
        ixd.A04 = c20h;
        ixd.A03 = c2g5;
        ixd.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ArrayList arrayList = this.A0L;
        int i5 = 0;
        if (i4 != 0) {
            i5 = 1;
            if (i4 != 1) {
                i5 = 4;
                if (i4 != 4) {
                    i5 = 5;
                }
            }
        }
        C2G6 c2g6A00 = AbstractC465823e.A00(ixd, this.A0I, arrayList, i5);
        InterfaceC88704Bn interfaceC88704Bn = c2g6A00.A00;
        if (interfaceC88704Bn == null) {
            synchronized (this) {
                zA1P = AnonymousClass001.A1P(i3, this.A0N - 1);
            }
            if (C0RG.A01 == c2g6A00.A01 && zA1P && i > 0) {
                return A01(j6a, i - 1);
            }
            return null;
        }
        C2G5 c2g52 = (C2G5) interfaceC88704Bn;
        synchronized (this) {
            C2G5 c2g53 = this.A0R;
            if (c2g53 == null || c2g53.A00 < c2g52.A00) {
                this.A0R = c2g52;
            }
            C20H c20h2 = this.A0D;
            if (c20h2 != null) {
                c20h2.A0B(c2g52.A07);
            }
        }
        return c2g52;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2G5 A02(J6A j6a, C42500K9y c42500K9y) {
        boolean z;
        C2G5 c2g5 = j6a.A04;
        if (c2g5 != null) {
            z = C82753sd.A05(j6a.A03, c2g5.A01, true);
        }
        return (z && j6a.A06.A04().isEmpty() && C24750yX.areEqual(j6a.A05, c2g5 != null ? c2g5.A02.A07 : null)) ? c2g5 : c42500K9y.A01(j6a, 2);
    }

    public static final void A03(C2HB c2hb, C42500K9y c42500K9y) {
        synchronized (c42500K9y) {
            C2HB c2hb2 = c42500K9y.A03;
            if (c2hb != c2hb2) {
                c42500K9y.A03 = c2hb;
                if ((c2hb2 != null && !(c2hb2.A0A.A01 instanceof C479929i)) || !(c2hb.A0A.A01 instanceof C479929i)) {
                    C2G5 c2g5 = c2hb.A0A;
                    Runnable runnableDI0 = null;
                    try {
                        runnableDI0 = c2hb.A0C.A06.DI0(new C2IE(c2g5.A08, c2hb.A07, AbstractC466123i.A00(c2g5.A02)), c2hb.A09.A0D);
                        C2y1.A01(c2hb);
                        runnableDI0.run();
                    } catch (Throwable th) {
                        if (runnableDI0 != null) {
                            runnableDI0.run();
                        }
                        throw th;
                    }
                }
            }
        }
        AbstractC65272xU abstractC65272xU = c42500K9y.A0F;
        if (abstractC65272xU instanceof C65182xJ) {
            C24750yX.A0K(abstractC65272xU, AbstractC22351AkC.A00(657));
            ((C65182xJ) abstractC65272xU).A0z(c2hb, c2hb.A0C);
        }
    }

    public static final void A04(C42500K9y c42500K9y, int i) {
        synchronized (c42500K9y.A0J) {
            IXA ixa = c42500K9y.A05;
            if (ixa != null) {
                c42500K9y.A0G.Co1(ixa);
                c42500K9y.A05 = null;
            }
            IXA ixa2 = new IXA(c42500K9y, i);
            c42500K9y.A05 = ixa2;
            InterfaceC873444p interfaceC873444p = c42500K9y.A0G;
            interfaceC873444p.Chm(ixa2, interfaceC873444p.Bc3() ? AbstractC10760Rg.A0Z("doLayout ", c42500K9y.A0P.getSimpleName()) : "");
        }
    }

    public static final void A05(C42500K9y c42500K9y, int i) {
        synchronized (c42500K9y.A0J) {
            IXB ixb = c42500K9y.A06;
            if (ixb != null) {
                c42500K9y.A0G.Co1(ixb);
                c42500K9y.A06 = null;
            }
            IXB ixb2 = new IXB(c42500K9y, i);
            c42500K9y.A06 = ixb2;
            InterfaceC873444p interfaceC873444p = c42500K9y.A0G;
            interfaceC873444p.Chm(ixb2, interfaceC873444p.Bc3() ? AbstractC10760Rg.A0Z("doResolve ", c42500K9y.A0P.getSimpleName()) : "");
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.K9y) */
    public static final synchronized boolean A06(C2HB c2hb, C42500K9y c42500K9y) {
        synchronized (c42500K9y) {
            C2HB c2hb2 = c42500K9y.A0Q;
            if (c2hb.A08 > (c2hb2 != null ? c2hb2.A08 : -1)) {
                long j = c2hb.A09.A04;
                C49502Gb c49502Gb = c42500K9y.A0S;
                C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
                if (c49502Gb != null && j == c49502Gb.A00 && C24750yX.areEqual(c2hb.A0A, c42500K9y.A0R)) {
                    c42500K9y.A0Q = c2hb;
                    C20H c20h = c42500K9y.A0D;
                    if (c20h != null) {
                        c20h.A0A(c2hb.A0C);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public final C2HB A07(C1GB c1gb, long j) {
        int i;
        C2HB c2hb;
        C49502Gb c49502Gb;
        int i2;
        C24750yX.A0G(c1gb, 0);
        J6A j6aA00 = A00(c1gb, this, new C49502Gb(j), 0);
        C2G5 c2g5A02 = A02(j6aA00, this);
        if (c2g5A02 == null) {
            throw AnonymousClass001.A0P("We should always have a result for sync resolve!");
        }
        synchronized (this) {
            i = j6aA00.A00;
            c2hb = this.A0Q;
            c49502Gb = j6aA00.A07;
            if (c49502Gb == null) {
                c49502Gb = this.A0S;
            }
            i2 = j6aA00.A01;
        }
        if (c49502Gb != null) {
            boolean zEquals = c2g5A02.equals(c2hb != null ? c2hb.A0A : null);
            boolean zEquals2 = c49502Gb.equals(c2hb != null ? new C49502Gb(c2hb.A09.A04) : null);
            if (!zEquals || !zEquals2) {
                int i3 = this.A00;
                long j2 = c49502Gb.A00;
                IXC ixc = new IXC(i3, false);
                ixc.A00 = i;
                ixc.A03 = c2g5A02;
                ixc.A01 = j2;
                ixc.A02 = c2hb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ArrayList arrayList = this.A0K;
                int i4 = 0;
                if (i2 != 0) {
                    i4 = 1;
                    if (i2 != 1) {
                        i4 = 4;
                        if (i2 != 4) {
                            i4 = 5;
                        }
                    }
                }
                C2HB c2hb2 = (C2HB) AbstractC465823e.A00(ixc, this.A0H, arrayList, i4).A00;
                if (c2hb2 != null) {
                    c2hb2.A01();
                    if (A06(c2hb2, this) && (i2 == 5 || i2 == 4)) {
                        A0T.Chm(new KUJ(c2hb2, this), "StateUpdate");
                    }
                    return c2hb2;
                }
            } else if (c2hb != null) {
                return c2hb;
            }
        }
        throw AnonymousClass001.A0P("We should always have a result for sync layout!");
    }

    @Override // p000X.C4BP
    public synchronized AbstractC64162vT A99(AbstractC64162vT abstractC64162vT, String str, boolean z) {
        C24750yX.A0G(abstractC64162vT, 1);
        C20H c20h = this.A0D;
        if (c20h != null) {
            AbstractC64162vT abstractC64162vTA02 = c20h.A02(abstractC64162vT, str, z);
            if (abstractC64162vTA02 != null) {
                abstractC64162vT = abstractC64162vTA02;
            }
        }
        return abstractC64162vT;
    }

    @Override // p000X.C4BP
    public boolean ADg(C2JH c2jh, Object obj, boolean z) {
        C24750yX.A0G(c2jh, 0);
        C20H c20h = this.A0D;
        return c20h != null && c20h.A0E(c2jh, new C61792r9(obj, 5), z);
    }

    @Override // p000X.C4BP
    public boolean ADh(C2JH c2jh, Function1 function1, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, function1, c2jh);
        C20H c20h = this.A0D;
        if (c20h == null || c20h.A0E(c2jh, function1, z) != zA0Q) {
            return false;
        }
        return zA0Q;
    }

    @Override // p000X.C4BP
    public synchronized Object AdD(Object obj, String str, int i, boolean z) {
        C20H c20h;
        AbstractC93754aD.A1K(str, obj);
        c20h = this.A0D;
        return c20h != null ? c20h.A03(obj, str, i, z) : null;
    }

    @Override // p000X.C4BC
    public C20H AfE() {
        return BLf();
    }

    @Override // p000X.C4BP
    public C52052Sj An1(C57162hE c57162hE, int i) {
        C24750yX.A0G(c57162hE, 0);
        C20H c20h = this.A0D;
        if (c20h != null) {
            return c20h.A00(c57162hE, i);
        }
        return null;
    }

    @Override // p000X.C4BP
    public C52052Sj An2(String str) {
        C24750yX.A0G(str, 0);
        C20H c20h = this.A0D;
        if (c20h != null) {
            return c20h.A01(str);
        }
        return null;
    }

    @Override // p000X.InterfaceC89364Et
    public View B19() {
        return this.A0F;
    }

    @Override // p000X.C4BC
    public synchronized C20H BLf() {
        return this.A0D;
    }

    @Override // p000X.C4BP
    public boolean BXe() {
        C20L c20l;
        C20H c20h = this.A0D;
        return (c20h == null || (c20l = c20h.A05) == null || !c20l.A01) ? false : true;
    }

    @Override // p000X.C4BP
    public synchronized void Ck0(Object obj, Object obj2, String str, int i, boolean z) {
        AbstractC93754aD.A1K(str, obj);
        C20H c20h = this.A0D;
        if (c20h != null) {
            c20h.A0C(obj, obj2, str, i, z);
        }
    }

    @Override // p000X.C4BP
    public void CpO(String str, boolean z) {
        throw AnonymousClass001.A0q("This API should not be invoked. Nested Litho Tree updates will\nbe cleared when nested layout state is committed.");
    }

    @Override // p000X.InterfaceC44256Ktd
    public void Cr6(C70193Js c70193Js) {
        int i;
        C2HB c2hb;
        C49502Gb c49502Gb;
        int i2;
        if (this.A0O == 1) {
            synchronized (this) {
                C20H c20h = this.A0D;
                if (c20h != null) {
                    C2y1.A02(c70193Js, c20h);
                }
            }
            if (c70193Js.A04) {
                return;
            }
            if (c70193Js.A02) {
                A05(this, 5);
                A04(this, 5);
                return;
            }
            J6A j6aA00 = A00(null, this, null, 4);
            C2G5 c2g5A02 = A02(j6aA00, this);
            if (c2g5A02 == null) {
                throw AnonymousClass001.A0P("We should always have a result for sync resolve!");
            }
            synchronized (this) {
                i = j6aA00.A00;
                c2hb = this.A0Q;
                c49502Gb = j6aA00.A07;
                if (c49502Gb == null) {
                    c49502Gb = this.A0S;
                }
                i2 = j6aA00.A01;
            }
            if (c49502Gb != null) {
                boolean zEquals = c2g5A02.equals(c2hb != null ? c2hb.A0A : null);
                boolean zEquals2 = c49502Gb.equals(c2hb != null ? new C49502Gb(c2hb.A09.A04) : null);
                if (!zEquals || !zEquals2) {
                    int i3 = this.A00;
                    long j = c49502Gb.A00;
                    IXC ixc = new IXC(i3, false);
                    ixc.A00 = i;
                    ixc.A03 = c2g5A02;
                    ixc.A01 = j;
                    ixc.A02 = c2hb;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ArrayList arrayList = this.A0K;
                    int i4 = 0;
                    if (i2 != 0) {
                        i4 = 1;
                        if (i2 != 1) {
                            i4 = 4;
                            if (i2 != 4) {
                                i4 = 5;
                            }
                        }
                    }
                    C2HB c2hb2 = (C2HB) AbstractC465823e.A00(ixc, this.A0H, arrayList, i4).A00;
                    if (c2hb2 != null) {
                        c2hb2.A01();
                        if (A06(c2hb2, this)) {
                            if (i2 == 5 || i2 == 4) {
                                A0T.Chm(new KUJ(c2hb2, this), "StateUpdate");
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else if (c2hb != null) {
                    return;
                }
            }
            throw AnonymousClass001.A0P("We should always have a result for sync layout!");
        }
    }

    @Override // p000X.C4BP
    public void Cz5(boolean z) {
        C20L c20l;
        C20H c20h = this.A0D;
        if (c20h == null || (c20l = c20h.A05) == null) {
            return;
        }
        c20l.A01 = z;
    }

    @Override // p000X.C4BP
    public void DIA(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        Cr6(new C70193Js(interfaceC76693fn, c2jh, str, z, C24750yX.A0Q(0, c2jh, interfaceC76693fn), false));
    }

    @Override // p000X.C4BP
    public void DIB(InterfaceC76693fn interfaceC76693fn, C2JH c2jh, String str, boolean z) {
        boolean zA0U = C24750yX.A0U(c2jh, interfaceC76693fn);
        Cr6(new C70193Js(interfaceC76693fn, c2jh, str, z, zA0U, zA0U));
    }

    @Override // p000X.C4BP
    public void DJH(C52122Sr c52122Sr, String str, String str2, boolean z) {
        Cr6(new C70193Js(c52122Sr, str, str2, z, C24750yX.A0Q(0, str, c52122Sr), false));
    }

    @Override // p000X.C4BP
    public void DJI(C52122Sr c52122Sr, String str, boolean z) {
        C24750yX.A0G(c52122Sr, 1);
        Cr6(new C70193Js(c52122Sr, str, null, z, false, true));
    }

    @Override // p000X.C4BP
    public void DJJ(C52122Sr c52122Sr, String str, String str2, boolean z) {
        boolean zA0U = C24750yX.A0U(str, c52122Sr);
        Cr6(new C70193Js(c52122Sr, str, str2, z, zA0U, zA0U));
    }
}
