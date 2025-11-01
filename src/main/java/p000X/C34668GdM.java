package p000X;

import android.content.Intent;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GdM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34668GdM implements CallerContextable {
    public static final String __redex_internal_original_name = "ChatHeadsThreadKeyParser";

    public static final ThreadKey A00(Intent intent) {
        String strA00 = AbstractC93724aA.A00(73);
        if (intent.hasExtra(strA00)) {
            return (ThreadKey) intent.getParcelableExtra(strA00);
        }
        if (intent.hasExtra("com.facebook.orca.chatheads.EXTRA_THREAD_KEY_STRING")) {
            return ECG.A0T(intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_THREAD_KEY_STRING"));
        }
        String strA002 = AbstractC76793hO.A00(420);
        if (intent.hasExtra(strA002)) {
            return ThreadKey.A0A(intent.getLongExtra(strA002, -1L));
        }
        if (intent.hasExtra("com.facebook.orca.chatheads.EXTRA_OPTIMISTIC_GROUP_THREAD_ID")) {
            return ThreadKey.A0H(intent.getLongExtra("com.facebook.orca.chatheads.EXTRA_OPTIMISTIC_GROUP_THREAD_ID", -1L));
        }
        return null;
    }
}
