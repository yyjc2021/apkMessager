package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;

/* renamed from: X.CgP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26600CgP {
    public static final GeneratedStickersSearchFragment A00(ThreadKey threadKey, String str, String str2, boolean z) {
        GeneratedStickersSearchFragment generatedStickersSearchFragment = new GeneratedStickersSearchFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_key", AbstractC08260Ek.A00(threadKey));
        bundleA0G.putBoolean("show_animated_hints", z);
        bundleA0G.putString("prompt_session_id", C18O.A0e());
        bundleA0G.putString("thread_session_id", str);
        if (str2 != null) {
            bundleA0G.putString("initial_prompt", str2);
        }
        generatedStickersSearchFragment.setArguments(bundleA0G);
        return generatedStickersSearchFragment;
    }
}
