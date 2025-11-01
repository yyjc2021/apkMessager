package p000X;

import android.os.Bundle;
import java.util.List;

/* renamed from: X.CuB */
/* loaded from: classes6.dex */
public final class C27388CuB {
    public final void A00(InterfaceC875145m interfaceC875145m, C4CP c4cp, Long l, Long l2, String str, List list) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC875145m, 1);
        bundleA0C.putString("community_creation_fragment_entry_point", str);
        bundleA0C.putParcelable("community_template", null);
        bundleA0C.putStringArray("community_topics", list != null ? C18N.A1b(list, 0) : null);
        if (l != null) {
            bundleA0C.putLong("community_creation_fragment_upgraded_from_group_thread_id", l.longValue());
        }
        if (l2 != null) {
            bundleA0C.putLong("deprecated_community_id", l2.longValue());
        }
        C23339B4j c23339B4j = new C23339B4j();
        c23339B4j.setArguments(bundleA0C);
        AbstractC22352AkD.A17(c23339B4j, interfaceC875145m, C23339B4j.__redex_internal_original_name);
        c23339B4j.A04 = c4cp;
    }
}
