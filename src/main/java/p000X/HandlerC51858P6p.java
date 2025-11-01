package p000X;

import android.os.Message;
import java.lang.Thread;
import kotlin.jvm.functions.Function1;

/* renamed from: X.P6p, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51858P6p extends HandlerC51348OrR {
    public Thread.UncaughtExceptionHandler A00;
    public Function1 A01;
    public Function1 A02;

    public final void A00(int i) {
        super.removeMessages(i);
    }

    public final void A01(Object obj) {
        super.removeMessages(14, obj);
    }

    @Override // p000X.HandlerC51348OrR, android.os.Handler
    public void dispatchMessage(Message message) {
        C24750yX.A0G(message, 0);
        super.dispatchMessage(message);
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        C24750yX.A0G(message, 0);
        return super.sendMessageAtTime(message, j);
    }
}
