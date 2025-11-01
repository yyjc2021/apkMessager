package p000X;

import android.os.Handler;

/* loaded from: classes10.dex */
public abstract class QSe {
    public static void A00(Handler handler, InterfaceC22086AfT interfaceC22086AfT) {
        if (interfaceC22086AfT == null) {
            throw AnonymousClass001.A0L("stateCallback cannot be null");
        }
        if (handler == null) {
            throw AnonymousClass001.A0L("handler cannot be null");
        }
        handler.post(new RunnableC54735RLf(interfaceC22086AfT));
    }

    public static void A01(Handler handler, InterfaceC22086AfT interfaceC22086AfT, Throwable th) {
        if (interfaceC22086AfT == null) {
            throw AnonymousClass001.A0L("stateCallback cannot be null");
        }
        if (handler == null) {
            throw AnonymousClass001.A0L("handler cannot be null");
        }
        handler.post(new RQ7(interfaceC22086AfT, th));
    }
}
