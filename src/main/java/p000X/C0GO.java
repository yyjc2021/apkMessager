package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.builders.AbstractMapBuilderEntrySet;

/* renamed from: X.0GO */
/* loaded from: classes.dex */
public final class C0GO<K, V> extends AbstractMapBuilderEntrySet<Map.Entry<K, V>, K, V> {
    public final C0GK A00;

    public boolean containsAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        C0GK c0gk = this.A00;
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!c0gk.A08((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public boolean removeAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.A00.A07();
        return super.removeAll(collection);
    }

    public boolean retainAll(Collection collection) {
        C24750yX.A0G(collection, 0);
        this.A00.A07();
        return super.retainAll(collection);
    }

    public int A01() {
        return this.A00.size();
    }

    public void clear() {
        this.A00.clear();
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        return this.A00.A08(entry);
    }

    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    public Iterator iterator() {
        return new C0GP(this.A00);
    }

    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        C0GK c0gk = this.A00;
        c0gk.A07();
        int iA00 = C0GK.A00(entry.getKey(), c0gk);
        if (iA00 < 0) {
            return false;
        }
        Object[] objArr = c0gk.valuesArray;
        C24750yX.A0F(objArr);
        if (!C24750yX.areEqual(objArr[iA00], entry.getValue())) {
            return false;
        }
        C0GK.A03(c0gk, iA00);
        return true;
    }

    public C0GO(C0GK c0gk) {
        this.A00 = c0gk;
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    public boolean addAll(Collection collection) {
        throw AnonymousClass001.A0p();
    }

    public C0GO() {
    }
}
