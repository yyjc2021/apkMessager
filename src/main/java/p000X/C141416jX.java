package p000X;

import com.facebook.messaging.msys.thread.plugins.platypustoggle.longpresstoggle.ThreadSettingsLongPressToggle;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6jX */
/* loaded from: classes4.dex */
public final class C141416jX {
    public final C141396jV A00;

    public C141416jX(C141396jV c141396jV) {
        this.A00 = c141396jV;
    }

    public void A00() {
        C141406jW c141406jW = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c141406jW.A02;
        c1ye.A05("messaging.threadsettings.threadviewentrypoint.longpresshandler.ThreadSettingsButtonLongPressHandlerSpec", "onLongPress");
        try {
            if (C141406jW.A00(c141406jW)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.msys.thread.platypustoggle.longpresstoggle.ThreadSettingsLongPressToggle", "onLongPress");
                try {
                    try {
                        ThreadSettingsLongPressToggle threadSettingsLongPressToggle = c141406jW.A00;
                        ((GCC) C273418w.A0D(threadSettingsLongPressToggle.A00)).A00(C18N.A0D(), threadSettingsLongPressToggle.A01, true);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A01() {
        C141406jW c141406jW = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c141406jW.A02;
        c1ye.A05("messaging.threadsettings.threadviewentrypoint.longpresshandler.ThreadSettingsButtonLongPressHandlerSpec", "willHandleLongPress");
        try {
            if (!C141406jW.A00(c141406jW)) {
                c1ye.A00();
                return false;
            }
            atomicInteger.getAndIncrement();
            c1ye.A04("messaging.msys.thread.platypustoggle.longpresstoggle.ThreadSettingsLongPressToggle", "willHandleLongPress");
            C18P.A18(c1ye);
            return true;
        } finally {
            c1ye.A00();
        }
    }
}
