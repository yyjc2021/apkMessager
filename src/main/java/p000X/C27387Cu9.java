package p000X;

import android.os.Bundle;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Cu9 */
/* loaded from: classes6.dex */
public final class C27387Cu9 {
    public final void A00(InterfaceC875145m interfaceC875145m, CJM cjm, ImmutableList immutableList, String str) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(immutableList, 4);
        bundleA0C.putString("initial_emoji", str);
        bundleA0C.putIntArray("initial_gradient_colors", AbstractC12100Xa.A18(immutableList));
        bundleA0C.putSerializable("arg_creation_chat_type", cjm);
        C23350B4w c23350B4w = new C23350B4w();
        c23350B4w.setArguments(bundleA0C);
        interfaceC875145m.DA5(c23350B4w, C23350B4w.__redex_internal_original_name);
    }
}
