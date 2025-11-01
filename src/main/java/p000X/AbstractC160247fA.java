package p000X;

import com.google.common.base.Preconditions;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.7fA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC160247fA<K, V> extends AbstractMap<K, V> {
    public Iterator A01() {
        C1284363e c1284363e = (C1284363e) this;
        Iterator itA12 = AnonymousClass001.A12(c1284363e.A01);
        InterfaceC163327kG interfaceC163327kG = c1284363e.A00;
        Preconditions.checkNotNull(interfaceC163327kG);
        return new C62842ss(new C51006OiQ(interfaceC163327kG, 2), itA12, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return new AbstractC50908Ogo<K, V>() { // from class: X.63f
            @Override // p000X.AbstractC50908Ogo
            public Map A00() {
                return this.A00;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return this.A00.A01();
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public abstract int size();
}
