package p000X;

import android.os.Looper;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickEventImpl;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1JT */
/* loaded from: classes2.dex */
public final class C1JT implements InterfaceC25060zl {
    public long A00;
    public final C0L7 A01;
    public final C1JQ A02;
    public final AtomicBoolean A03;
    public final int[] A04;
    public final AwakeTimeSinceBootClock A05;
    public final Thread A06;
    public final Random A07;

    public C1JT(AwakeTimeSinceBootClock awakeTimeSinceBootClock, C0L7 c0l7, C1JQ c1jq, C1FT c1ft, Random random, int[] iArr) {
        C24750yX.A0G(awakeTimeSinceBootClock, 1);
        C24750yX.A0G(c0l7, 2);
        C24750yX.A0G(c1ft, 5);
        this.A05 = awakeTimeSinceBootClock;
        this.A01 = c0l7;
        this.A07 = random;
        this.A02 = c1jq;
        this.A04 = iArr;
        this.A03 = new AtomicBoolean(false);
        this.A00 = c0l7.BBe(27787270);
        Thread thread = Looper.getMainLooper().getThread();
        C24750yX.A0C(thread);
        this.A06 = thread;
    }

    public static final boolean A00(C0FE c0fe, C1JT c1jt) {
        int i = (int) c0fe.A08;
        return (c0fe.A0N || i <= 1 || c1jt.A07.nextInt(i) == 0) ? false : true;
    }

    public static final boolean A01(C0FE c0fe, C1JT c1jt) {
        if (((int) ((c0fe.A08 >> 48) & 255)) == 11) {
            return c1jt.A01.Bls(27787270);
        }
        return true;
    }

    @Override // p000X.InterfaceC25060zl
    public C0FE Bjh(int i) {
        long jBBe = this.A00;
        if (((int) ((jBBe >> 48) & 255)) == 11) {
            jBBe = this.A01.BBe(27787270);
            this.A00 = jBBe;
        }
        if (this.A01.Ckb((int) jBBe) == Integer.MAX_VALUE) {
            return null;
        }
        C0FE c0fe = new C0FE();
        c0fe.A00 = i;
        c0fe.A0G = this.A00;
        c0fe.A0L = C18O.A1W(this.A06, Thread.currentThread());
        c0fe.A0H = this.A05.nowNanos();
        return c0fe;
    }

    @Override // p000X.InterfaceC25060zl
    public void CqU(long j, int i, boolean z) {
        this.A02.A07(TimeUnit.NANOSECONDS, new int[]{z ? 1 : 0, i}, new int[]{8, 2}, new String[]{"success", "events_cnt"}, 27799150, j);
    }

    @Override // p000X.InterfaceC25060zl
    public void CqV(long j, int i, boolean z) {
        this.A02.A07(TimeUnit.NANOSECONDS, new int[]{z ? 1 : 0, i}, new int[]{8, 2}, new String[]{"success", "events_cnt"}, 27791744, j);
    }

    @Override // p000X.InterfaceC25060zl
    public void CqW(int i, String str, String str2) {
        this.A02.A08(TimeUnit.NANOSECONDS, new int[]{2, 1, 1, 1}, new String[]{"markerId", String.valueOf(i), "key", str, "error", "key discarded", "reason", str2});
    }

    @Override // p000X.InterfaceC25060zl
    public void CqX(int i, int i2, int i3, int i4) {
        this.A02.A07(TimeUnit.NANOSECONDS, new int[]{i, i2, i3, i4}, new int[]{2, 2, 2, 2}, new String[]{"markerId", "storage_version", "map_size", "data_buffer_size"}, 27791348, 0L);
    }

    @Override // p000X.InterfaceC25060zl
    public void CqY(int i, int i2, int i3) {
        this.A02.A07(TimeUnit.NANOSECONDS, new int[]{i, 1, i2, i3}, new int[]{2, 2, 2, 2}, new String[]{"marker_id", "storage_version", "schema_version", "max_concurrent_events"}, 27800211, 0L);
    }

    @Override // p000X.InterfaceC25060zl
    public void CqZ(int i, String str, String str2) {
        this.A02.A08(TimeUnit.NANOSECONDS, new int[]{2, 1, 1, 1}, new String[]{"markerId", String.valueOf(i), "key", str, "error", AbstractC10760Rg.A0Z(str2, " truncated"), "reason", AbstractC10760Rg.A0Z(str2, " too long")});
    }

    @Override // p000X.InterfaceC25060zl
    public void Cqb(Throwable th) {
        C24750yX.A0G(th, 0);
        ((C1RQ) this.A02.A02.get()).A00(th);
    }

    @Override // p000X.InterfaceC25060zl
    public void Cqt(C0FE c0fe) {
        if (A00(c0fe, this) || !A01(c0fe, this)) {
            return;
        }
        long jNowNanos = (this.A05.nowNanos() - c0fe.A0H) + c0fe.A02;
        C1JQ c1jq = this.A02;
        QuickEventImpl quickEventImplA00 = C1JQ.A00(c0fe, c1jq, "MARK_EVENT_TIME", jNowNanos);
        if (C1JQ.A06(c1jq)) {
            C1JQ.A03(c0fe, c1jq, quickEventImplA00);
            C1JQ.A05(c1jq, quickEventImplA00);
        }
    }

    @Override // p000X.InterfaceC25060zl
    public void Cqu(C0FE c0fe, String str, boolean z) {
        c0fe.A08 = this.A01.BBe(c0fe.A00);
        if (A00(c0fe, this) || !A01(c0fe, this)) {
            return;
        }
        long jNowNanos = this.A05.nowNanos() - c0fe.A0H;
        C1JQ c1jq = this.A02;
        QuickEventImpl quickEventImplA00 = C1JQ.A00(c0fe, c1jq, z ? "MARKER_ANNOTATE_EVENT_TIME" : "MARKER_ANNOTATE_TIME", jNowNanos);
        if (C1JQ.A06(c1jq)) {
            quickEventImplA00.A8W("annotation_type", str);
            C1JQ.A05(c1jq, quickEventImplA00);
        }
    }

    @Override // p000X.InterfaceC25060zl
    public void Cqv(C0FE c0fe) {
        c0fe.A08 = this.A01.BBe(c0fe.A00);
        if (A00(c0fe, this) || !A01(c0fe, this)) {
            return;
        }
        long jNowNanos = this.A05.nowNanos() - c0fe.A0H;
        C1JQ c1jq = this.A02;
        QuickEventImpl quickEventImplA00 = C1JQ.A00(c0fe, c1jq, "MARKER_POINT_TIME", jNowNanos);
        if (C1JQ.A06(c1jq)) {
            C1JQ.A03(c0fe, c1jq, quickEventImplA00);
            C1JQ.A05(c1jq, quickEventImplA00);
        }
    }

    @Override // p000X.InterfaceC25060zl
    public void Cqw(C0FE c0fe, long j) {
        if (A00(c0fe, this) || !A01(c0fe, this)) {
            return;
        }
        long j2 = j - c0fe.A0H;
        C1JQ c1jq = this.A02;
        QuickEventImpl quickEventImplA00 = C1JQ.A00(c0fe, c1jq, "MARKER_START_TIME", j2);
        if (C1JQ.A06(c1jq)) {
            quickEventImplA00.A05("event_was_restarted", c0fe.A0M);
            C1JQ.A03(c0fe, c1jq, quickEventImplA00);
            C1JQ.A05(c1jq, quickEventImplA00);
        }
    }

    @Override // p000X.InterfaceC25060zl
    public void DBP(Throwable th) {
        ((C1RQ) this.A02.A02.get()).A00(th);
    }
}
