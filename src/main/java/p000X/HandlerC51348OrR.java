package p000X;

import android.os.Handler;
import android.os.Message;
import java.lang.Thread;

/* renamed from: X.OrR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class HandlerC51348OrR extends Handler {
    public Thread.UncaughtExceptionHandler A00;

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        C24750yX.A0G(message, 0);
        try {
            super.dispatchMessage(message);
        } catch (Exception e) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.A00;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), e);
            }
        }
    }
}
