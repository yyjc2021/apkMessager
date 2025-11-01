package p000X;

import android.os.Bundle;
import com.facebook.messaging.customthreads.threadsettings.picker.ThreadCustomizationPickerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.7Zw */
/* loaded from: classes4.dex */
public final class C157397Zw {
    public static final void A00(C0X0 c0x0, EnumC680338f enumC680338f, ThreadKey threadKey, ThreadCustomization threadCustomization, MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo, String str) {
        if (C0A8.A01(c0x0) && AnonymousClass001.A1U(C272118f.A01(65719))) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable(AbstractC56223RyW.A00(46), threadCustomization);
            bundleA0G.putParcelable("thread_theme_info", threadThemeInfo);
            bundleA0G.putString("picker_type", enumC680338f.name());
            bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, str);
            bundleA0G.putParcelable("color_scheme", migColorScheme);
            bundleA0G.putParcelable("thread_key", threadKey);
            ThreadCustomizationPickerFragment threadCustomizationPickerFragment = new ThreadCustomizationPickerFragment();
            threadCustomizationPickerFragment.setArguments(bundleA0G);
            if (c0x0 != null) {
                threadCustomizationPickerFragment.A0x(c0x0, "m4_thread_customization_picker");
            }
        }
    }
}
