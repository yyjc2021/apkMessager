package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.xapp.messaging.threadpre.events.events.common.PRELoggingEvent;

/* renamed from: X.25W */
/* loaded from: classes2.dex */
public abstract class C25W {
    public static InterfaceC875945w A00;

    public static final void A00(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 1);
        if (A00 == null) {
            A00 = new C1Oe(new C25X(fbUserSession));
        }
    }

    public static final void A01(C140056gy c140056gy, PRELoggingEvent pRELoggingEvent) {
        if (A00 != null) {
            pRELoggingEvent.A00 = AwakeTimeSinceBootClock.INSTANCE.now();
            pRELoggingEvent.A01 = c140056gy;
            InterfaceC875945w interfaceC875945w = A00;
            if (interfaceC875945w == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC875945w.Cjl(pRELoggingEvent);
        }
    }

    public static final void A02(PRELoggingEvent pRELoggingEvent) {
        A01(null, pRELoggingEvent);
    }
}
