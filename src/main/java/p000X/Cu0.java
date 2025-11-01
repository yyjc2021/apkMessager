package p000X;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final class Cu0 {
    public final void A00(C2ON c2on, InterfaceC875145m interfaceC875145m, EnumC25885CIf enumC25885CIf, String str, String str2, boolean z) {
        C18O.A1M(interfaceC875145m, 0, str2);
        B5X b5x = new B5X();
        Bundle bundleA0G = C18N.A0G();
        if (c2on != null) {
            bundleA0G.putSerializable("AiBotProfileEditableDetailsFragment.entry_point", c2on);
        }
        bundleA0G.putSerializable("AiBotProfileEditableDetailsFragment.creation_mode", enumC25885CIf);
        bundleA0G.putString("AiBotProfileEditableDetailsFragment.description", str);
        bundleA0G.putString("AiBotProfileEditableDetailsFragment.persona_id", str2);
        bundleA0G.putBoolean("AiBotProfileEditableDetailsFragment.open_profile_image_editor", z);
        b5x.setArguments(bundleA0G);
        AbstractC22352AkD.A18(b5x, interfaceC875145m, B5X.__redex_internal_original_name);
    }
}
