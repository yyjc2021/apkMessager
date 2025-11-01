package p000X;

import android.os.Bundle;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import kotlin.jvm.functions.Function0;

/* renamed from: X.CcE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26362CcE {
    public static final GeneratedThemeCreationFragment A00(ThreadKey threadKey, ThreadThemeInfo threadThemeInfo, String str, String str2, Function0 function0, boolean z, boolean z2, boolean z3, boolean z4) {
        GeneratedThemeCreationFragment generatedThemeCreationFragment = new GeneratedThemeCreationFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_key", AbstractC08260Ek.A00(threadKey));
        bundleA0G.putParcelable("current_thread_theme_info", AbstractC08260Ek.A00(threadThemeInfo));
        bundleA0G.putBoolean("is_current_theme_deprecated", z);
        bundleA0G.putBoolean("has_available_ai_generated_theme", z2);
        bundleA0G.putString("prompt_session_id", C18O.A0e());
        bundleA0G.putString("thread_session_id", str);
        bundleA0G.putBoolean("should_also_close_parent_fragment", z3);
        bundleA0G.putBoolean("should_show_selection_toast", z4);
        if (str2 != null) {
            bundleA0G.putString("initial_prompt", str2);
        }
        generatedThemeCreationFragment.setArguments(bundleA0G);
        generatedThemeCreationFragment.A0A = new C26819Ck4(function0);
        return generatedThemeCreationFragment;
    }
}
