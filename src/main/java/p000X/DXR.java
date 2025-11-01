package p000X;

import com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class DXR implements InterfaceC30105E8r {
    public WeakReference A00;

    @Override // p000X.InterfaceC30105E8r
    public void C1D() {
        ThemeCustomizationPickerFragment themeCustomizationPickerFragment = (ThemeCustomizationPickerFragment) this.A00.get();
        if (themeCustomizationPickerFragment == null || !themeCustomizationPickerFragment.isAdded()) {
            return;
        }
        themeCustomizationPickerFragment.A10();
        if (themeCustomizationPickerFragment.A02) {
            C273418w.A0G(themeCustomizationPickerFragment.A0I);
            C27713D0y.A00(themeCustomizationPickerFragment.mParentFragment);
        }
    }
}
