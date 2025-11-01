package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.51m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1071451m {
    public final /* synthetic */ C1071251k A00;

    public C1071451m(C1071251k c1071251k) {
        this.A00 = c1071251k;
    }

    public void A00() {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap = this.A00.A04;
        synchronized (linkedHashMap) {
            arrayList = new ArrayList(linkedHashMap.size());
            for (Runnable runnable : linkedHashMap.values()) {
                if (runnable != null) {
                    arrayList.add(runnable);
                }
            }
            linkedHashMap.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
