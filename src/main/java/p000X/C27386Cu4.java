package p000X;

import android.os.Bundle;
import java.util.List;

/* renamed from: X.Cu4 */
/* loaded from: classes6.dex */
public final class C27386Cu4 {
    public final void A00(InterfaceC875145m interfaceC875145m, List list, int i) {
        C24750yX.A0G(interfaceC875145m, 2);
        C23355B5b c23355B5b = new C23355B5b();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelableArrayList("AiPageCustomCommandFragment.custom_commands", AnonymousClass001.A0v(list));
        bundleA0G.putInt("AiPageCustomCommandFragment.subtitle_string_res", i);
        c23355B5b.setArguments(bundleA0G);
        AbstractC22352AkD.A18(c23355B5b, interfaceC875145m, C23355B5b.__redex_internal_original_name);
    }
}
