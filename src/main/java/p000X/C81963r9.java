package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.3r9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81963r9 extends AnonymousClass493 {
    public static final AtomicInteger A01 = new AtomicInteger(0);
    public final LightweightQuickPerformanceLogger A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C81963r9(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, C1HB c1hb) {
        String[] strArr = c1hb.events;
        super((String[]) Arrays.copyOf(strArr, strArr.length));
        this.A00 = lightweightQuickPerformanceLogger;
    }

    public static final C4SD A00(String str) {
        switch (str.hashCode()) {
            case -1298290464:
                if (str.equals("Litho.Resolve.ComponentRendered")) {
                    return C4SD.A03;
                }
                return null;
            case 238438621:
                if (str.equals("RenderCore.RenderUnit.Mounted")) {
                    return C4SD.A02;
                }
                return null;
            case 542663853:
                if (str.equals(C18M.A00(138))) {
                    return C4SD.A04;
                }
                return null;
            case 781732041:
                if (str.equals(C18M.A00(64))) {
                    return C4SD.A05;
                }
                return null;
            default:
                return null;
        }
    }

    public /* bridge */ /* synthetic */ C4T6 A02(String str) {
        C4SD c4sdA00 = A00(str);
        if (c4sdA00 == null) {
            return null;
        }
        int andIncrement = A01.getAndIncrement();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A00;
        lightweightQuickPerformanceLogger.markerStart(c4sdA00.f371id, andIncrement, -1L, TimeUnit.MILLISECONDS);
        if (!lightweightQuickPerformanceLogger.isMarkerOn(c4sdA00.f371id, andIncrement, false)) {
            return null;
        }
        C4T6 c4t6 = new C4T6();
        c4t6.A01 = c4sdA00;
        c4t6.A00 = andIncrement;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4t6;
    }

    public /* bridge */ /* synthetic */ void A03(C91774Qf c91774Qf, Object obj) {
        C4T6 c4t6 = (C4T6) obj;
        if (c4t6 != null) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A00;
            C4SD c4sd = c4t6.A01;
            int i = c4sd.f371id;
            int i2 = c4t6.A00;
            lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "thread", c91774Qf.A02);
            lightweightQuickPerformanceLogger.markerAnnotate(c4sd.f371id, i2, TraceFieldType.Duration, TimeUnit.NANOSECONDS.toMillis(c91774Qf.A00));
            String[] strArr = c4sd.attrs;
            int length = strArr.length;
            if (length == 0) {
                Iterator itA12 = AnonymousClass001.A12(c91774Qf.A04);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    lightweightQuickPerformanceLogger.markerAnnotate(c4sd.f371id, i2, AnonymousClass001.A0j(entryA13), String.valueOf(entryA13.getValue()));
                }
            } else {
                int i3 = 0;
                do {
                    String str = strArr[i3];
                    lightweightQuickPerformanceLogger.markerAnnotate(c4sd.f371id, i2, str, String.valueOf(c91774Qf.A04.get(str)));
                    i3++;
                } while (i3 < length);
            }
            lightweightQuickPerformanceLogger.markerAnnotate(c4sd.f371id, i2, "asl_session_id", C19510oB.A02());
            lightweightQuickPerformanceLogger.markerEnd(c4sd.f371id, i2, (short) 2);
        }
    }
}
