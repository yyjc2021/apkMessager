package p000X;

import android.os.MessageQueue;

/* renamed from: X.4CV, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4CV implements MessageQueue.IdleHandler {
    public final String A00;

    public C4CV(String str) {
        this.A00 = str;
    }

    public abstract boolean A00();

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        try {
            return A00();
        } catch (Throwable th) {
            C18960nH.A0S(this.A00, th, "Failure in IdleHandler");
            throw th;
        }
    }
}
