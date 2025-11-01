package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.1th */
/* loaded from: classes2.dex */
public final class C42431th {
    public InterfaceC76673fl A00;

    public static void A00(InterfaceC12540aG interfaceC12540aG, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, boolean z, boolean z2) {
        if (immutableList.isEmpty() && immutableList2.isEmpty() && !z2) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "zero_feature_check_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("component_name", str);
            c62112rgA0A.A7f("component_type", str2);
            c62112rgA0A.A5N(AbstractC93724aA.A00(155), Boolean.valueOf(z));
            c62112rgA0A.A7u("gk_list", immutableList);
            c62112rgA0A.A7u("qe_list", immutableList2);
            c62112rgA0A.Beo();
        }
    }
}
