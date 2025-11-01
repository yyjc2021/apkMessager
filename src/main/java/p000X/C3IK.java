package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import redex.C$StoreFenceHelper;

/* renamed from: X.3IK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3IK {
    public boolean A00;
    public final long A01;
    public final long A02;
    public final C70143Jm A03;
    public final C2F5 A04;

    public C3IK(C2F5 c2f5, QuickPerformanceLogger quickPerformanceLogger, long j, long j2) {
        this.A04 = c2f5;
        this.A02 = j;
        this.A01 = j2;
        C70143Jm c70143Jm = new C70143Jm();
        c70143Jm.A02 = quickPerformanceLogger;
        c70143Jm.A01 = 813964788;
        c70143Jm.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c70143Jm;
    }
}
