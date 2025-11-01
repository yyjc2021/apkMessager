package p000X;

import android.os.Bundle;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.CuK */
/* loaded from: classes6.dex */
public final class C27397CuK {
    public final ThemePreviewFragment A00(ThreadKey threadKey, ThreadSummary threadSummary, ThreadThemeInfo threadThemeInfo, ThreadThemeInfo threadThemeInfo2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(threadThemeInfo, 0);
        bundleA0C.putParcelable("thread_theme_info", threadThemeInfo);
        bundleA0C.putParcelable("current_thread_theme_info", threadThemeInfo2);
        bundleA0C.putParcelable("thread_key", threadKey);
        bundleA0C.putParcelable("thread_summary", threadSummary);
        bundleA0C.putBoolean("enable_custom_theme_layout", true);
        bundleA0C.putBoolean("is_current_theme_deprecated", z);
        bundleA0C.putBoolean("is_from_generated_theme_creation", z2);
        bundleA0C.putBoolean("has_available_ai_generated_theme", z3);
        bundleA0C.putBoolean("is_in_account_theme_picker_mode", z4);
        bundleA0C.putString("account_theme_picker_entrypoint", str);
        bundleA0C.putBoolean("is_animated_themes_enabled", z5);
        bundleA0C.putBoolean("should_also_close_parent_fragment", z6);
        bundleA0C.putBoolean("should_show_selection_toast", z7);
        ThemePreviewFragment themePreviewFragment = new ThemePreviewFragment();
        themePreviewFragment.setArguments(bundleA0C);
        return themePreviewFragment;
    }
}
