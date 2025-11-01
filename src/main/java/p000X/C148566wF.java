package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.Execution;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148566wF implements InterfaceC164337lz {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C0M4 A06;
    public final ThreadKey A07;
    public final C4A5 A08;
    public final Iterable A09;
    public final AtomicInteger A0A;
    public final AtomicInteger A0B;

    public C148566wF(Context context, FbUserSession fbUserSession, C0M4 c0m4, ThreadKey threadKey, Iterable iterable) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(iterable, 5);
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A07 = threadKey;
        this.A06 = c0m4;
        this.A09 = iterable;
        this.A01 = C273318u.A00(16442);
        this.A03 = C273318u.A00(16430);
        this.A00 = C273318u.A00(16446);
        this.A02 = C273318u.A00(68505);
        this.A0A = new AtomicInteger();
        this.A0B = new AtomicInteger();
        this.A08 = C1CO.A03();
    }

    public static final void A00(FbUserSession fbUserSession, C51R c51r, C148566wF c148566wF, InterfaceC164647mX interfaceC164647mX, String str, int i, boolean z) {
        int i2;
        AtomicInteger atomicInteger = c148566wF.A0B;
        atomicInteger.incrementAndGet();
        FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = i != 0 ? C142186kx.A00(fbUserSession, Integer.valueOf(i)) : null;
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        boolean z2 = true;
        if (qPLInstance != null) {
            qPLInstance.markerAnnotate(936451789, i, "restart_component_attribution", fBFOAMessagingSendToSentLoggerA00 == null);
        }
        if (fBFOAMessagingSendToSentLoggerA00 != null) {
            if (qPLInstance != null) {
                qPLInstance.markerPoint(936451789, i, "restart_component_attribution_start");
            }
            fBFOAMessagingSendToSentLoggerA00.restartComponentAttribution();
            if (qPLInstance != null) {
                qPLInstance.markerPoint(936451789, i, "restart_component_attribution_end");
            }
        }
        HashMap map = new HashMap();
        Iterator it = c148566wF.A09.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            InterfaceC164347m0 interfaceC164347m0 = (InterfaceC164347m0) it.next();
            boolean zBVN = interfaceC164347m0.BVN(interfaceC164647mX);
            map.put(interfaceC164347m0, Boolean.valueOf(zBVN));
            if (zBVN) {
                if (i != 0) {
                    String strAzg = interfaceC164347m0.Azg();
                    C24750yX.A0G(strAzg, 2);
                    C02M.A05("FBNTextS2STracingHelper.maybeLogMessageSendBinder", -400927182);
                    try {
                        Integer numValueOf = Integer.valueOf(i);
                        FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA002 = C142186kx.A00(fbUserSession, numValueOf);
                        if (fBFOAMessagingSendToSentLoggerA002 != null) {
                            fBFOAMessagingSendToSentLoggerA002.onLogMessageSendBinder(strAzg);
                        }
                        C02M.A00(1063956835);
                        C4GJ c4gj = (C4GJ) c148566wF.A06.get();
                        String strA04 = c4gj != null ? c4gj.A04() : null;
                        C02M.A05("FBNTextS2STracingHelper.maybeLogMailboxPhase", -447334956);
                        if (strA04 != null) {
                            try {
                                FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA003 = C142186kx.A00(fbUserSession, numValueOf);
                                if (fBFOAMessagingSendToSentLoggerA003 != null) {
                                    fBFOAMessagingSendToSentLoggerA003.onLogMailboxPhase(strA04);
                                }
                            } catch (Throwable th) {
                                th = th;
                                i2 = -1009171703;
                                C02M.A00(i2);
                                throw th;
                            }
                        }
                        C02M.A00(-561027185);
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = -479771452;
                    }
                }
                ThreadKey threadKey = c148566wF.A07;
                c148566wF.A02.A00.get();
                interfaceC164347m0.CvH(fbUserSession, threadKey, c51r, interfaceC164647mX, str, AnonymousClass819.A00(c148566wF.A04, fbUserSession), z);
            }
        }
        if (fBFOAMessagingSendToSentLoggerA00 != null) {
            if (!z2 && i != 0) {
                Iterator itA10 = AnonymousClass001.A10(map);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    entryA13.getKey();
                    entryA13.getValue();
                }
            }
            fBFOAMessagingSendToSentLoggerA00.stopComponentAttribution();
        }
        atomicInteger.decrementAndGet();
        c148566wF.A0A.decrementAndGet();
    }

    private final void A01(final FbUserSession fbUserSession, final C51R c51r, final InterfaceC164647mX interfaceC164647mX, final String str, final boolean z) {
        final int iHashCode;
        Executor executorA0E;
        C273418w c273418w;
        FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00;
        String str2 = ((AbstractC187088rA) interfaceC164647mX).A0A;
        if (str2 != null) {
            iHashCode = str2.hashCode();
            if (iHashCode != 0 && (fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, Integer.valueOf(iHashCode))) != null) {
                String strA0B = AbstractC10760Rg.A0B(this.A0A.get(), this.A0B.get(), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                C24750yX.A0C(strA0B);
                fBFOAMessagingSendToSentLoggerA00.onLogActiveSendsInfo(strA0B);
                if (fbUserSession != this.A05) {
                    fBFOAMessagingSendToSentLoggerA00.onLogUserSessionMismatch();
                }
            }
        } else {
            iHashCode = 0;
        }
        this.A0A.incrementAndGet();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A08;
        if (mobileConfigUnsafeContext.Ac4(72342788456457358L)) {
            A02(fbUserSession, "shared_handler_thread", iHashCode);
            ((C3JL) C1C7.A05(fbUserSession, 69456)).A00().post(new AVZ(fbUserSession, c51r, this, interfaceC164647mX, str, iHashCode, z));
            return;
        }
        if (mobileConfigUnsafeContext.Ac4(72342788456391821L)) {
            A02(fbUserSession, "msys_execution", iHashCode);
            final int i = iHashCode;
            Execution.executeOnMainContext(new AbstractRunnableC50869Og6() { // from class: X.9TQ
                public static final String __redex_internal_original_name = "MailboxSendBinder$sendMessageAsync$2";

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("MailboxSendBinder");
                }

                @Override // java.lang.Runnable
                public void run() {
                    C148566wF c148566wF = this;
                    int i2 = i;
                    FbUserSession fbUserSession2 = fbUserSession;
                    InterfaceC164647mX interfaceC164647mX2 = interfaceC164647mX;
                    boolean z2 = z;
                    C148566wF.A00(fbUserSession2, c51r, c148566wF, interfaceC164647mX2, str, i2, z2);
                }
            }, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, 0L, false);
            return;
        }
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(72342788456326284L);
        if (mobileConfigUnsafeContext.Ac4(72342792751490192L)) {
            c273418w = this.A00;
        } else {
            if (!zAc4) {
                executorA0E = C273418w.A0E(this.A01);
                A02(fbUserSession, str, iHashCode);
                executorA0E.execute(new Runnable() { // from class: X.81E
                    public static final String __redex_internal_original_name = "MailboxSendBinder$sendMessageAsync$3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C148566wF c148566wF = this;
                        int i2 = iHashCode;
                        FbUserSession fbUserSession2 = fbUserSession;
                        InterfaceC164647mX interfaceC164647mX2 = interfaceC164647mX;
                        boolean z2 = z;
                        C148566wF.A00(fbUserSession2, c51r, c148566wF, interfaceC164647mX2, str, i2, z2);
                    }
                });
            }
            c273418w = this.A03;
        }
        executorA0E = (Executor) c273418w.A00.get();
        String str3 = zAc4 ? "urgent_executor" : "normal_executor";
        A02(fbUserSession, str3, iHashCode);
        executorA0E.execute(new Runnable() { // from class: X.81E
            public static final String __redex_internal_original_name = "MailboxSendBinder$sendMessageAsync$3";

            @Override // java.lang.Runnable
            public final void run() {
                C148566wF c148566wF = this;
                int i2 = iHashCode;
                FbUserSession fbUserSession2 = fbUserSession;
                InterfaceC164647mX interfaceC164647mX2 = interfaceC164647mX;
                boolean z2 = z;
                C148566wF.A00(fbUserSession2, c51r, c148566wF, interfaceC164647mX2, str, i2, z2);
            }
        });
    }

    public static final void A02(FbUserSession fbUserSession, String str, int i) {
        C02M.A05("FBNTextS2STracingHelper.maybeLogMailboxSendBinderExecutor", -379217345);
        try {
            FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, Integer.valueOf(i));
            if (fBFOAMessagingSendToSentLoggerA00 != null) {
                fBFOAMessagingSendToSentLoggerA00.onLogMailboxSendBinderExecutor(str);
            }
            C02M.A00(-2018413347);
        } catch (Throwable th) {
            C02M.A00(-940050064);
            throw th;
        }
    }

    @Override // p000X.InterfaceC164337lz
    public String Azh() {
        return "MailboxSendBinder";
    }

    @Override // p000X.InterfaceC164337lz
    public void Csk(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        A01(fbUserSession, C51R.A9M, interfaceC164647mX, null, true);
    }

    @Override // p000X.InterfaceC164337lz
    public void CvF(FbUserSession fbUserSession, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2) {
        C24750yX.A0G(interfaceC164647mX, 0);
        C24750yX.A0G(fbUserSession, 1);
        A01(fbUserSession, c51r, interfaceC164647mX, str2, false);
    }
}
