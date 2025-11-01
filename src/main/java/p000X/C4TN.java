package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.neue.nux.NeueNuxActivity;

/* renamed from: X.4TN, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4TN {
    public static Intent A00(Context context, String str) {
        Intent intentA0E = C18N.A0E(context, NeueNuxActivity.class);
        intentA0E.setFlags(131072);
        intentA0E.putExtra("flow_param", str);
        return intentA0E;
    }
}
