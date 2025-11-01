package p000X;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1M9 */
/* loaded from: classes2.dex */
public final class C1M9 {
    public long A01;
    public long A02;
    public final int A04;
    public final int A05;
    public final long A06;
    public final long A07;
    public final boolean A09;
    public boolean A03 = false;
    public int A00 = 2;
    public final C1MA A08 = new C1MA();

    public C1M9(Integer num, int i, boolean z) {
        this.A04 = i;
        this.A05 = num == null ? System.identityHashCode(this) : num.intValue();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.A01 = jElapsedRealtime;
        this.A06 = jElapsedRealtime;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.A02 = jElapsedRealtimeNanos;
        this.A07 = jElapsedRealtimeNanos;
        this.A09 = z;
    }

    public void A00(int i) {
        if (this.A03) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0q("Event with action: ", " and id: ", " already ended", i, this.A04));
        }
        if (i > 32767 || i < -32768) {
            throw AnonymousClass001.A0L("Action value must be between -32768 and 32767");
        }
        this.A00 = i;
        this.A03 = true;
        this.A01 = SystemClock.elapsedRealtime();
        this.A02 = SystemClock.elapsedRealtimeNanos();
    }

    public void A01(String str, long j) {
        this.A08.A01.put(str, Long.valueOf(j));
    }

    public void A02(String str, String str2) {
        this.A08.A02.put(str, str2);
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("Event--->");
        sbA0o.append("\n\tStartTime: ");
        long j = this.A06;
        sbA0o.append(j);
        sbA0o.append("\n\tEndTime: ");
        long j2 = this.A01;
        sbA0o.append(j2);
        sbA0o.append("\n\tDuration(Millis): ");
        sbA0o.append(j2 - j);
        sbA0o.append("\n\tDuration(Micros): ");
        sbA0o.append((this.A02 - this.A07) / 1000);
        sbA0o.append("\n\tId: ");
        sbA0o.append(this.A04);
        sbA0o.append("\n\tUniqueKey: ");
        sbA0o.append(this.A05);
        sbA0o.append("\n\tAction: ");
        sbA0o.append(this.A00);
        sbA0o.append("\n\t- StringParams:");
        C1MA c1ma = this.A08;
        Iterator itA12 = AnonymousClass001.A12(c1ma.A02);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            sbA0o.append("\n\t\t");
            sbA0o.append(AnonymousClass001.A0j(entryA13));
            sbA0o.append(": ");
            sbA0o.append(AnonymousClass001.A0i(entryA13));
        }
        sbA0o.append("\n\t- DoubleParams:");
        Iterator itA122 = AnonymousClass001.A12(c1ma.A00);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            sbA0o.append("\n\t\t");
            sbA0o.append(AnonymousClass001.A0j(entryA132));
            sbA0o.append(": ");
            sbA0o.append(entryA132.getValue());
        }
        sbA0o.append("\n\t- LongParams:");
        Iterator itA123 = AnonymousClass001.A12(c1ma.A01);
        while (itA123.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(itA123);
            sbA0o.append("\n\t\t");
            sbA0o.append(AnonymousClass001.A0j(entryA133));
            sbA0o.append(": ");
            sbA0o.append(entryA133.getValue());
        }
        return sbA0o.toString();
    }
}
