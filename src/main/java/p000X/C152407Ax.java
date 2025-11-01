package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.7Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C152407Ax {
    public final Handler A00;
    public final QuickPerformanceLogger A01;

    public C152407Ax(Looper looper, QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 2);
        this.A00 = new Handler(looper);
        this.A01 = quickPerformanceLogger;
    }

    public static final boolean A00() {
        return AbstractC055801y.A01(1900596) || AbstractC055801y.A01(1900598);
    }
}
