package p000X;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.6l9 */
/* loaded from: classes4.dex */
public final class C142286l9 {
    public final int A00;
    public final String A01;
    public final AtomicInteger A02;
    public final AtomicInteger A03;
    public final AtomicInteger A04;
    public final AtomicLong A05;
    public final AtomicLong A06;

    public /* synthetic */ C142286l9(String str, int i) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        AtomicInteger atomicInteger3 = new AtomicInteger(0);
        AtomicLong atomicLong = new AtomicLong(0L);
        AtomicLong atomicLong2 = new AtomicLong(0L);
        this.A01 = str;
        this.A00 = i;
        this.A02 = atomicInteger;
        this.A04 = atomicInteger2;
        this.A03 = atomicInteger3;
        this.A06 = atomicLong;
        this.A05 = atomicLong2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C142286l9) {
                C142286l9 c142286l9 = (C142286l9) obj;
                if (!C24750yX.areEqual(this.A01, c142286l9.A01) || this.A00 != c142286l9.A00 || !C24750yX.areEqual(this.A02, c142286l9.A02) || !C24750yX.areEqual(this.A04, c142286l9.A04) || !C24750yX.areEqual(this.A03, c142286l9.A03) || !C24750yX.areEqual(this.A06, c142286l9.A06) || !C24750yX.areEqual(this.A05, c142286l9.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A05, AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A02, (((AbstractC93734aB.A03(this.A01) + this.A00) * 31) + AbstractC56782gY.A00()) * 31)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FOAMessagingMarkerPointConfig(markerPointName=");
        sbA0k.append(this.A01);
        sbA0k.append(", limit=");
        sbA0k.append(this.A00);
        sbA0k.append(", disableAggregatedSubSpan=");
        sbA0k.append(false);
        sbA0k.append(", counter=");
        sbA0k.append(this.A02);
        sbA0k.append(", startCounter=");
        sbA0k.append(this.A04);
        sbA0k.append(", endCounter=");
        sbA0k.append(this.A03);
        sbA0k.append(", startTimestamp=");
        sbA0k.append(this.A06);
        sbA0k.append(", endTimestamp=");
        return AnonymousClass001.A0a(this.A05, sbA0k);
    }
}
