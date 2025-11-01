package p000X;

import android.content.Context;
import android.telecom.TelecomManager;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Method;

/* renamed from: X.8Bo, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Bo {
    public static final void A00(Context context) {
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("RtcSelfManagedConnectionManager", "unregisterPhoneAccounts", null);
        try {
            Object systemService = context.getSystemService("telecom");
            if (systemService == null) {
                throw AnonymousClass001.A0O();
            }
            Method method = TelecomManager.class.getMethod("clearPhoneAccounts", null);
            C24750yX.A0C(method);
            method.invoke((TelecomManager) systemService, null);
        } catch (Exception e) {
            c78333kU.A05("RtcSelfManagedConnectionManager", "Failed to unregister phone accounts", e);
        }
    }

    @NeverInline
    public final synchronized C8CK A01(Context context) {
        C8CK c8ck;
        C24750yX.A0G(context, 0);
        c8ck = C8CK.A04;
        if (c8ck == null) {
            c8ck = new C8CK(context);
            C8CK.A04 = c8ck;
        }
        return c8ck;
    }
}
