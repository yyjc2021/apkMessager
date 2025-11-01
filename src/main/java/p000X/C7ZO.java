package p000X;

import android.os.HandlerThread;
import android.os.Looper;

/* renamed from: X.7ZO */
/* loaded from: classes4.dex */
public final class C7ZO {
    public final Object A03 = new Object();
    public Looper A02 = null;
    public HandlerThread A01 = null;
    public int A00 = 0;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Looper A00() {
        Looper looper;
        synchronized (this.A03) {
            looper = this.A02;
            if (looper == null) {
                if (this.A00 == 0) {
                    boolean z = this.A01 == null;
                    AbstractC116205dI.A06(z);
                    HandlerThread handlerThreadA08 = AbstractC93744aC.A08("ExoPlayer:Playback", -16);
                    this.A01 = handlerThreadA08;
                    handlerThreadA08.start();
                    looper = this.A01.getLooper();
                    this.A02 = looper;
                }
            }
            this.A00++;
        }
        return looper;
    }
}
