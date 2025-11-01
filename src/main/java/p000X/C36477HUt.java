package p000X;

import android.content.Context;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.HUt */
/* loaded from: classes8.dex */
public final class C36477HUt implements U83 {
    public int A00;
    public int A01;
    public long A02;
    public Context A03;
    public K5D A04;
    public C41698Jm0 A05;
    public C41635Jkq A06;
    public JTE A07;
    public HUX A08;
    public HUX A09;
    public HUY A0A;
    public C40893JWw A0B;
    public C40893JWw A0C;
    public C40379JBw A0D;
    public C36474HUq A0E;
    public C58443TFz A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public JM6 A0L;
    public WeakReference A0M;
    public Map A0N;
    public Map A0O;
    public Map A0P;
    public Map A0Q;
    public Map A0R;
    public ExecutorService A0S;
    public Future A0T;
    public boolean A0U;

    public static double A00(int i) {
        if (i >= 4) {
            return Math.round((i * 100.0d) / 4.0d) / 100.0d;
        }
        return 0.0d;
    }

    public static void A01(C40893JWw c40893JWw, int i, int i2) {
        c40893JWw.A02.A00 += i;
        c40893JWw.A00.A00 += i >= 4 ? i : 0;
        c40893JWw.A01.A00 += i;
        c40893JWw.A05.A00 += i >= 2 ? i : 0;
        int i3 = i + 1;
        c40893JWw.A03.A00 += i3;
        c40893JWw.A04.A00 += i3 * i2;
    }

    public static void A02(JII jii, Map map, int i) {
        JKX jkx = (JKX) map.get(jii);
        if (jkx == null) {
            jkx = new JKX();
            map.put(jii, jkx);
        }
        jkx.A00 += i;
    }

    public void A03() {
        Future<?> futureSubmit;
        JPR jpr = (JPR) this.A0H.get();
        synchronized (jpr) {
            HashSet hashSet = jpr.A01;
            if (hashSet.remove(Integer.valueOf(System.identityHashCode(this))) && hashSet.isEmpty()) {
                C273418w.A0C(jpr.A00).markerEnd(44826625, (short) 2);
            }
        }
        K5D k5d = this.A04;
        if (k5d.A07) {
            k5d.A07 = false;
        }
        if (this.A0U) {
            Future future = this.A0T;
            if (future == null || future.isDone()) {
                this.A02 = C18P.A0E(this.A0I);
            }
            C41635Jkq c41635Jkq = this.A06;
            if (c41635Jkq.A07) {
                J5V j5v = c41635Jkq.A01;
                c41635Jkq.A01 = null;
                if (j5v != null) {
                    C18N.A1C(c41635Jkq.A03, j5v, 1);
                }
            }
            Future future2 = this.A0T;
            if ((future2 == null || future2.isDone()) && (!(!this.A06.A07) || this.A0B.A04.A00 != 0 || this.A0C.A04.A00 != 0)) {
                Runnable runnable = this.A0A;
                ExecutorService executorService = this.A0S;
                if (c41635Jkq.A07) {
                    InterfaceC873944w c47w = c41635Jkq.A00;
                    if (c47w == null) {
                        c47w = new C47W(c41635Jkq.A03);
                        c41635Jkq.A00 = c47w;
                    }
                    futureSubmit = c47w.submit(runnable);
                } else {
                    futureSubmit = executorService.submit(runnable);
                }
                this.A0T = futureSubmit;
            }
            this.A0F.A01();
            this.A0U = false;
            this.A05.A01 = false;
        }
    }

    public void A04() {
        AbstractC93744aC.A17(this.A03);
        JPR jpr = (JPR) this.A0H.get();
        synchronized (jpr) {
            HashSet hashSet = jpr.A01;
            if (hashSet.add(Integer.valueOf(System.identityHashCode(this))) && hashSet.size() == 1) {
                C273418w.A0C(jpr.A00).markerStart(44826625);
            }
        }
        K5D k5d = this.A04;
        if (!k5d.A07) {
            k5d.A07 = true;
        }
        if (this.A0U) {
            return;
        }
        Future future = this.A0T;
        if (future == null || future.isDone()) {
            ((C0Js) this.A0I.get()).now();
            this.A09.A01();
            this.A08.A01();
            this.A05.A01 = true;
            this.A0U = true;
            this.A0F.A02();
            this.A0M = AbstractC93734aB.A1C(AnonymousClass001.A0S());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00ac  */
    @Override // p000X.U83
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C6y(int i) {
        int i2;
        C02M.A05("FrameRateLogger.onFrameRendered", 1207867516);
        try {
            if (this.A0U) {
                if (this.A0M.get() == null) {
                    C41698Jm0 c41698Jm0 = this.A05;
                    JII jii = JII.A00;
                    if (jii == null) {
                        jii = new JII();
                        JII.A00 = jii;
                    }
                    synchronized (c41698Jm0.A05) {
                        try {
                            if (c41698Jm0.A01) {
                                Set set = c41698Jm0.A08;
                                if (!set.contains(jii)) {
                                    set.add(jii);
                                    int iA00 = C41698Jm0.A00(c41698Jm0, jii);
                                    synchronized (c41698Jm0.A04) {
                                        SparseIntArray sparseIntArray = c41698Jm0.A02;
                                        int i3 = sparseIntArray.get(iA00);
                                        sparseIntArray.put(iA00, i3 + 1);
                                        if (i3 == 0) {
                                            c41698Jm0.A00 = (1 << iA00) | c41698Jm0.A00;
                                        }
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                    this.A0M = AbstractC93734aB.A1C(AnonymousClass001.A0S());
                }
                C41698Jm0 c41698Jm02 = this.A05;
                long j = c41698Jm02.A00;
                C41635Jkq c41635Jkq = this.A06;
                int iMax = Math.max(1, i);
                if (c41635Jkq.A07) {
                    J5V j5v = c41635Jkq.A01;
                    if (j5v == null) {
                        if (c41635Jkq.A02 != null) {
                            synchronized (c41635Jkq.A05) {
                                try {
                                    j5v = c41635Jkq.A02;
                                    if (j5v != null) {
                                        c41635Jkq.A02 = j5v.A02;
                                        j5v.A02 = null;
                                    } else {
                                        boolean z = c41635Jkq.A06;
                                        j5v = new J5V();
                                        j5v.A03 = new int[100];
                                        j5v.A04 = !z ? new long[100] : null;
                                        j5v.A00 = 0;
                                        j5v.A02 = null;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            c41635Jkq.A01 = j5v;
                        } else {
                            boolean z2 = c41635Jkq.A06;
                            j5v = new J5V();
                            j5v.A03 = new int[100];
                            j5v.A04 = !z2 ? new long[100] : null;
                            j5v.A00 = 0;
                            j5v.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c41635Jkq.A01 = j5v;
                        }
                    }
                    int i4 = j5v.A00;
                    int i5 = i4 + 1;
                    j5v.A00 = i5;
                    j5v.A03[i4] = iMax;
                    long[] jArr = j5v.A04;
                    if (jArr != null) {
                        jArr[i4] = j;
                    }
                    if (100 <= i5) {
                        c41635Jkq.A01 = null;
                        C18N.A1C(c41635Jkq.A03, j5v, 1);
                    }
                } else {
                    if (!c41635Jkq.A06) {
                        j = 0;
                    }
                    C41635Jkq.A00(c41635Jkq, iMax, j);
                }
                c41698Jm02.A01();
                i2 = -49059929;
            } else {
                this.A05.A01();
                i2 = 1230303534;
            }
            C02M.A00(i2);
        } catch (Throwable th2) {
            this.A05.A01();
            C02M.A00(123430934);
            throw th2;
        }
    }
}
