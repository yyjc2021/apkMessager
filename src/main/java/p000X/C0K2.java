package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: X.0K2, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0K2 implements C0LY {
    public Handler A00;
    public final Context A01;

    @Override // p000X.C0LY
    public Handler Aav() {
        Handler handler = this.A00;
        if (handler != null) {
            return handler;
        }
        HandlerThread handlerThread = new HandlerThread("Fixie-background-pri", 10);
        AbstractC11190Tg.A00(handlerThread);
        Handler handlerA0A = AnonymousClass001.A0A(handlerThread);
        this.A00 = handlerA0A;
        return handlerA0A;
    }

    public C0K2(Context context) {
        this.A01 = context.getApplicationContext();
    }
}
