package p000X;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: X.0PW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0PW {
    public static C0PW A02;
    public final Handler A00;
    public final HandlerThread A01;

    public C0PW() {
        HandlerThread handlerThread = new HandlerThread("MQD_Bg_Executor", 10);
        AbstractC11190Tg.A00(handlerThread);
        this.A01 = handlerThread;
        this.A00 = AnonymousClass001.A0A(handlerThread);
    }
}
