package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.QuickEventImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1JQ */
/* loaded from: classes2.dex */
public final class C1JQ {
    public final C0K3 A00;
    public final ThreadLocal A01 = new ThreadLocal();
    public final InterfaceC12750aj A02;
    public final AwakeTimeSinceBootClock A03;
    public final InterfaceC17960lN A04;
    public final C0L7 A05;
    public final InterfaceC89454Ff A06;
    public final Random A07;
    public final InterfaceC12750aj A08;
    public final InterfaceC12750aj A09;

    public C1JQ(AwakeTimeSinceBootClock awakeTimeSinceBootClock, InterfaceC17960lN interfaceC17960lN, C0K3 c0k3, C0L7 c0l7, InterfaceC89454Ff interfaceC89454Ff, Random random, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3) {
        this.A00 = c0k3;
        this.A08 = interfaceC12750aj;
        this.A05 = c0l7;
        this.A04 = interfaceC17960lN;
        this.A09 = interfaceC12750aj3;
        this.A03 = awakeTimeSinceBootClock;
        this.A07 = random;
        this.A06 = interfaceC89454Ff;
        this.A02 = interfaceC12750aj2;
    }

    public static QuickEventImpl A00(C0FE c0fe, C1JQ c1jq, String str, long j) {
        QuickEventImpl quickEventImplA01 = A01(c1jq, TimeUnit.NANOSECONDS, 27787270, j, c0fe.A0G);
        quickEventImplA01.A8W("type", str);
        quickEventImplA01.A04("real_marker_id", c0fe.A00);
        quickEventImplA01.A8V("nanoseconds_value", j);
        quickEventImplA01.A05("event_was_sampled", c0fe.A0N);
        quickEventImplA01.A8V("thread_contention", c0fe.A0K.get());
        quickEventImplA01.A05("main_thread", c0fe.A0L);
        ArrayList arrayList = c0fe.A0P;
        quickEventImplA01.A05("listener_was_used", !arrayList.isEmpty());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = c0fe.A0O;
            if (i >= arrayList2.size()) {
                A04(c0fe, quickEventImplA01, "quick_listeners_triggered", c0fe.A0D);
                A04(c0fe, quickEventImplA01, "restart_passed", c0fe.A0E);
                A04(c0fe, quickEventImplA01, "sample_rate_calculated", c0fe.A0F);
                A04(c0fe, quickEventImplA01, "quick_event_ready", c0fe.A0C);
                A04(c0fe, quickEventImplA01, "metadata_collected", c0fe.A09);
                A04(c0fe, quickEventImplA01, "listeners_triggered", c0fe.A05);
                A04(c0fe, quickEventImplA01, "event_found", c0fe.A03);
                A04(c0fe, quickEventImplA01, "annotation_added", c0fe.A01);
                A04(c0fe, quickEventImplA01, "point_added", c0fe.A0A);
                A04(c0fe, quickEventImplA01, "loss_track", c0fe.A0J);
                A04(c0fe, quickEventImplA01, "lock_acquired", c0fe.A06);
                A04(c0fe, quickEventImplA01, "lock_released", c0fe.A07);
                A04(c0fe, quickEventImplA01, "trace_map_updated", c0fe.A0I);
                A04(c0fe, quickEventImplA01, "event_was_not_found", c0fe.A04);
                A04(c0fe, quickEventImplA01, "quick_event_not_ready", c0fe.A0B);
                return quickEventImplA01;
            }
            quickEventImplA01.A8V(AbstractC10760Rg.A0Z("listener_", (String) arrayList2.get(i)), AnonymousClass001.A07(arrayList.get(i)));
            i++;
        }
    }

    public static QuickEventImpl A01(C1JQ c1jq, TimeUnit timeUnit, int i, long j, long j2) {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = c1jq.A03;
        QuickEventImpl quickEventImpl = new QuickEventImpl(awakeTimeSinceBootClock, c1jq.A06);
        quickEventImpl.A05 = timeUnit.toNanos(j);
        quickEventImpl.A0L = (short) 2;
        quickEventImpl.A0A = c1jq.A04.now();
        quickEventImpl.A08 = awakeTimeSinceBootClock.nowNanos();
        quickEventImpl.A09 = j2;
        quickEventImpl.A04 = c1jq.A07.nextInt();
        quickEventImpl.mMarkerId = i;
        quickEventImpl.A0P = false;
        quickEventImpl.A0O = false;
        quickEventImpl.A0F = (C1RR) c1jq.A08.get();
        return quickEventImpl;
    }

    public static QuickEventImpl A02(C1JQ c1jq, TimeUnit timeUnit, int i, long j, boolean z) {
        long jBBe = z ? AbstractC063205p.A00 : c1jq.A05.BBe(i);
        int i2 = (int) jBBe;
        if ((i2 == -1) || c1jq.A05.Ckb(i2) == Integer.MAX_VALUE) {
            return null;
        }
        return A01(c1jq, timeUnit, i, j, jBBe);
    }

    public static void A03(C0FE c0fe, C1JQ c1jq, QuickEventImpl quickEventImpl) {
        InterfaceC12750aj interfaceC12750aj = c1jq.A09;
        ArrayList arrayList = c0fe.A0R;
        int i = 0;
        quickEventImpl.A05("metadata_was_used", C18O.A1T(arrayList.size()));
        while (true) {
            ArrayList arrayList2 = c0fe.A0Q;
            if (i >= arrayList2.size()) {
                return;
            }
            int iA01 = AnonymousClass001.A01(arrayList2.get(i));
            quickEventImpl.A8V(AbstractC10760Rg.A0Z("metadata_", ((C1JX) interfaceC12750aj.get()).A00(iA01).B84()), AnonymousClass001.A07(arrayList.get(i)));
            i++;
        }
    }

    public static void A04(C0FE c0fe, QuickEventImpl quickEventImpl, String str, long j) {
        if (j > 0) {
            quickEventImpl.A02(null, null, str, TimeUnit.NANOSECONDS, 7, j - c0fe.A0H);
        }
    }

    public static void A05(C1JQ c1jq, Runnable runnable) {
        c1jq.A00.execute(runnable);
        c1jq.A01.set(false);
    }

    @NeverInline
    public static boolean A06(C1JQ c1jq) {
        ThreadLocal threadLocal = c1jq.A01;
        Boolean bool = (Boolean) threadLocal.get();
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        threadLocal.set(true);
        return true;
    }

    public void A07(TimeUnit timeUnit, int[] iArr, int[] iArr2, String[] strArr, int i, long j) {
        QuickEventImpl quickEventImplA02 = A02(this, timeUnit, i, j, false);
        if (quickEventImplA02 == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= strArr.length) {
                this.A00.execute(quickEventImplA02);
                return;
            }
            int i3 = iArr2[i2];
            if (i3 == 2) {
                quickEventImplA02.A04(strArr[i2], iArr[i2]);
            } else {
                if (i3 != 8) {
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0i("Annotation type ", " is not supported yet. Add support on your own.", i3));
                }
                quickEventImplA02.A05(strArr[i2], iArr[i2] != 0);
            }
            i2++;
        }
    }

    public void A08(TimeUnit timeUnit, int[] iArr, String[] strArr) {
        QuickEventImpl quickEventImplA02 = A02(this, timeUnit, 27801349, 0L, false);
        if (quickEventImplA02 == null) {
            return;
        }
        for (int i = 0; i < 8; i += 2) {
            String str = strArr[i];
            String str2 = strArr[i + 1];
            int i2 = iArr[i / 2];
            if (i2 == 1) {
                quickEventImplA02.A8W(str, str2);
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0i("Annotation type ", " is not supported yet. Add support on your own.", i2));
                }
                quickEventImplA02.A04(str, Integer.parseInt(str2));
            }
        }
        this.A00.execute(quickEventImplA02);
    }
}
