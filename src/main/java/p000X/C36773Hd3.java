package p000X;

import android.content.Context;
import android.os.Looper;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Hd3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36773Hd3 implements InterfaceC44333Kut {
    public static final AtomicInteger A0Q = AbstractC36437HSs.A16();
    public long A00;
    public C36667HbG A01;
    public InterfaceC44130Kra A02;
    public C2IB A03;
    public C36784HdE A04;
    public Object A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public InterfaceC89304El A0C;
    public C36778Hd8 A0D;
    public C38988Idm A0E;
    public boolean A0F;
    public final int A0G;
    public final long A0H;
    public final Context A0I;
    public final HandlerC36787HdH A0J;
    public final Object A0K;
    public final Object A0L;
    public final List A0M;
    public final J0P[] A0N;
    public final InterfaceC44129KrZ A0O;
    public final Executor A0P;

    public C36773Hd3(Context context, InterfaceC44129KrZ interfaceC44129KrZ, Object obj, Executor executor, J0P[] j0pArr) {
        C24750yX.A0G(context, 1);
        this.A0I = context;
        this.A0K = obj;
        this.A0N = j0pArr;
        this.A0P = executor;
        Looper mainLooper = Looper.getMainLooper();
        C24750yX.A0C(mainLooper);
        this.A0J = new HandlerC36787HdH(mainLooper, this);
        A0Q.incrementAndGet();
        this.A08 = -1;
        this.A09 = -1;
        this.A0M = AnonymousClass001.A0t();
        this.A0G = AbstractC36525HXc.A00(context);
        this.A0H = System.nanoTime();
        this.A07 = -1;
        this.A06 = -1;
        this.A00 = AbstractC49512Gc.A04(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE);
        this.A0L = AnonymousClass001.A0S();
        this.A0O = interfaceC44129KrZ;
    }

    public static final void A00(InterfaceC44130Kra interfaceC44130Kra, C36773Hd3 c36773Hd3, boolean z) {
        C03G c03gA0x = AbstractC22352AkD.A0x();
        synchronized (c36773Hd3) {
            if (interfaceC44130Kra != null) {
                c36773Hd3.A02 = interfaceC44130Kra;
            } else if (c36773Hd3.A0M.isEmpty()) {
                return;
            }
            InterfaceC44130Kra interfaceC44130Kra2 = c36773Hd3.A02;
            if (interfaceC44130Kra2 == null) {
                throw C18N.A0j();
            }
            InterfaceC89304El interfaceC89304El = c36773Hd3.A0C;
            Object obj = c36773Hd3.A05;
            List list = c36773Hd3.A0M;
            List listA0v = list.isEmpty() ? C17700kr.A00 : AnonymousClass001.A0v(list);
            int i = c36773Hd3.A0B;
            c36773Hd3.A0B = i + 1;
            C38988Idm c38988Idm = new C38988Idm(interfaceC89304El, interfaceC44130Kra2, c36773Hd3, obj, listA0v, i, C09670Ly.A00(((System.nanoTime() - c36773Hd3.A0H) * 1.0d) / c36773Hd3.A0G));
            c03gA0x.element = c38988Idm;
            c36773Hd3.A0E = c38988Idm;
            if (z) {
                c36773Hd3.A0P.execute(new RunnableC36775Hd5(c36773Hd3, c03gA0x));
                return;
            }
            C38988Idm c38988Idm2 = (C38988Idm) c03gA0x.element;
            if (A03(c36773Hd3, c38988Idm2, (C36652Hb1) c38988Idm2.A00())) {
                A02(c36773Hd3, null);
            }
        }
    }

    public static final void A01(C36773Hd3 c36773Hd3) {
        synchronized (c36773Hd3) {
            InterfaceC44129KrZ interfaceC44129KrZ = c36773Hd3.A0O;
            C36667HbG c36667HbG = c36773Hd3.A01;
            Object obj = c36667HbG != null ? c36667HbG.A02 : null;
            int i = c36773Hd3.A06;
            C36786HdG c36786HdG = (C36786HdG) interfaceC44129KrZ;
            C36648Hax c36648Hax = (C36648Hax) obj;
            c36786HdG.A00 = c36648Hax;
            HYP hyp = c36786HdG.A01;
            c36648Hax.getClass();
            hyp.A0D(c36648Hax.A01, i);
            C2IB c2ib = c36773Hd3.A03;
            C36667HbG c36667HbG2 = c36773Hd3.A01;
            if (C24750yX.areEqual(c2ib, c36667HbG2 != null ? c36667HbG2.A01 : null)) {
                return;
            }
            C36667HbG c36667HbG3 = c36773Hd3.A01;
            c36773Hd3.A03 = c36667HbG3 != null ? c36667HbG3.A01 : null;
            C36784HdE c36784HdE = c36773Hd3.A04;
            if (c36784HdE != null) {
                C2IB c2ib2 = c36773Hd3.A03;
                if (C24750yX.areEqual(c36784HdE.A01, c2ib2)) {
                    return;
                }
                if (c2ib2 == null) {
                    (c36784HdE instanceof C36785HdF ? ((C36785HdF) c36784HdE).A00 : c36784HdE.A04).A0G();
                }
                c36784HdE.A01 = c2ib2;
                c36784HdE.A03.requestLayout();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028 A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x000b, B:10:0x000f, B:12:0x0017, B:14:0x0021, B:16:0x0025, B:21:0x004f, B:24:0x005f, B:26:0x0065, B:28:0x006d, B:30:0x0076, B:32:0x007f, B:47:0x00ae, B:49:0x00b9, B:17:0x0028, B:48:0x00b3), top: B:53:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C36773Hd3 c36773Hd3, int[] iArr) {
        boolean z;
        int i;
        synchronized (c36773Hd3) {
            if (c36773Hd3.A0F) {
                InterfaceC89304El interfaceC89304El = c36773Hd3.A0C;
                if (interfaceC89304El == null) {
                    throw AnonymousClass001.A0L("Tried executing the layout step before resolving a tree");
                }
                C36778Hd8 c36778Hd8 = c36773Hd3.A0D;
                if (c36778Hd8 == null || !C24750yX.areEqual(c36778Hd8.A02, interfaceC89304El)) {
                    int i2 = c36773Hd3.A0A;
                    c36773Hd3.A0A = i2 + 1;
                    c36773Hd3.A0D = new C36778Hd8(interfaceC89304El, new C36703Hbq("LayoutFuture", new HGJ(i2, 1, interfaceC89304El, c36773Hd3)), i2, c36773Hd3.A00);
                } else {
                    long j = c36773Hd3.A00;
                    long j2 = c36778Hd8.A01;
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    if (j2 != j) {
                    }
                }
                C36778Hd8 c36778Hd82 = c36773Hd3.A0D;
                if (c36778Hd82 == null) {
                    throw C18N.A0j();
                }
                int i3 = c36773Hd3.A09;
                C36667HbG c36667HbG = (C36667HbG) c36778Hd82.A03.A00();
                synchronized (c36773Hd3) {
                    long j3 = c36773Hd3.A00;
                    long j4 = c36778Hd82.A01;
                    C49502Gb c49502Gb2 = C49502Gb.$redex_init_class;
                    if (!AnonymousClass001.A1O((j4 > j3 ? 1 : (j4 == j3 ? 0 : -1))) || (i = c36778Hd82.A00) <= c36773Hd3.A07 || C24750yX.areEqual(c36773Hd3.A01, c36667HbG)) {
                        z = false;
                    } else {
                        c36773Hd3.A07 = i;
                        c36773Hd3.A06 = i3;
                        c36773Hd3.A01 = c36667HbG;
                        z = true;
                    }
                    if (C24750yX.areEqual(c36773Hd3.A0D, c36778Hd82)) {
                        c36773Hd3.A0D = null;
                    }
                }
                if (iArr != null) {
                    C2IB c2ib = c36667HbG.A01;
                    iArr[0] = c2ib.A01();
                    iArr[1] = c2ib.A00();
                }
                if (z) {
                    if (C2IO.A03()) {
                        A01(c36773Hd3);
                        return;
                    }
                    HandlerC36787HdH handlerC36787HdH = c36773Hd3.A0J;
                    if (handlerC36787HdH.hasMessages(99)) {
                        return;
                    }
                    handlerC36787HdH.sendEmptyMessage(99);
                }
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.Hd3) */
    public static final synchronized boolean A03(C36773Hd3 c36773Hd3, C38988Idm c38988Idm, C36652Hb1 c36652Hb1) {
        boolean z;
        synchronized (c36773Hd3) {
            int i = c38988Idm.A01;
            if (i > c36773Hd3.A08) {
                c36773Hd3.A08 = i;
                c36773Hd3.A0C = c36652Hb1.A00;
                c36773Hd3.A09 = c38988Idm.A00;
                c36773Hd3.A05 = c36652Hb1.A01;
                List list = c36652Hb1.A02;
                if (list != null && !list.isEmpty()) {
                    C07260Aa.A00(c36773Hd3.A0M).removeAll(list);
                }
                z = true;
            } else {
                z = false;
            }
            if (C24750yX.areEqual(c36773Hd3.A0E, c38988Idm)) {
                c36773Hd3.A0E = null;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[Catch: all -> 0x0093, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000f, B:9:0x0014, B:14:0x0030, B:15:0x003d, B:17:0x0041, B:19:0x0057, B:21:0x005c, B:22:0x006b, B:25:0x0071, B:28:0x0077, B:31:0x007c, B:12:0x0029), top: B:41:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[Catch: all -> 0x0093, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000f, B:9:0x0014, B:14:0x0030, B:15:0x003d, B:17:0x0041, B:19:0x0057, B:21:0x005c, B:22:0x006b, B:25:0x0071, B:28:0x0077, B:31:0x007c, B:12:0x0029), top: B:41:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(long j, int[] iArr) {
        C38988Idm c38988Idm;
        synchronized (this) {
            if (this.A0F) {
                long j2 = this.A00;
                C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                if (j2 != j) {
                    this.A0F = true;
                    this.A00 = j;
                }
            }
            C2IB c2ib = this.A03;
            if (c2ib == null || !AbstractC49512Gc.A05(j, c2ib.A01, C2HJ.A00(c2ib.A01(), c2ib.A00()))) {
                C36667HbG c36667HbG = this.A01;
                if (c36667HbG != null) {
                    C2IB c2ib2 = c36667HbG.A01;
                    if (AbstractC49512Gc.A05(j, c2ib2.A01, C2HJ.A00(c2ib2.A01(), c2ib2.A00()))) {
                        A01(this);
                        if (iArr != null) {
                            C2IB c2ib3 = c36667HbG.A01;
                            iArr[0] = c2ib3.A01();
                            iArr[1] = c2ib3.A00();
                        }
                    } else {
                        if (this.A02 != null) {
                            if (this.A0C != null) {
                                c38988Idm = null;
                            } else {
                                c38988Idm = this.A0E;
                                c38988Idm.getClass();
                            }
                            if (c38988Idm != null) {
                                A03(this, c38988Idm, (C36652Hb1) c38988Idm.A00());
                            }
                            A02(this, iArr);
                            return;
                        }
                        if (iArr != null) {
                            iArr[0] = 0;
                            iArr[1] = 0;
                        }
                    }
                }
            } else if (iArr != null) {
                iArr[0] = c2ib.A01();
                iArr[1] = c2ib.A00();
            }
        }
    }

    @Override // p000X.InterfaceC44333Kut
    public void ARg(InterfaceC44131Krb interfaceC44131Krb) {
        InterfaceC44130Kra interfaceC44130Kra;
        synchronized (this) {
            this.A0M.add(interfaceC44131Krb);
            interfaceC44130Kra = this.A02;
        }
        if (interfaceC44130Kra != null) {
            HandlerC36787HdH handlerC36787HdH = this.A0J;
            Object obj = this.A0L;
            handlerC36787HdH.removeCallbacksAndMessages(obj);
            handlerC36787HdH.postAtTime(new RunnableC42957KSj(this), obj, 0L);
        }
    }
}
