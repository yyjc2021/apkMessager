package p000X;

import android.os.SystemClock;
import redex.C$StoreFenceHelper;

/* renamed from: X.TEq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58422TEq {
    public long A00;
    public U75 A01;

    public C58422TEq(U75 u75) {
        C1ZW.A02(u75);
        this.A01 = u75;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final boolean A00(long j) {
        long j2 = this.A00;
        return j2 == 0 || SystemClock.elapsedRealtime() - j2 > j;
    }
}
