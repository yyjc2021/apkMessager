package p000X;

import android.net.Uri;
import androidx.media3.common.Timeline;

/* renamed from: X.6MX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6MX extends Timeline {
    public static final Object A07 = new Object();
    public static final C6LV A08;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C132516Le A04;
    public final C6LV A05;
    public final boolean A06;

    static {
        C6LX c6lx = new C6LX();
        c6lx.A0A = "SinglePeriodTimeline";
        c6lx.A01 = Uri.EMPTY;
        A08 = c6lx.A00();
    }

    public C6MX(C6LV c6lv, long j, boolean z, boolean z2) {
        C132516Le c132516Le = z2 ? c6lv.A02 : null;
        this.A01 = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
        this.A00 = j;
        this.A02 = j;
        this.A06 = z;
        this.A05 = c6lv;
        this.A04 = c132516Le;
    }

    @Override // androidx.media3.common.Timeline
    public C6LS A0E(C6LS c6ls, int i, boolean z) {
        if (i < 0 || i >= 1) {
            throw new IndexOutOfBoundsException();
        }
        c6ls.A02(null, z ? A07 : null, this.A00, 0L);
        return c6ls;
    }

    @Override // androidx.media3.common.Timeline
    public C6LW A0F(C6LW c6lw, int i, long j) {
        if (i < 0 || i >= 1) {
            throw new IndexOutOfBoundsException();
        }
        Object obj = C6LW.A0G;
        c6lw.A00(null, this.A05, obj, null, 0, this.A01, this.A03, -9223372036854775807L, 0L, this.A02, 0L, this.A06, false);
        return c6lw;
    }
}
