package p000X;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OrT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51350OrT extends Handler {
    public long A00;
    public long A01;
    public Function1 A02;

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.A02.invoke(Long.valueOf(this.A01));
        long seconds = this.A00 - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        this.A01 = seconds;
        if (seconds >= 0) {
            sendMessageDelayed(obtainMessage(1), TimeUnit.SECONDS.toMillis(1L));
        }
    }
}
