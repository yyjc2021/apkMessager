package p000X;

import android.os.Looper;
import android.util.SparseIntArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.stall.contframes.ContiguousFramesTracker;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.S0u, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56326S0u implements U83 {
    public static final Thread A0I;
    public long A00;
    public S1I A01;
    public C57170Shs A02;
    public boolean A03;
    public boolean A04;
    public C58443TFz A05;
    public final SparseIntArray A06;
    public final C0Js A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final boolean A0G;
    public final boolean A0H;

    static {
        Thread thread = Looper.getMainLooper().getThread();
        C24750yX.A0C(thread);
        A0I = thread;
    }

    public C56326S0u(int i) {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        this.A07 = awakeTimeSinceBootClock;
        this.A06 = new SparseIntArray();
    }

    public static void A00(C57170Shs c57170Shs) {
        c57170Shs.A03 = new C56327S0v(66, 0, 0L);
        c57170Shs.A02 = new C56327S0v(200, 0, 0L);
        c57170Shs.A01 = new C56327S0v(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 0, 0L);
        c57170Shs.A04 = new TC0();
    }

    public C58443TFz A01() {
        C58443TFz c58443TFz = this.A05;
        if (c58443TFz != null) {
            return c58443TFz;
        }
        C58443TFz c58443TFz2 = (C58443TFz) AbstractC272018e.A05(AnonymousClass001.A1U(this.A0F.get()) ? 164005 : 164006);
        this.A05 = c58443TFz2;
        c58443TFz2.A02 = this;
        return c58443TFz2;
    }

    public C56329S0x A02() {
        TML tml;
        if (!this.A04) {
            throw AnonymousClass001.A0T("accessing before initialized");
        }
        C57170Shs c57170Shs = this.A02;
        if (c57170Shs == null) {
            throw AnonymousClass001.A0O();
        }
        C56327S0v c56327S0v = c57170Shs.A03;
        C56327S0v c56327S0v2 = new C56327S0v(c56327S0v.A02, c56327S0v.A00, c56327S0v.A01);
        C56327S0v c56327S0v3 = c57170Shs.A02;
        C56327S0v c56327S0v4 = new C56327S0v(c56327S0v3.A02, c56327S0v3.A00, c56327S0v3.A01);
        C56327S0v c56327S0v5 = c57170Shs.A01;
        C56329S0x c56329S0x = new C56329S0x(c56327S0v2, c56327S0v4, new C56327S0v(c56327S0v5.A02, c56327S0v5.A00, c56327S0v5.A01), C18N.A0d(c57170Shs.A04.A01), C18N.A0d(c57170Shs.A04.A00), c57170Shs.A00.now());
        if (this.A0G) {
            C1KG c1kg = (C1KG) this.A0E.get();
            if (c1kg.A0W) {
                tml = new TML();
                tml.A0G = c1kg.A0B.A02();
                tml.A07 = c1kg.A05.A02();
                tml.A0F = c1kg.A0A.A02();
                tml.A0M = c1kg.A0H.A02();
                tml.A0K = c1kg.A0F.A02();
                tml.A0L = c1kg.A0G.A02();
                tml.A0H = c1kg.A0C.A02();
                tml.A0D = c1kg.A08.A02();
                tml.A0I = c1kg.A0D.A02();
                tml.A0E = c1kg.A09.A02();
                tml.A0A = c1kg.A06.A02();
                tml.A06 = c1kg.A04.A02();
                tml.A0J = c1kg.A0E.A02();
                tml.A0B = c1kg.A07.A02();
                tml.A02 = c1kg.A0I.A02();
                tml.A04 = c1kg.A0J.A02();
                tml.A05 = c1kg.A0K.A02();
                tml.A00 = c1kg.A0R;
                C0M4 c0m4 = c1kg.A0S;
                tml.A08 = ((ContiguousFramesTracker) c0m4.get()).mContiguousFrameBuckets.A02();
                tml.A09 = ((ContiguousFramesTracker) c0m4.get()).mFirstFrameBuckets.A02();
                tml.A0C = ((ContiguousFramesTracker) c0m4.get()).mFrameBuckets.A02();
                ContiguousFramesTracker contiguousFramesTracker = (ContiguousFramesTracker) c0m4.get();
                TEm tEmA02 = contiguousFramesTracker.mCUTracker.A02();
                tEmA02.A01 += contiguousFramesTracker.mTotalStateDurationWhilePendingMs;
                tml.A03 = tEmA02;
            } else {
                tml = null;
            }
            c56329S0x.A00 = tml;
        }
        return c56329S0x;
    }

    public void A03(int i) {
        SparseIntArray sparseIntArray = this.A06;
        if (sparseIntArray.size() == 0) {
            FbUserSession fbUserSessionA01 = C1BN.A01();
            if (this.A0B) {
                C58353TBf c58353TBf = (C58353TBf) this.A08.get();
                C24750yX.A0G(fbUserSessionA01, 0);
                if (!c58353TBf.A01) {
                    ((C1CI) C273418w.A0D(c58353TBf.A00)).A04(new RunnableC59636TuR(c58353TBf, fbUserSessionA01));
                }
            }
            if (this.A0C) {
                ContiguousFramesTracker contiguousFramesTracker = (ContiguousFramesTracker) this.A0A.get();
                if (!contiguousFramesTracker.mHookSetup) {
                    ECF.A0M(contiguousFramesTracker.mAndroidThreadUtil).A04(new RunnableC59612Ttr(contiguousFramesTracker));
                }
            }
        }
        if (sparseIntArray.size() == 0 && !this.A03) {
            A01().A02();
            this.A03 = true;
        }
        sparseIntArray.put(i, i);
    }

    public void A04(long j) {
        if (C18N.A1X((InterfaceC88924Cq) this.A0D.get(), 72339605887781127L)) {
            this.A0A.get();
        }
        this.A00 = j;
        S1I s1i = new S1I(Looper.getMainLooper());
        s1i.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = s1i;
        C0Js c0Js = this.A07;
        C57170Shs c57170Shs = new C57170Shs();
        c57170Shs.A00 = c0Js;
        A00(c57170Shs);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c57170Shs;
        this.A04 = true;
    }

    @Override // p000X.U83
    public void C6y(int i) {
        TLD tldA01;
        boolean z;
        TLD tldA012;
        boolean z2;
        if (!this.A04) {
            throw AnonymousClass001.A0T("accessing before initialized");
        }
        if (this.A03) {
            C57170Shs c57170Shs = this.A02;
            if (c57170Shs == null) {
                throw AnonymousClass001.A0O();
            }
            c57170Shs.A03.A01(i);
            c57170Shs.A02.A01(i);
            c57170Shs.A01.A01(i);
            TC0 tc0 = c57170Shs.A04;
            long jNow = c57170Shs.A00.now();
            if (i >= 200) {
                List list = tc0.A01;
                if (list.size() < 50) {
                    list.add(Long.valueOf(jNow));
                    tc0.A00.add(Integer.valueOf(i));
                }
            }
        }
        if (this.A03) {
            if (this.A0G && this.A0H) {
                C1KG c1kg = (C1KG) this.A0E.get();
                if (c1kg.A0W) {
                    long jNow2 = ((C0Js) c1kg.A0V.get()).now();
                    c1kg.A0N.set(jNow2);
                    TN0 tn0 = c1kg.A0B;
                    int i2 = 0;
                    while (true) {
                        int[] iArr = tn0.A01;
                        if (i2 >= 5 || i < iArr[i2]) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    tn0.A01(i2, i);
                    boolean zA1O = AnonymousClass001.A1O(C70353Kq.A00(c1kg.A03).A01.length);
                    TSC tsc = c1kg.A0K;
                    if (zA1O) {
                        tsc.A03(false);
                    } else {
                        tsc.A03(true);
                    }
                    if (TSC.A01(tsc).A05) {
                        c1kg.A0H.A01(i2, i);
                    }
                    TSC tsc2 = c1kg.A0J;
                    do {
                        tldA01 = TSC.A01(tsc2);
                        z = tldA01.A05;
                        if (tldA01.A05 == tldA01.A04) {
                            break;
                        }
                    } while (!C1GT.A00(tsc2.A00, tldA01, TSC.A00(tldA01, tsc2, tldA01.A04)));
                    if (z) {
                        c1kg.A0A.A01(i2, i);
                    }
                    TSC tsc3 = c1kg.A0I;
                    do {
                        tldA012 = TSC.A01(tsc3);
                        z2 = tldA012.A05;
                        if (tldA012.A05 == tldA012.A04) {
                            break;
                        }
                    } while (!C1GT.A00(tsc3.A00, tldA012, TSC.A00(tldA012, tsc3, tldA012.A04)));
                    if (z2) {
                        c1kg.A05.A01(i2, i);
                        long j = c1kg.A00;
                        if (j == 0) {
                            c1kg.A00 = jNow2;
                        } else if (jNow2 - j > 2000) {
                            c1kg.A00 = 0L;
                            tsc3.A03(false);
                        }
                    }
                    AtomicLong atomicLong = c1kg.A0M;
                    long j2 = atomicLong.get();
                    if (j2 != 0) {
                        if (jNow2 - j2 < LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                            c1kg.A04.A01(i2, i);
                        } else {
                            atomicLong.set(0L);
                        }
                    }
                }
            }
            if (this.A0C) {
                ((ContiguousFramesTracker) this.A0A.get()).onFrameDuration(C1BN.A01(), i);
            }
        }
    }

    public C56326S0u() {
        this(0);
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A0D = C273518x.A00(131089);
        this.A0E = C271818c.A00(16559);
        this.A08 = C271818c.A00(164002);
        this.A0A = C271818c.A00(164001);
        this.A09 = C271818c.A00(65725);
        this.A0F = new C056602h(new L70(21));
        C0M4 c0m4 = c273418wA00.A00;
        A04(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).AxI(36592322498790149L));
        this.A0G = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac5(36310847522473545L, false);
        this.A0H = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac5(36310847523259981L, false);
        this.A0B = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac5(36310847522408008L, false);
        this.A0C = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m4.get())).Ac5(36310847522997835L, false);
    }
}
