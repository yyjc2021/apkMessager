package p000X;

import android.os.Handler;
import android.os.Looper;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S2y extends Handler {
    public Looper A00 = Looper.getMainLooper();

    public S2y() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
