package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fury.context.ReqContext;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes11.dex */
public final class TeX implements UAD, CallerContextable {
    public static final AtomicInteger A0U = AbstractC36437HSs.A16();
    public static final String __redex_internal_original_name = "ConnectionControllerImpl";
    public int A00;
    public Handler A01;
    public Pair A02;
    public C0NH A03;
    public C1AX A04;
    public C57108Sdz A05;
    public TEV A06;
    public OWC A07;
    public C58890TeV A08;
    public TNC A09;
    public C58565TSt A0A;
    public HTL A0B;
    public HTL A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public InterfaceC76673fl A0F;
    public QuickPerformanceLogger A0G;
    public C57675St8 A0H;
    public C30021Lv A0I;
    public Integer A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public String A0N;
    public List A0O;
    public Set A0P;
    public Set A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;

    public static final TeX A00(C45U c45u) {
        Handler handler = (Handler) AbstractC272018e.A09(null, 16396);
        HTL htl = (HTL) AbstractC272018e.A09(null, 425);
        HTL htl2 = (HTL) AbstractC272018e.A09(null, 426);
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 69574);
        C0NH c0nhA0O = C18P.A0O();
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        C271918d c271918d2 = new C271918d((InterfaceC76673fl) null, 163950);
        TEV tev = (TEV) AbstractC272018e.A09(null, 163951);
        C30021Lv c30021Lv = (C30021Lv) C272118f.A01(16566);
        C1AX c1ax = (C1AX) C272118f.A01(16450);
        C57675St8 c57675St8 = (C57675St8) C272118f.A01(163952);
        TeX teX = new TeX();
        teX.A0M = AnonymousClass001.A0S();
        teX.A0K = AnonymousClass001.A0S();
        teX.A0L = AnonymousClass001.A0S();
        teX.A09 = new TNC();
        teX.A02 = null;
        teX.A0R = false;
        teX.A0S = false;
        teX.A0T = false;
        teX.A08 = new C58890TeV();
        teX.A0Q = AnonymousClass001.A0x();
        teX.A0P = Collections.newSetFromMap(new WeakHashMap());
        teX.A0B = htl2;
        teX.A03 = c0nhA0O;
        teX.A0E = c271918d2;
        teX.A0G = quickPerformanceLogger;
        teX.A00 = A0U.incrementAndGet();
        teX.A0C = htl;
        teX.A06 = tev;
        teX.A01 = handler;
        teX.A0D = c271918d;
        teX.A0I = c30021Lv;
        teX.A04 = c1ax;
        teX.A0H = c57675St8;
        teX.A0F = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return teX;
    }

    public static void A01(FbUserSession fbUserSession, TeX teX, TN2 tn2, C4LW c4lw, Integer num, Object obj, int i, int i2) {
        if (teX.A06.A00()) {
            A02(teX, c4lw, AnonymousClass001.A0P("mStatusDelegate is destroyed"));
            return;
        }
        int iHashCode = Arrays.hashCode(new Object[]{Integer.valueOf(teX.A00), tn2});
        QuickPerformanceLogger quickPerformanceLogger = teX.A0G;
        quickPerformanceLogger.markerStart(8716324, iHashCode);
        quickPerformanceLogger.markerTag(8716324, iHashCode, teX.A0N);
        A03(teX, new RunnableC59736TwX(fbUserSession, teX, tn2, c4lw, num, obj, i, iHashCode, i2));
    }

    public static void A02(TeX teX, C4LW c4lw, Throwable th) {
        if (c4lw != null) {
            A04(teX, new RunnableC59683TvU(teX, c4lw, th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A03(TeX teX, Runnable runnable) {
        C30021Lv c30021Lv = teX.A0I;
        C24750yX.A0G(c30021Lv, 1);
        RunnableC59575Tsi runnableC59575Tsi = new RunnableC59575Tsi();
        runnableC59575Tsi.A02 = runnable;
        runnableC59575Tsi.A01 = c30021Lv;
        runnableC59575Tsi.A00 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        RunnableC59575Tsi runnableC59575Tsi2 = runnableC59575Tsi;
        if (C0w1.A00() != C0w0.NONE) {
            C0w2 c0w2 = new C0w2(runnableC59575Tsi);
            ReqContext reqContextA04 = C03H.A04("ConnectionController", 0);
            reqContextA04.close();
            c0w2.A00 = reqContextA04;
            runnableC59575Tsi2 = c0w2;
        }
        C0M4 c0m4 = teX.A0D;
        if (c0m4.get() != null) {
            ((Executor) c0m4.get()).execute(runnableC59575Tsi2);
        }
    }

    public static void A04(TeX teX, Runnable runnable) {
        Runnable runnable2;
        if (C0w1.A00() == C0w0.NONE || (runnable instanceof AbstractRunnableC08330Et)) {
            runnable2 = runnable;
        } else {
            C0w2 c0w2 = new C0w2(runnable);
            ReqContext reqContextA04 = C03H.A04("ConnectionController", 0);
            reqContextA04.close();
            c0w2.A00 = reqContextA04;
            runnable2 = c0w2;
        }
        teX.A01.postAtTime(runnable2, runnable, SystemClock.uptimeMillis());
    }

    @Deprecated
    public void A05() {
        Integer num;
        synchronized (this.A0M) {
            TEV tev = this.A06;
            synchronized (tev) {
                try {
                    tev.A00 = C0RG.A0N;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.A0S && this.A0A != null) {
                C0M4 c0m4 = this.A0E;
                C58533TMd c58533TMd = (C58533TMd) c0m4.get();
                synchronized (c58533TMd) {
                    try {
                        c58533TMd.A03 = true;
                    } finally {
                    }
                }
                ((C58533TMd) c0m4.get()).A03();
                this.A0A.A06.A00.A04(this);
                C58565TSt c58565TSt = this.A0A;
                this.A0A = null;
                A03(this, new RunnableC59652Tui(this, c58565TSt));
            }
            synchronized (this.A0L) {
                try {
                    synchronized (tev) {
                        num = tev.A00;
                    }
                    TNC tnc = new TNC();
                    tnc.A01 = num;
                    tnc.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A09 = tnc;
                } finally {
                }
            }
        }
    }

    @Deprecated
    public void A06(int i, Object obj) {
        A01(ECI.A0F(this.A0F), this, TN2.A05, null, C0RG.A00, obj, i, 3);
    }

    @Deprecated
    public void A07(InterfaceC60145UAn interfaceC60145UAn) {
        synchronized (this.A0K) {
            this.A0P.remove(interfaceC60145UAn);
        }
        if (this.A06.A00()) {
            return;
        }
        synchronized (this.A0L) {
            A04(this, new RunnableC59684TvV(this, interfaceC60145UAn, this.A09));
        }
    }

    public void A08(InterfaceC60145UAn interfaceC60145UAn) {
        synchronized (this.A0K) {
            C58890TeV c58890TeV = this.A08;
            if (interfaceC60145UAn == null) {
                throw new NullPointerException();
            }
            c58890TeV.A00.A04(interfaceC60145UAn);
            this.A0Q.remove(interfaceC60145UAn);
            this.A0P.add(interfaceC60145UAn);
        }
    }

    @Override // p000X.UAD
    @Deprecated
    public void BoK(TN2 tn2, Integer num, boolean z) {
        synchronized (this.A0M) {
            if (!this.A06.A00()) {
                C0M4 c0m4 = this.A0E;
                C57180Si2 c57180Si2A02 = ((C58533TMd) c0m4.get()).A02(tn2, num);
                C58533TMd c58533TMd = (C58533TMd) c0m4.get();
                synchronized (c58533TMd) {
                    C57180Si2 c57180Si2A022 = c58533TMd.A02(tn2, num);
                    if (c57180Si2A022 != null) {
                        c58533TMd.A02.remove(c57180Si2A022);
                    }
                }
                A04(this, new RunnableC59725TwM(this, c57180Si2A02, tn2, num, z));
            }
        }
    }

    @Override // p000X.UAD
    @Deprecated
    public void BzH(SZG szg, SZG szg2, ImmutableList immutableList, int i) {
        TNC tnc;
        Integer num;
        synchronized (this.A0M) {
            TEV tev = this.A06;
            if (tev.A00()) {
                return;
            }
            Object obj = this.A0L;
            synchronized (obj) {
                try {
                    tnc = this.A09;
                } catch (Throwable th) {
                    throw th;
                }
            }
            SZG szg3 = tnc.A00;
            if (szg != szg3) {
                this.A03.DBI("ConnectionController", String.format("previousSnapshot (size: %s) from onDataChanged doesn't match our snapshot (size: %s) with cacheScope: %s", szg == null ? StrictModeDI.empty : String.valueOf(((SAj) szg).A05.size()), szg3 == null ? StrictModeDI.empty : String.valueOf(((SAj) szg3).A05.size()), this.A0N));
            }
            if (!this.A0S) {
                this.A03.DBI("ConnectionController", "onDataChanged called before onStoreInitialized");
            }
            synchronized (tev) {
                try {
                    if (tev.A00 != C0RG.A0N) {
                        tev.A00 = C0RG.A01;
                    }
                } finally {
                }
            }
            synchronized (tev) {
                try {
                    num = tev.A00;
                } finally {
                }
            }
            TNC tnc2 = new TNC();
            tnc2.A01 = num;
            tnc2.A00 = szg2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            synchronized (obj) {
                try {
                    this.A09 = tnc2;
                    A04(this, new RunnableC59726TwN(this, tnc, tnc2, immutableList, i));
                } finally {
                }
            }
            SAj sAj = (SAj) szg2;
            sAj.A04.size();
            sAj.A05.size();
        }
    }

    @Override // p000X.UAD
    @Deprecated
    public void CXB(SZG szg) {
        TNC tnc;
        TN2 tn2A02;
        Integer num;
        Integer num2;
        synchronized (this.A0M) {
            TEV tev = this.A06;
            if (tev.A00()) {
                A05();
            } else {
                synchronized (tev) {
                    try {
                        if (tev.A00 != C0RG.A0N && szg != null) {
                            tev.A00 = C0RG.A01;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (this.A0L) {
                    try {
                        if (szg != null) {
                            synchronized (tev) {
                                num2 = tev.A00;
                            }
                            tnc = new TNC();
                            tnc.A01 = num2;
                            tnc.A00 = szg;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            tnc = this.A09;
                        }
                        this.A09 = tnc;
                    } finally {
                    }
                }
                this.A0S = true;
                FbUserSession fbUserSessionA0F = ECI.A0F(this.A0F);
                Pair pair = this.A02;
                this.A02 = null;
                if (pair != null) {
                    C57180Si2 c57180Si2 = (C57180Si2) pair.first;
                    C4LW c4lw = (C4LW) pair.second;
                    if (tnc.A01() == 0) {
                        tn2A02 = TN2.A05;
                        num = C0RG.A00;
                    } else if (this.A0J == C0RG.A01) {
                        int i = c57180Si2.A01.A00;
                        tn2A02 = i != 0 ? i != 2 ? tnc.A02() : tnc.A03() : TN2.A05;
                        num = c57180Si2.A02;
                    } else {
                        A02(this, c4lw, new CancellationException("Discard queued fetch"));
                    }
                    A01(fbUserSessionA0F, this, tn2A02, c4lw, num, c57180Si2.A03, c57180Si2.A00, 2);
                }
                A04(this, new RunnableC59650Tug(this, tnc));
            }
        }
    }
}
