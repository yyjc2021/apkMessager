package p000X;

import android.os.SystemClock;
import android.util.Pair;
import com.facebook.battery.metrics.threadcpu.ThreadCpuMetricsCollector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import redex.C$StoreFenceHelper;

/* renamed from: X.4yO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105914yO implements InterfaceC163467kV {
    public static final Comparator A07 = new C64622wJ(0);
    public long A00;
    public boolean A01;
    public double A02;
    public double A03;
    public int A04;
    public final C10070Od A05;
    public final C10070Od A06;

    public C105914yO() {
        C0Ip c0Ip = new C0Ip();
        ThreadCpuMetricsCollector threadCpuMetricsCollector = new ThreadCpuMetricsCollector();
        this.A01 = false;
        this.A00 = 0L;
        this.A06 = new C10070Od(new C10060Oc(), new C10060Oc(), new C10060Oc(), threadCpuMetricsCollector);
        this.A05 = new C10070Od(new C0Io(), new C0Io(), new C0Io(), c0Ip);
    }

    public static Pair A00(Pair pair) {
        if (pair == null) {
            return new Pair(null, Double.valueOf(0.0d));
        }
        Object obj = pair.first;
        C0Io c0Io = (C0Io) pair.second;
        return new Pair(obj, Double.valueOf(c0Io.userTimeS + c0Io.systemTimeS));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    @Override // p000X.InterfaceC163467kV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7TD AO8() throws C155147Mk {
        C7TD c7td;
        Pair pair;
        boolean z = this.A01;
        this.A01 = false;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.A00;
        if (j <= 0) {
            throw new C155147Mk("timeElapsed <= 0");
        }
        this.A00 = jElapsedRealtime;
        C0Io c0Io = (C0Io) this.A05.A01();
        if (c0Io == null) {
            throw new C155147Mk("Invalid process CPU data");
        }
        double d = c0Io.userTimeS + c0Io.systemTimeS;
        C10060Oc c10060Oc = (C10060Oc) this.A06.A01();
        if (c10060Oc == null || c10060Oc.threadCpuMap.isEmpty()) {
            throw new C155147Mk("Invalid thread CPU data");
        }
        if (z) {
            Collection collectionValues = c10060Oc.threadCpuMap.values();
            Pair pairA00 = A00(collectionValues.isEmpty() ? null : (Pair) Collections.max(collectionValues, A07));
            double d2 = j / 1000.0d;
            boolean zA1T = C18O.A1T((d > (this.A02 * d2) ? 1 : (d == (this.A02 * d2) ? 0 : -1)));
            boolean zA1T2 = C18O.A1T((((Number) pairA00.second).doubleValue() > (this.A03 * d2) ? 1 : (((Number) pairA00.second).doubleValue() == (this.A03 * d2) ? 0 : -1)));
            if (zA1T || zA1T2) {
                this.A04++;
                ArrayList arrayListA0v = AnonymousClass001.A0v(c10060Oc.threadCpuMap.values());
                if (arrayListA0v.size() < 2) {
                    pair = null;
                } else {
                    Collections.sort(arrayListA0v, A07);
                    pair = (Pair) arrayListA0v.get(arrayListA0v.size() - 2);
                }
                Pair pairA002 = A00(pair);
                int i = this.A04;
                String str = (String) pairA00.first;
                double dDoubleValue = (((Number) pairA00.second).doubleValue() / d2) * 100.0d;
                String str2 = (String) pairA002.first;
                double dDoubleValue2 = (((Number) pairA002.second).doubleValue() / d2) * 100.0d;
                c7td = new C7TD();
                c7td.A00 = d2;
                c7td.A04 = i;
                c7td.A07 = zA1T;
                c7td.A01 = (d / d2) * 100.0d;
                c7td.A06 = str;
                c7td.A03 = dDoubleValue;
                c7td.A05 = str2;
                c7td.A02 = dDoubleValue2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c7td = null;
                this.A04 = 0;
            }
        }
        this.A01 = true;
        return c7td;
    }

    @Override // p000X.InterfaceC163467kV
    public void D5U(String str, double d, double d2) {
        this.A02 = d / 100.0d;
        this.A03 = d2 / 100.0d;
        this.A01 = false;
    }
}
