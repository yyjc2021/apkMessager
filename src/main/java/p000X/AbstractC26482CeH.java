package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.quicksnap.QuicksnapActivity;

/* renamed from: X.CeH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26482CeH {
    public static final Intent A00(Context context, String str, String str2, boolean z) {
        Intent intentA0E = C18N.A0E(context, QuicksnapActivity.class);
        intentA0E.putExtra("quicksnap_id", str);
        intentA0E.putExtra("quicksnap_bucket_id", str2);
        intentA0E.putExtra("open_creation", z);
        return intentA0E;
    }
}
