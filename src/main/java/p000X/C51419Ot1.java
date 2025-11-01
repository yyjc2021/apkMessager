package p000X;

import android.net.Uri;
import androidx.media3.common.Timeline;

/* renamed from: X.Ot1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51419Ot1 extends Timeline {
    public static final C6LV A08;
    public static final Object A09 = AnonymousClass001.A0S();
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final C132516Le A05;
    public final C6LV A06;
    public final boolean A07;

    static {
        C6LX c6lx = new C6LX();
        c6lx.A01("SinglePeriodTimeline");
        c6lx.A01 = Uri.EMPTY;
        A08 = c6lx.A00();
    }

    public C51419Ot1(C6LV c6lv, long j, boolean z, boolean z2) {
        C132516Le c132516Le = z2 ? c6lv.A02 : null;
        this.A02 = -9223372036854775807L;
        this.A04 = -9223372036854775807L;
        this.A00 = -9223372036854775807L;
        this.A01 = j;
        this.A03 = j;
        this.A07 = z;
        AbstractC116205dI.A01(c6lv);
        this.A06 = c6lv;
        this.A05 = c132516Le;
    }

    @Override // androidx.media3.common.Timeline
    public int A01() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    public int A02() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    public int A06(Object obj) {
        return A09.equals(obj) ? 0 : -1;
    }

    @Override // androidx.media3.common.Timeline
    public Object A0C(int i) {
        AbstractC116205dI.A00(i, 1);
        return A09;
    }

    @Override // androidx.media3.common.Timeline
    public C6LS A0E(C6LS c6ls, int i, boolean z) {
        AbstractC116205dI.A00(i, 1);
        c6ls.A02(null, z ? A09 : null, this.A01, 0L);
        return c6ls;
    }

    @Override // androidx.media3.common.Timeline
    public C6LW A0F(C6LW c6lw, int i, long j) {
        AbstractC116205dI.A00(i, 1);
        Object obj = C6LW.A0G;
        c6lw.A00(this.A05, this.A06, obj, null, 0, this.A02, this.A04, this.A00, 0L, this.A03, 0L, this.A07, false);
        return c6lw;
    }
}
