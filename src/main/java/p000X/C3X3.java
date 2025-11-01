package p000X;

import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.XplatServiceDelegate;

/* renamed from: X.3X3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3X3 implements Runnable {
    public static final String __redex_internal_original_name = "XplatServiceDelegate$notifyConfigChanged$1";
    public final /* synthetic */ XplatServiceDelegate A00;

    public C3X3(XplatServiceDelegate xplatServiceDelegate) {
        this.A00 = xplatServiceDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        XplatServiceDelegate xplatServiceDelegate = this.A00;
        ConnectionConfig connectionConfigA0M = xplatServiceDelegate.A0M(false);
        C2NU c2nu = XplatServiceDelegate.A04;
        if (AbstractC57972ih.A00(connectionConfigA0M, c2nu.A00)) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Config changed to ");
        sbA0k.append(connectionConfigA0M);
        sbA0k.append(" from ");
        C18960nH.A0F("MqttXplatService", AnonymousClass001.A0b(c2nu.A00, sbA0k));
        c2nu.A00 = connectionConfigA0M;
        XplatServiceDelegate.A00(xplatServiceDelegate);
        XplatServiceDelegate.A01.A02(new RunnableC50922Na(connectionConfigA0M, xplatServiceDelegate));
    }
}
