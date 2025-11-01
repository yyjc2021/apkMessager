package com.google.common.base;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p000X.C0RU;

/* loaded from: classes3.dex */
public abstract class Enums {
    public static final Map enumConstantCache = new WeakHashMap();

    public static Optional getIfPresent(Class cls, String str) {
        Map map;
        if (str == null) {
            Preconditions.checkNotNull(str);
            throw C0RU.createAndThrow();
        }
        Map map2 = enumConstantCache;
        synchronized (map2) {
            Map map3 = (Map) map2.get(cls);
            map = map3;
            if (map3 == null) {
                HashMap map4 = new HashMap();
                Iterator it = EnumSet.allOf(cls).iterator();
                while (it.hasNext()) {
                    Enum r2 = (Enum) it.next();
                    map4.put(r2.name(), new WeakReference(r2));
                }
                map2.put(cls, map4);
                map = map4;
            }
        }
        Reference reference = (Reference) map.get(str);
        return reference == null ? Absent.INSTANCE : Optional.fromNullable(cls.cast(reference.get()));
    }
}
