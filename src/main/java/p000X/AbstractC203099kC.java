package p000X;

import android.os.Bundle;

/* renamed from: X.9kC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203099kC {
    public static final C9HS A00(Bundle bundle) {
        String string;
        Bundle bundle2 = bundle.getBundle("multi_call_bundle");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string2 = bundle.getString("multi_call_local_call_id");
        if (string2 == null || (string = bundle.getString("multi_call_ongoing_call_local_call_id")) == null) {
            return null;
        }
        return new C9HS(string2, string, bundle.getBoolean("multi_call_is_video", false), bundle.getBoolean("multi_call_auto_answer", false));
    }
}
