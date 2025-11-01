package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.8F9 */
/* loaded from: classes5.dex */
public final class C8F9 {
    public volatile List A00 = Collections.emptyList();

    public synchronized void A00() {
        this.A00 = Collections.emptyList();
    }

    public synchronized boolean A01(Object obj) {
        if (this.A00.contains(obj)) {
            return false;
        }
        ArrayList arrayList = new ArrayList(this.A00.size() + 1);
        arrayList.addAll(this.A00);
        arrayList.add(obj);
        this.A00 = Collections.unmodifiableList(arrayList);
        return true;
    }

    public synchronized boolean A02(Object obj) {
        boolean z;
        z = false;
        if (this.A00.contains(obj)) {
            int size = this.A00.size();
            int i = size - 1;
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int iIndexOf = this.A00.indexOf(obj);
            if (iIndexOf > 0) {
                arrayListA0u.addAll(this.A00.subList(0, iIndexOf));
            }
            z = true;
            if (iIndexOf < i) {
                arrayListA0u.addAll(this.A00.subList(iIndexOf + 1, size));
            }
            this.A00 = Collections.unmodifiableList(arrayListA0u);
        }
        return z;
    }
}
