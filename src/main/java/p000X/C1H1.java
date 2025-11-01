package p000X;

import com.facebook.quicklog.QuickEventImpl;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1H1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1H1 {
    public final C28931Gy A00;
    public volatile C3IE A01;

    public C1H1(C28931Gy c28931Gy) {
        this.A00 = c28931Gy;
    }

    public static boolean A00(C1HQ c1hq, QuickEventImpl quickEventImpl) {
        if (quickEventImpl == null) {
            return false;
        }
        if (quickEventImpl.A0N) {
            return true;
        }
        return c1hq.A03(quickEventImpl.A0E, quickEventImpl.getMarkerId(), quickEventImpl.A01);
    }

    public QuickEventImpl A01(long j) {
        AbstractC28911Gu.A02("qpl.activeTraces.traceMapGet");
        try {
            return (QuickEventImpl) this.A00.A00.get(Long.valueOf(j));
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    public QuickEventImpl A02(long j) {
        AbstractC28911Gu.A02("qpl.activeTraces.traceMapRemove");
        try {
            return (QuickEventImpl) this.A00.A00.remove(Long.valueOf(j));
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    public void A03(QuickEventImpl quickEventImpl, long j) {
        AbstractC28911Gu.A02("qpl.activeTraces.traceMapPut");
        try {
            ConcurrentHashMap concurrentHashMap = this.A00.A00;
            concurrentHashMap.put(Long.valueOf(j), quickEventImpl);
            C3IE c3ie = this.A01;
            if (c3ie != null) {
                AtomicInteger atomicInteger = c3ie.A03;
                if (atomicInteger.incrementAndGet() >= c3ie.A00) {
                    int size = concurrentHashMap.size();
                    atomicInteger.set(0);
                    InterfaceC25060zl interfaceC25060zl = c3ie.A02;
                    long j2 = c3ie.A01;
                    C1JQ c1jq = ((C1JT) interfaceC25060zl).A02;
                    if (C1JQ.A06(c1jq)) {
                        QuickEventImpl quickEventImplA01 = C1JQ.A01(c1jq, TimeUnit.MILLISECONDS, 27791726, size, j2);
                        quickEventImplA01.A8W("type", "MARKER_COUNT");
                        quickEventImplA01.A04("marker_count", size);
                        c1jq.A00.execute(quickEventImplA01);
                        c1jq.A01.set(false);
                    }
                }
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    public boolean A04(C1HQ c1hq, long j) {
        AbstractC28911Gu.A02("qpl.activeTraces.isTraceOn");
        try {
            return A00(c1hq, (QuickEventImpl) this.A00.A00.get(Long.valueOf(j)));
        } finally {
            AbstractC28911Gu.A00();
        }
    }
}
