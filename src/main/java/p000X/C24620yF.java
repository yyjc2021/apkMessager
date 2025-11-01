package p000X;

import android.app.Application;
import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24620yF {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BackgroundStartupDetector A00(Application application, boolean z, boolean z2) {
        int i;
        C24750yX.A0G(application, 0);
        if (BackgroundStartupDetector.backgroundStartupDetector != null) {
            return BackgroundStartupDetector.backgroundStartupDetector;
        }
        Looper mainLooper = application.getMainLooper();
        if (Build.VERSION.SDK_INT >= 34) {
            i = z2 ? 2 : 1;
        }
        if (mainLooper == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        final BackgroundStartupDetector backgroundStartupDetector = new BackgroundStartupDetector(mainLooper, i);
        BackgroundStartupDetector.backgroundStartupDetector = backgroundStartupDetector;
        application.registerActivityLifecycleCallbacks(backgroundStartupDetector.activityLifecycleCallbacks);
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        BackgroundStartupDetector.tag = c17890lFA00.A05() ? "BackgroundStartupDetector" : AbstractC10760Rg.A0b("BackgroundStartupDetector", c17890lFA00.A04(), '/');
        if (z) {
            backgroundStartupDetector.handler.getLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.0yE
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    backgroundStartupDetector.handleColdStartQueueDrained();
                    return false;
                }
            });
            return backgroundStartupDetector;
        }
        backgroundStartupDetector.handler.sendEmptyMessage(BackgroundStartupDetector.COLDSTART_QUEUE_DRAINED);
        return backgroundStartupDetector;
    }

    public static final boolean A02(int i) {
        return i == 3 || i == 4;
    }

    public final void A04(C0KI c0ki) {
        int i;
        C24750yX.A0G(c0ki, 0);
        synchronized (BackgroundStartupDetector.class) {
            i = BackgroundStartupDetector._coldStartMode;
            if (i == 0) {
                BackgroundStartupDetector.getColdStartModeCallbacks.add(c0ki);
            }
        }
        if (i != 0) {
            c0ki.Bw7(i, A02(i));
        }
    }

    public final void A05(C0KG c0kg) {
        C24750yX.A0G(c0kg, 0);
        if (BackgroundStartupDetector.isBackgroundListener != null) {
            throw AnonymousClass001.A0q("Only one listener is supported at this time.");
        }
        BackgroundStartupDetector.isBackgroundListener = c0kg;
        c0kg.CAA(A07());
    }

    public final void A06(InterfaceC19400o0 interfaceC19400o0) {
        C24750yX.A0G(interfaceC19400o0, 0);
        BackgroundStartupDetector.listeners.add(interfaceC19400o0);
        interfaceC19400o0.Bw9(BackgroundStartupDetector._coldStartMode, A02(BackgroundStartupDetector._coldStartMode));
        interfaceC19400o0.CA9(Boolean.valueOf(A07()));
    }

    public final boolean A07() {
        Boolean bool = true;
        return bool.equals(BackgroundStartupDetector.isBackgroundState);
    }

    public static final void A01(boolean z) {
        Boolean bool = BackgroundStartupDetector.isBackgroundState;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (C24750yX.areEqual(bool, boolValueOf)) {
            return;
        }
        C18960nH.A0O(BackgroundStartupDetector.tag, "bgMode=%s", z ? "BACKGROUND" : "FOREGROUND");
        BackgroundStartupDetector.isBackgroundState = boolValueOf;
        C0KG c0kg = BackgroundStartupDetector.isBackgroundListener;
        if (c0kg != null) {
            c0kg.CAA(BackgroundStartupDetector.Companion.A07());
        }
        InterfaceC19400o0 interfaceC19400o0 = BackgroundStartupDetector.reliabilityListener;
        if (interfaceC19400o0 != null) {
            interfaceC19400o0.CA9(BackgroundStartupDetector.isBackgroundState);
        }
        Iterator it = BackgroundStartupDetector.listeners.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            ((InterfaceC19400o0) it.next()).CA9(BackgroundStartupDetector.isBackgroundState);
        }
    }

    public final void A03(int i) {
        ArrayList arrayList;
        AbstractC11170Te.A02("BackgroundStartupDetector.setColdStartMode", 366254287);
        try {
            synchronized (BackgroundStartupDetector.class) {
                BackgroundStartupDetector._coldStartMode = i;
                C18960nH.A0O(BackgroundStartupDetector.tag, "coldStartMode=%s", i != 1 ? i != 2 ? i != 3 ? "PROBABLY_FOREGROUND" : "DEFINITELY_FOREGROUND" : "PROBABLY_BACKGROUND" : "DEFINITELY_BACKGROUND");
                arrayList = BackgroundStartupDetector.getColdStartModeCallbacks;
                BackgroundStartupDetector.getColdStartModeCallbacks = AnonymousClass001.A0t();
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    Object next = it.next();
                    C24750yX.A0C(next);
                    ((C0KI) next).Bw7(i, A02(i));
                }
            }
            InterfaceC19400o0 interfaceC19400o0 = BackgroundStartupDetector.reliabilityListener;
            if (interfaceC19400o0 != null) {
                interfaceC19400o0.Bw9(i, A02(i));
            }
            Iterator it2 = BackgroundStartupDetector.listeners.iterator();
            C24750yX.A0C(it2);
            while (it2.hasNext()) {
                ((InterfaceC19400o0) it2.next()).Bw9(i, A02(i));
            }
            AbstractC11170Te.A00(-134523289);
        } catch (Throwable th) {
            AbstractC11170Te.A00(-838296411);
            throw th;
        }
    }
}
