package p000X;

import androidx.media3.common.Timeline;

/* renamed from: X.QkT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53988QkT {
    public static final C132726Lz A0E = new C132726Lz(AnonymousClass001.A0S());
    public final int A00;
    public final long A01;
    public final long A02;
    public final Timeline A03;
    public final C132726Lz A04;
    public final C132726Lz A05;
    public final C6M2 A06;
    public final C132666Lt A07;
    public final Integer A08;
    public final boolean A09;
    public final boolean A0A;
    public volatile long A0B;
    public volatile long A0C;
    public volatile long A0D;

    /* JADX WARN: Illegal instructions before constructor call */
    public C53988QkT(Timeline timeline, C6M2 c6m2, C132666Lt c132666Lt, long j) {
        C132726Lz c132726Lz = A0E;
        this(timeline, c132726Lz, c132726Lz, c6m2, c132666Lt, C0RG.A00, 1, j, -9223372036854775807L, j, j, j, false, false);
    }

    public static void A00(C53988QkT c53988QkT, C53988QkT c53988QkT2) {
        c53988QkT2.A0C = c53988QkT.A0C;
        c53988QkT2.A0B = c53988QkT.A0B;
        c53988QkT2.A0D = c53988QkT.A0D;
    }

    public C53988QkT A01(C132726Lz c132726Lz, long j, long j2, long j3) {
        long j4 = j2;
        Timeline timeline = this.A03;
        if (!c132726Lz.A00()) {
            j4 = -9223372036854775807L;
        }
        int i = this.A00;
        boolean z = this.A0A;
        C6M2 c6m2 = this.A06;
        C132666Lt c132666Lt = this.A07;
        return new C53988QkT(timeline, c132726Lz, this.A04, c6m2, c132666Lt, C0RG.A00, i, j, j4, this.A0B, j3, j, z, false);
    }

    public C53988QkT A02(C6M2 c6m2, C132666Lt c132666Lt) {
        Timeline timeline = this.A03;
        C132726Lz c132726Lz = this.A05;
        long j = this.A02;
        long j2 = this.A01;
        int i = this.A00;
        boolean z = this.A0A;
        C53988QkT c53988QkT = new C53988QkT(timeline, c132726Lz, this.A04, c6m2, c132666Lt, this.A08, i, j, j2, this.A0B, this.A0D, this.A0C, z, this.A09);
        A00(this, c53988QkT);
        return c53988QkT;
    }

    public C53988QkT(Timeline timeline, C132726Lz c132726Lz, C132726Lz c132726Lz2, C6M2 c6m2, C132666Lt c132666Lt, Integer num, int i, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2) {
        this.A03 = timeline;
        this.A05 = c132726Lz;
        this.A02 = j;
        this.A01 = j2;
        this.A0C = j;
        this.A00 = i;
        this.A0A = z;
        this.A06 = c6m2;
        this.A07 = c132666Lt;
        this.A04 = c132726Lz2;
        this.A0B = j3;
        this.A0D = j4;
        this.A0C = j5;
        this.A08 = num;
        this.A09 = z2;
    }
}
