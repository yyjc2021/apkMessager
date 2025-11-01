package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Fhc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33001Fhc {
    public static ImmutableList A00(Collection collection) {
        if (collection == null) {
            return null;
        }
        Iterator it = collection.iterator();
        if (it == null) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null) {
                builderA0x.add(next);
            }
        }
        return builderA0x.build();
    }
}
