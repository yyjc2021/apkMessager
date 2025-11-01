package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public abstract class FiV {
    public static final void A00(Context context, Intent intent, ThreadKey threadKey, String str, String str2) {
        intent.putExtra(C34354GJp.A01, str);
        C24750yX.A0F(context);
        Activity activityA00 = C0A0.A00(context);
        intent.setFlags(268435456);
        if (activityA00 != null || threadKey == null) {
            return;
        }
        intent.putExtra("com.facebook.orca.chatheads.EXTRA_THREAD_KEY_STRING", threadKey.toString());
        intent.putExtra(AnonymousClass000.A00(9), str2);
    }
}
