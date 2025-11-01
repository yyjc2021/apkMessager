package p000X;

import android.content.Context;

/* renamed from: X.11I, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C11I {
    public static boolean A00(Context context) {
        if (context == null) {
            return false;
        }
        return AbstractC07930Cw.A00(context.getApplicationContext(), C07870Cq.A00, C0RG.A15).getBoolean("fbns_secure_auth", false);
    }
}
