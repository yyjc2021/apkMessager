package p000X;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class D0U {
    public static final void A00(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(str));
        intent.setFlags(268435456);
        AbstractC10200Or.A09(context, intent);
    }
}
