package p000X;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: X.1v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43191v1 {
    public final InterfaceC09790Ms A01 = new C0KE(10);
    public final C0SJ A00 = new C0SJ(0);
    public final ArrayList A02 = new ArrayList();
    public final HashSet A03 = new HashSet();

    public static void A00(C43191v1 c43191v1, Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw AnonymousClass001.A0T("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        AbstractList abstractList = (AbstractList) c43191v1.A00.get(obj);
        if (abstractList != null) {
            int size = abstractList.size();
            for (int i = 0; i < size; i++) {
                A00(c43191v1, abstractList.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }
}
