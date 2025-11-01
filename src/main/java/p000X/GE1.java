package p000X;

import android.database.SQLException;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.sync.analytics.FullRefreshReason;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class GE1 {
    public InterfaceC17960lN A00;
    public C1XE A01;
    public C105114wV A02;
    public C5R8 A03;
    public C5R6 A04;
    public HQN A05;
    public C96554fg A06;
    public C112885Qy A07;
    public GED A08;
    public C96544ff A09;
    public C5R7 A0A;
    public String A0B;
    public ScheduledExecutorService A0C;
    public boolean A0D;

    private synchronized void A00(CallerContext callerContext, C5RC c5rc, long j) {
        if (!this.A0D) {
            this.A0D = true;
            this.A0C.schedule(new HER(callerContext, c5rc, this), j, TimeUnit.MILLISECONDS);
        }
    }

    public C47g A01(Bundle bundle, CallerContext callerContext) {
        FEf fEf = (FEf) this;
        C1ER c1erA00 = C1EO.A00(bundle, fEf.A00, callerContext, fEf.A01, C18M.A00(179), -1566908587);
        c1erA00.A0A = true;
        return C1ER.A00(c1erA00, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ba A[PHI: r14
      0x00ba: PHI (r14v4 java.lang.String) = (r14v0 java.lang.String), (r14v5 java.lang.String) binds: [B:112:0x00af, B:114:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A02(CallerContext callerContext, HRA hra, C5RC c5rc, int i) {
        boolean z;
        int i2;
        boolean zBooleanValue;
        if (c5rc == C5RC.REFRESH_CONNECTION) {
            this.A08.A07.clear();
        }
        AbstractC93744aC.A17(FbInjector.A00());
        C112885Qy c112885Qy = this.A07;
        if (hra.BHU()) {
            long jAvd = hra.Avd();
            if (jAvd == -1 || jAvd + 300000 <= C18P.A0D(c112885Qy.A00)) {
                return A03(callerContext, hra.Aq2());
            }
        }
        if (hra.BHU()) {
            long jA0D = C18P.A0D(c112885Qy.A00) - hra.Avd();
            A00(callerContext, c5rc, jA0D > 300000 ? 0L : (300000 - jA0D) + 10);
            return OperationResult.A03(EnumC37701k2.OTHER, "ensureSync full refresh delayed because it was already performed recently.");
        }
        InterfaceC17960lN interfaceC17960lN = this.A00;
        long jNow = interfaceC17960lN.now();
        String strBHW = hra.BHW();
        long jNow2 = interfaceC17960lN.now();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C18N.A1R(arrayListA0t, jNow2 - jNow);
        long jAvZ = hra.AvZ();
        if (strBHW != null) {
            z = false;
            i2 = 60;
            if (jAvZ == -1) {
                z = true;
                i2 = 61;
            }
        }
        C105114wV c105114wV = this.A02;
        String strCreateTraceIdForType = TraceLogger.createTraceIdForType(i2);
        if (strCreateTraceIdForType != null) {
            c105114wV.A01(strCreateTraceIdForType, null, i2);
            this.A03.A05 = false;
        }
        C5R8 c5r8 = this.A03;
        synchronized (c5r8) {
            AtomicBoolean atomicBoolean = c5r8.A03;
            if (atomicBoolean.get()) {
                atomicBoolean.set(false);
                if (strCreateTraceIdForType == null) {
                    strCreateTraceIdForType = TraceLogger.createTraceIdForType(0);
                    c5r8.A05 = true;
                    if (strCreateTraceIdForType != null) {
                        c105114wV.A02(strCreateTraceIdForType, arrayListA0t, i2, 1501, 0);
                    }
                }
            }
        }
        c5r8.A02(strCreateTraceIdForType);
        String str = this.A0B;
        FLP flpA03 = this.A08.A03();
        GDR gdrA00 = GDR.A00(flpA03, str);
        if (z || c5rc != C5RC.ENSURE || !this.A06.A03(gdrA00)) {
            C96554fg c96554fg = this.A06;
            if (c96554fg.A04(gdrA00)) {
                A00(callerContext, c5rc, 60000L);
                return OperationResult.A03(EnumC37701k2.OTHER, StringFormatUtil.formatStrLocaleSafe("Queue %s for %s is temporarily not available. Backing off.", flpA03.apiString, str));
            }
            if (strBHW == null) {
                return A03(callerContext, FullRefreshReason.A06);
            }
            if (jAvZ < 0) {
                return A03(callerContext, FullRefreshReason.A05);
            }
            if (this.A06.A00.A03()) {
                AtomicInteger atomicInteger = new AtomicInteger();
                InterfaceC17960lN interfaceC17960lN2 = this.A00;
                long jNow3 = interfaceC17960lN2.now();
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC93744aC.A0b(65552));
                H05 h05 = new H05(fbUserSessionA06, callerContext, this, strBHW, strCreateTraceIdForType, atomicInteger, i, jAvZ);
                C5R7 c5r7 = this.A0A;
                HQN hqn = this.A05;
                Boolean bool = (Boolean) c5r7.A00(h05, hqn.BAu(fbUserSessionA06), hqn.BAt(fbUserSessionA06)).A00();
                C5R6 c5r6 = this.A04;
                FLP flpA032 = this.A08.A03();
                int i3 = atomicInteger.get();
                zBooleanValue = bool.booleanValue();
                long jNow4 = interfaceC17960lN2.now() - jNow3;
                boolean zA03 = ((C27U) c5r6.A00.get()).A03();
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1821));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A6X("attempt", C18N.A0l(i3));
                    c62112rgA0A.A5N("is_success", bool);
                    c62112rgA0A.A6X("last_sequence_id", Long.valueOf(jAvZ));
                    c62112rgA0A.A7f("pigeon_reserved_keyword_module", AbstractC93724aA.A00(951));
                    c62112rgA0A.A7f("queue_type", flpA032.toString());
                    c62112rgA0A.A7f("caller_context", callerContext == null ? "" : callerContext.toString());
                    c62112rgA0A.A5N(C18M.A00(494), Boolean.valueOf(zA03));
                    c62112rgA0A.A6X("latency_ms", Long.valueOf(jNow4));
                    c62112rgA0A.Beo();
                }
            } else {
                zBooleanValue = false;
            }
            A04(callerContext, jAvZ, zBooleanValue);
            if (!zBooleanValue) {
                return OperationResult.A03(EnumC37701k2.CONNECTION_FAILURE, StringFormatUtil.formatStrLocaleSafe("resumeQueueConnectionIfMqttConnected failed for %s queue. Not connected to sync.  viewerContextUserId = %s", flpA03.apiString, str));
            }
            c96554fg.A02(gdrA00, interfaceC17960lN.now());
        }
        return OperationResult.A00;
    }

    public OperationResult A03(CallerContext callerContext, FullRefreshReason fullRefreshReason) throws SQLException {
        FEf fEf = (FEf) this;
        C5R6 c5r6 = fEf.A07;
        FLP flp = FLP.PAYMENTS_QUEUE_TYPE;
        c5r6.A01(fullRefreshReason, flp);
        Long l = (Long) ((C5R7) fEf.A02.get()).A00(new O0U(fEf), 300000L, 250L).A00();
        if (l == null) {
            String strA0Z = AbstractC10760Rg.A0Z("Failed to fetch initial payment sequence id from the server.  viewerContextUserId = ", fEf.A0A);
            C18960nH.A03(FEf.class, strA0Z);
            return OperationResult.A03(EnumC37701k2.API_ERROR, strA0Z);
        }
        long jLongValue = l.longValue();
        String str = fEf.A0A;
        H03 h03 = new H03(fEf, str, jLongValue);
        Random random = ((C5R7) fEf.A02.get()).A00;
        C32985Fgi c32985Fgi = new C32985Fgi();
        c32985Fgi.A05 = new AtomicBoolean();
        c32985Fgi.A06 = new AtomicBoolean();
        c32985Fgi.A01 = 1000L;
        c32985Fgi.A00 = 250L;
        c32985Fgi.A03 = h03;
        c32985Fgi.A04 = random;
        c32985Fgi.A02 = 5L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GKF gkf = (GKF) c32985Fgi.A00();
        if (!gkf.A04) {
            C18960nH.A0C(FEf.class, "Failed to create payment queue with sequenceId %d, viewerContextUserId = %s", l, str);
            return gkf.A02();
        }
        String str2 = ((FYM) gkf.A03).A01;
        LZQ lzq = fEf.A03;
        lzq.A04(AbstractC33639Fsy.A0A, str2);
        lzq.A03(AbstractC33639Fsy.A03, jLongValue);
        C112885Qy c112885Qy = fEf.A09;
        C35717Gzl c35717Gzl = fEf.A04;
        c35717Gzl.D0X(C18P.A0D(c112885Qy.A00));
        c35717Gzl.D57(FullRefreshReason.A04, false);
        fEf.A08.A02(GDR.A00(flp, str), gkf.A00);
        return OperationResult.A00;
    }

    public void A04(CallerContext callerContext, long j, boolean z) {
    }
}
