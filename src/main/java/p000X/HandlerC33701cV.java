package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.1cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class HandlerC33701cV extends Handler {
    public final Looper A00;

    public HandlerC33701cV(Looper looper) {
        super(looper);
        this.A00 = Looper.getMainLooper();
    }

    public HandlerC33701cV(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.A00 = Looper.getMainLooper();
    }

    public HandlerC33701cV() {
        this.A00 = Looper.getMainLooper();
    }
}
