package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.LFz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44985LFz {
    public final AtomicLong A00 = new AtomicLong(-1);
    public final OVM A01;

    public C44985LFz(Context context) {
        this.A01 = new M8E(context, new C44981LFv("auth:gau"), M8E.A00, C33561cF.A02);
    }

    public final synchronized void A00(int i, int i2, long j, long j2) {
        AtomicLong atomicLong = this.A00;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() == -1 || jElapsedRealtime - atomicLong.get() > TimeUnit.MINUTES.toMillis(30L)) {
            OVM ovm = this.A01;
            MethodInvocation methodInvocation = new MethodInvocation();
            methodInvocation.A00 = i;
            methodInvocation.A01 = i2;
            methodInvocation.A02 = 0;
            methodInvocation.A05 = j;
            methodInvocation.A06 = j2;
            methodInvocation.A07 = null;
            methodInvocation.A08 = null;
            methodInvocation.A03 = 0;
            methodInvocation.A04 = -1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass416 anonymousClass416Bey = ovm.Bey(new TelemetryData(Arrays.asList(methodInvocation), 0));
            O3W o3w = new O3W();
            o3w.A01 = this;
            o3w.A00 = jElapsedRealtime;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass416Bey.A0A(o3w);
        }
    }
}
