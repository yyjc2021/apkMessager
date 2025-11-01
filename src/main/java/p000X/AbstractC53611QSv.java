package p000X;

import android.os.Handler;

/* renamed from: X.QSv */
/* loaded from: classes10.dex */
public abstract class AbstractC53611QSv {
    public static void A00(Handler handler, AbstractC52316PkX abstractC52316PkX, InterfaceC55800Rpu interfaceC55800Rpu) {
        if (interfaceC55800Rpu == null) {
            throw AnonymousClass001.A0L("stateCallback cannot be null");
        }
        if (handler == null) {
            throw AnonymousClass001.A0L("handler cannot be null");
        }
        handler.post(new RunnableC54860RQl(abstractC52316PkX, interfaceC55800Rpu));
    }

    public static void A01(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        if (interfaceC55800Rpu == null) {
            throw AnonymousClass001.A0L("stateCallback cannot be null");
        }
        if (handler == null) {
            throw AnonymousClass001.A0L("handler cannot be null");
        }
        handler.post(new RunnableC54767RMl(interfaceC55800Rpu));
    }
}
