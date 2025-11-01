package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.3x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC84903x6 {
    public static final C58472je A00() {
        String str;
        C58472je c58472je = new C58472je(75);
        c58472je.A07("is_flipper_enabled", false);
        c58472je.A0A("debug_tooling_metadata_token", null);
        int[] iArr = {0, 1};
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            int i2 = iArr[i];
            List listA0C = AbstractC33121bL.A0C(i2);
            if (listA0C != null) {
                if (i2 == 0) {
                    str = "XMDS";
                } else {
                    if (i2 != 1) {
                        throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                    }
                    str = "FDS";
                }
                C58472je c58472je2 = new C58472je(9);
                c58472je2.A0B("value", listA0C);
                c58472je2.A0A("design_system_name", str);
                arrayList.add(c58472je2);
            }
            i++;
        } while (i < 2);
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        c58472je.A0B("theme_params", arrayList);
        return c58472je;
    }
}
