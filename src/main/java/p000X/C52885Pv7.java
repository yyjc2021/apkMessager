package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.Pv7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52885Pv7 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public P1K A07;
    public P19 A08;
    public P1B A09;
    public P14 A0A;
    public P14 A0B;
    public QSX A0C;
    public boolean A0D;
    public boolean A0E;

    public final P1J A00() {
        int i = A02().A07 > 0 ? A02().A0A / A02().A07 : 0;
        int i2 = ((long) A02().A0A) > 0 ? (A02().A0B * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) / A02().A0A : 0;
        return new P1J(A02().A0C, (A02().A07 <= 0 || i2 > this.A01) ? C0RG.A00 : i2 > this.A02 ? C0RG.A01 : i2 > this.A00 ? C0RG.A0C : C0RG.A0N, i, A02().A08 > 0 ? A02().A09 / A02().A08 : 0, A02().A06 != Integer.MAX_VALUE ? A02().A06 : 0, A02().A04, i2);
    }

    public final P1J A01() {
        P14 p14 = this.A0B;
        int i = p14.A07;
        if (i == 0) {
            return new P1J((P1K) null, (P1K) null, 0, 0, 0, 0, StringTreeSet.OFFSET_BASE_ENCODING);
        }
        int i2 = p14.A0A;
        int i3 = ((long) i2) > 0 ? (int) ((p14.A0B * 1000.0f) / i2) : 0;
        int i4 = i2 / i;
        P1K p1k = p14.A0C;
        int i5 = p14.A08;
        int i6 = i5 > 0 ? p14.A09 / i5 : 0;
        int i7 = p14.A03;
        return new P1J(p1k, this.A07, i4, i6, i7 > 0 ? p14.A05 / i7 : 0, i3, 16);
    }

    public final P14 A02() {
        P14 p14 = this.A0A;
        if (p14 != null) {
            return p14;
        }
        C24750yX.A0O("sessionStats");
        throw C0RU.createAndThrow();
    }

    public final boolean A03() {
        P1B p1b = this.A09;
        return (p1b.A05 || p1b.A07 || !this.A0E) ? false : true;
    }
}
