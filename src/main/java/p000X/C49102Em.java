package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2Em */
/* loaded from: classes2.dex */
public final class C49102Em {
    public final String A02;
    public boolean A01 = false;
    public Map A00 = new HashMap();

    public C49102Em(String str) {
        this.A02 = str;
    }

    public String A00() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        int i = 0;
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (i > 0) {
                sbA0k.append(" , ");
            }
            sbA0k.append(AnonymousClass001.A0j(entryA13));
            sbA0k.append(": ");
            sbA0k.append(AnonymousClass001.A0i(entryA13));
            i++;
        }
        return sbA0k.toString();
    }
}
