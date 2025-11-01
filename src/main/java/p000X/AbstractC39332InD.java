package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.InD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39332InD<K, V> extends AbstractC160247fA<K, V> {
    public ImmutableMap A00;

    @Override // p000X.AbstractC160247fA
    public Iterator A01() {
        return new C39328In6(this, size());
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return this.A00.containsKey(key);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Number number = (Number) this.A00.get(key);
        if (number == null) {
            return null;
        }
        int iIntValue = number.intValue();
        if (this instanceof C39331InB) {
            return new C39330InA(((C39331InB) this).A00, iIntValue);
        }
        C39330InA c39330InA = (C39330InA) this;
        return AbstractC41802Jnr.A00(c39330InA.A01, c39330InA.A00, iIntValue)[iIntValue];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.A00.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        ImmutableMap immutableMap = this.A00;
        Number number = (Number) immutableMap.get(key);
        if (number == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(this instanceof C39331InB ? "Row" : "Column");
            sbA0k.append(" ");
            sbA0k.append(key);
            sbA0k.append(" not in ");
            sbA0k.append(immutableMap.keySet());
            throw C18O.A0R(sbA0k);
        }
        int iIntValue = number.intValue();
        if (this instanceof C39331InB) {
            throw AnonymousClass001.A0p();
        }
        C39330InA c39330InA = (C39330InA) this;
        Object[] objArrA00 = AbstractC41802Jnr.A00(c39330InA.A01, c39330InA.A00, iIntValue);
        Object obj = objArrA00[iIntValue];
        objArrA00[iIntValue] = value;
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AbstractC160247fA, java.util.AbstractMap, java.util.Map
    public int size() {
        return this.A00.size();
    }
}
