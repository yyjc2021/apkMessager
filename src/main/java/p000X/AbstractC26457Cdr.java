package p000X;

import com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment;
import com.facebook.xapp.messaging.composer.theme.customization.model.ThemeCustomizationPickerParams;

/* renamed from: X.Cdr */
/* loaded from: classes6.dex */
public abstract class AbstractC26457Cdr {
    public static final ThemeCustomizationPickerFragment A00(ThemeCustomizationPickerParams themeCustomizationPickerParams, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        ThemeCustomizationPickerFragment themeCustomizationPickerFragment = new ThemeCustomizationPickerFragment();
        themeCustomizationPickerFragment.setArguments(AbstractC071909t.A00(C18N.A17("args_picker_params_model", themeCustomizationPickerParams), AbstractC22357AkI.A13("is_generated_theme_creation_enabled", z), AbstractC22357AkI.A13("is_in_account_theme_picker_mode", z2), C18N.A17("account_theme_picker_entry_point", str), AbstractC22357AkI.A13("should_finish_activity_on_dismiss", z3), C18N.A17("thread_session_id", str2), AbstractC22357AkI.A13("is_generated_theme_fetch_enabled", z4), AbstractC22357AkI.A13("hide_title_bar_and_background", z5), AbstractC22357AkI.A13("should_also_close_parent_fragment", z6), AbstractC22357AkI.A13("should_show_selection_toast", z7)));
        return themeCustomizationPickerFragment;
    }
}
