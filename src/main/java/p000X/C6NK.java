package p000X;

import androidx.media3.common.Timeline;
import java.util.Arrays;

/* renamed from: X.6NK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6NK {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Timeline A06;
    public final Timeline A07;
    public final C132726Lz A08;
    public final C132726Lz A09;

    public C6NK(Timeline timeline, Timeline timeline2, C132726Lz c132726Lz, C132726Lz c132726Lz2, int i, int i2, long j, long j2, long j3, long j4) {
        this.A04 = j;
        this.A07 = timeline;
        this.A01 = i;
        this.A09 = c132726Lz;
        this.A03 = j2;
        this.A06 = timeline2;
        this.A00 = i2;
        this.A08 = c132726Lz2;
        this.A02 = j3;
        this.A05 = j4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6NK c6nk = (C6NK) obj;
                if (this.A04 != c6nk.A04 || this.A01 != c6nk.A01 || this.A03 != c6nk.A03 || this.A00 != c6nk.A00 || this.A02 != c6nk.A02 || this.A05 != c6nk.A05 || !AbstractC57752iI.A00(this.A07, c6nk.A07) || !AbstractC57752iI.A00(this.A09, c6nk.A09) || !AbstractC57752iI.A00(this.A06, c6nk.A06) || !AbstractC57752iI.A00(this.A08, c6nk.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A04), this.A07, Integer.valueOf(this.A01), this.A09, Long.valueOf(this.A03), this.A06, Integer.valueOf(this.A00), this.A08, Long.valueOf(this.A02), Long.valueOf(this.A05)});
    }
}
