package p000X;

import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.57T, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57T implements C4EZ {
    public HashMap A00;

    public static C57T A00(C57T c57t, C57T c57t2) {
        HashMap map;
        HashMap map2;
        if (c57t == null || (map = c57t.A00) == null || map.isEmpty()) {
            return c57t2;
        }
        if (c57t2 == null || (map2 = c57t2.A00) == null || map2.isEmpty()) {
            return c57t;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA11 = AnonymousClass001.A11(map2);
        while (itA11.hasNext()) {
            Annotation annotation = (Annotation) itA11.next();
            mapA0w.put(annotation.annotationType(), annotation);
        }
        Iterator itA112 = AnonymousClass001.A11(c57t.A00);
        while (itA112.hasNext()) {
            Annotation annotation2 = (Annotation) itA112.next();
            mapA0w.put(annotation2.annotationType(), annotation2);
        }
        C57T c57t3 = new C57T();
        c57t3.A00 = mapA0w;
        return c57t3;
    }

    @Override // p000X.C4EZ
    public Annotation AWQ(Class cls) {
        HashMap map = this.A00;
        if (map == null) {
            return null;
        }
        return (Annotation) map.get(cls);
    }

    @Override // p000X.C4EZ
    public boolean BRe(Class[] clsArr) {
        if (this.A00 == null) {
            return false;
        }
        int i = 0;
        while (!this.A00.containsKey(clsArr[i])) {
            i++;
            if (i >= 8) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.C4EZ
    public int size() {
        HashMap map = this.A00;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public String toString() {
        HashMap map = this.A00;
        return map == null ? "[null]" : map.toString();
    }
}
