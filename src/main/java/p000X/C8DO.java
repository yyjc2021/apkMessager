package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.8DO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DO {
    public List A00;
    public Map A01 = new HashMap();

    public C8DO(C8DN c8dn) {
        ArrayList arrayList = new ArrayList();
        this.A00 = arrayList;
        if (c8dn != null) {
            arrayList.add(Integer.valueOf(c8dn.hashCode()));
        }
    }
}
