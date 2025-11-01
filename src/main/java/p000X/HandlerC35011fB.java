package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.1fB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class HandlerC35011fB extends Handler {
    public final Looper A00;

    public HandlerC35011fB(Looper looper) {
        super(looper);
        this.A00 = Looper.getMainLooper();
    }

    public HandlerC35011fB(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.A00 = Looper.getMainLooper();
    }

    public HandlerC35011fB() {
        this.A00 = Looper.getMainLooper();
    }
}
