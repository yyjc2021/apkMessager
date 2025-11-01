package p000X;

import android.content.Context;

/* renamed from: X.1Uv, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Uv {
    public final synchronized C1Uu A00(Context context) {
        C1Uu c1Uu;
        if (C1Uu.A07 == null) {
            C1Uu.A07 = new C1Uu(context);
            try {
                C1Uu c1Uu2 = C1Uu.A07;
                if (c1Uu2 == null) {
                    C24750yX.A0O("instance");
                    throw C0RU.createAndThrow();
                }
                if (c1Uu2.A00 == null) {
                    C62472sH c62472sH = new C62472sH(c1Uu2, 0);
                    c1Uu2.A00 = c62472sH;
                    c1Uu2.A01.registerDefaultNetworkCallback(c62472sH);
                }
            } catch (Exception e) {
                AbstractC19000nL.A05("NetworkPropertiesMonitor", e, "Failed to register network callback");
            }
        }
        c1Uu = C1Uu.A07;
        if (c1Uu == null) {
            C24750yX.A0O("instance");
            throw C0RU.createAndThrow();
        }
        return c1Uu;
    }
}
