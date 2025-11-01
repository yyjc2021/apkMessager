package p000X;

import android.content.Context;

/* renamed from: X.1Hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29111Hr {
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (r1 == null) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized InterfaceC056402f A00(Context context) {
        InterfaceC056402f interfaceC056402f;
        String str;
        C24750yX.A0G(context, 0);
        if (C29101Hq.A01 != null) {
            interfaceC056402f = C29101Hq.A01;
            str = "null cannot be cast to non-null type com.facebook.crudolib.prefs.LightSharedPreferences";
        } else {
            C056102c c056102c = new C056102c(context);
            c056102c.A00 = 1;
            c056102c.A03 = true;
            C29101Hq.A01 = c056102c.A00().A00("secureMessagePrefs");
            interfaceC056402f = C29101Hq.A01;
            str = "null cannot be cast to non-null type com.facebook.crudolib.prefs.LightSharedPreferences";
            if (interfaceC056402f == null) {
                C24750yX.A0K(interfaceC056402f, str);
                throw C0RU.createAndThrow();
            }
        }
        return interfaceC056402f;
    }
}
