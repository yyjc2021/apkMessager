package p000X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.TvT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59682TvT implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C57271Sk4 A01;
    public final /* synthetic */ TeX A02;

    public RunnableC59682TvT(FbUserSession fbUserSession, C57271Sk4 c57271Sk4, TeX teX) {
        this.A02 = teX;
        this.A01 = c57271Sk4;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        TsH tsH;
        C56346S2b c56346S2bA03;
        TeX teX = this.A02;
        synchronized (teX.A0M) {
            C57271Sk4 c57271Sk4 = this.A01;
            teX.A07 = c57271Sk4.A03;
            teX.A0J = c57271Sk4.A05;
            teX.A0O = c57271Sk4.A07;
            HTL htl = teX.A0B;
            Context context = (Context) AbstractC272018e.A09(teX.A0F, 66026);
            String str = c57271Sk4.A06;
            long j = c57271Sk4.A00;
            AbstractC272018e.A0F(htl);
            try {
                C58565TSt c58565TSt = new C58565TSt();
                c58565TSt.A0H = new AtomicInteger(1);
                c58565TSt.A06 = new C58891TeW();
                c58565TSt.A0I = new C59911Tzk(c58565TSt);
                c58565TSt.A0F = new ConcurrentLinkedQueue();
                c58565TSt.A0J = false;
                c58565TSt.A0M = false;
                c58565TSt.A0L = false;
                c58565TSt.A01 = context;
                C1CI c1ci = (C1CI) C272118f.A01(16424);
                Handler handler = (Handler) AbstractC272018e.A05(16418);
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
                C0NH c0nhA0D = C18O.A0D();
                AbstractC272018e.A05(147627);
                C95214d3 c95214d3 = (C95214d3) AbstractC272018e.A07(context, 49521);
                ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
                c58565TSt.A0E = str;
                c58565TSt.A0D = str;
                c58565TSt.A00 = j;
                c58565TSt.A04 = c1ci;
                C58829TdN c58829TdN = (C58829TdN) C272118f.A01(163946);
                c58565TSt.A08 = c58829TdN;
                TAK tak = new TAK(c58565TSt);
                synchronized (c58829TdN) {
                    TAO tao = c58829TdN.A00;
                    synchronized (tao) {
                        HashMap map = tao.A00;
                        if (!map.containsKey(str)) {
                            map.put(str, Collections.newSetFromMap(new WeakHashMap()));
                        }
                        Set set = (Set) map.get(str);
                        Preconditions.checkNotNull(set);
                        set.add(tak);
                    }
                    tsH = new TsH(tak, c58829TdN, str);
                }
                c58565TSt.A07 = tsH;
                c58565TSt.A0C = quickPerformanceLogger;
                c58565TSt.A05 = interfaceC17960lN;
                c58565TSt.A03 = c0nhA0D;
                c58565TSt.A0B = new C58361TBn((C28051Cd) AbstractC58291T8c.A00.A06(str));
                c58565TSt.A02 = handler;
                c58565TSt.A0A = c95214d3;
                c58565TSt.A0G = executorService;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                teX.A0A = c58565TSt;
                String str2 = c58565TSt.A0D;
                teX.A0N = str2;
                HTL htl2 = teX.A0C;
                OWC owc = teX.A07;
                AbstractC272018e.A0F(htl2);
                C57108Sdz c57108Sdz = new C57108Sdz();
                c57108Sdz.A00 = owc;
                Preconditions.checkNotNull(str2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                teX.A05 = c57108Sdz;
                teX.A0A.A06.A00.A03(teX);
                C58565TSt c58565TSt2 = teX.A0A;
                FbUserSession fbUserSession = this.A00;
                ReentrantLock reentrantLock = c58565TSt2.A0I;
                reentrantLock.lock();
                try {
                    if ((!c58565TSt2.A0M || c58565TSt2.A09 == null) && !c58565TSt2.A0L) {
                        c58565TSt2.A0H.getAndIncrement();
                        if (c58565TSt2.A09 == null) {
                            String str3 = c58565TSt2.A0D;
                            Preconditions.checkState(!TextUtils.isEmpty(str3));
                            c58565TSt2.A09 = ((C58360TBm) C1C7.A04(fbUserSession, 163947)).A01.A02(str3);
                        }
                        Preconditions.checkState(AnonymousClass001.A1T(c58565TSt2.A0K));
                        C1C7.A04(fbUserSession, 132588);
                        C58361TBn c58361TBn = c58565TSt2.A0B;
                        if (c58361TBn.A00.Ac7(c58361TBn.A01, false)) {
                            c58565TSt2.A03.DBI("ConnectionController", AbstractC10760Rg.A0Z("FlatBuffer corruption detected for session: ", c58565TSt2.A0E));
                            C58829TdN c58829TdN2 = c58565TSt2.A08;
                            synchronized (c58829TdN2) {
                                try {
                                    c58829TdN2.A0H(c58565TSt2.A0D);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            C18N.A1I(c58361TBn.A00.edit(), c58361TBn.A01, false);
                        } else {
                            C58829TdN c58829TdN3 = c58565TSt2.A08;
                            synchronized (c58829TdN3) {
                                try {
                                    c56346S2bA03 = C58829TdN.A03(c58829TdN3, c58565TSt2.A09);
                                    c58565TSt2.A0J = true;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (c56346S2bA03 != null) {
                                SAj sAjA00 = C58565TSt.A00(c58565TSt2, c56346S2bA03);
                                long j2 = c58565TSt2.A00;
                                if (j2 != -1 && (j2 == 0 || sAjA00.A01 + (j2 * 1000) < c58565TSt2.A05.now())) {
                                    c58565TSt2.A0N = true;
                                } else if (sAjA00.A05.size() != 0) {
                                    C58565TSt.A03(c58565TSt2, sAjA00);
                                }
                            }
                        }
                        c58565TSt2.A02.post(new RunnableC59685TvW(fbUserSession, c58565TSt2, c58565TSt2.A0K));
                        c58565TSt2.A0M = true;
                    }
                    reentrantLock.unlock();
                } catch (Throwable th3) {
                    reentrantLock.unlock();
                    throw th3;
                }
            } catch (Throwable th4) {
                AbstractC272018e.A0D();
                throw th4;
            }
        }
    }
}
