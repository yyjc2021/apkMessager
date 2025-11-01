package p000X;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.Mym, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48294Mym {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public void A00(C48643NDz c48643NDz, String str) {
        List list;
        ConcurrentHashMap concurrentHashMap = this.A00;
        if (concurrentHashMap.contains(str) && (list = (List) concurrentHashMap.get(str)) != null) {
            list.add(c48643NDz);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(c48643NDz);
        concurrentHashMap.put(str, copyOnWriteArrayList);
    }
}
