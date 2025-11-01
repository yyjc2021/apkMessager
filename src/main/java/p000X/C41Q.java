package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.41Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C41Q extends Handler {
    public final Looper A00;

    public C41Q(Looper looper) {
        super(looper);
        this.A00 = Looper.getMainLooper();
    }

    public C41Q() {
        this.A00 = Looper.getMainLooper();
    }
}
