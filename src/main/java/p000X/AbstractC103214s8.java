package p000X;

import java.util.ArrayList;

/* renamed from: X.4s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC103214s8 {
    public static final int A00(InterfaceC44831L7o interfaceC44831L7o, String str) {
        C24750yX.A0G(interfaceC44831L7o, 0);
        int iA00 = AbstractC103224s9.A00(interfaceC44831L7o, str);
        if (iA00 >= 0) {
            return iA00;
        }
        int columnCount = interfaceC44831L7o.getColumnCount();
        ArrayList arrayListA0u = AnonymousClass001.A0u(columnCount);
        for (int i = 0; i < columnCount; i++) {
            arrayListA0u.add(interfaceC44831L7o.getColumnName(i));
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0y("Column '", str, "' does not exist. Available columns: [", C18O.A0j(", ", arrayListA0u, null), ']'));
    }
}
