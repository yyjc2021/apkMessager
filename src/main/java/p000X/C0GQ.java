package p000X;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: X.0GQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0GQ implements Map.Entry, C16G {
    public final int A00;
    public final C0GK A01;
    public final int A02;

    private final void A00() {
        C0GK c0gk = this.A01;
        C0GK c0gk2 = C0GK.A00;
        if (c0gk.modCount != this.A00) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return C24750yX.areEqual(entry.getKey(), getKey()) && C24750yX.areEqual(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        C0GK c0gk = this.A01;
        C0GK c0gk2 = C0GK.A00;
        if (c0gk.modCount != this.A00) {
            A00();
        }
        return c0gk.keysArray[this.A02];
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        C0GK c0gk = this.A01;
        C0GK c0gk2 = C0GK.A00;
        if (c0gk.modCount != this.A00) {
            A00();
        }
        Object[] objArr = c0gk.valuesArray;
        if (objArr != null) {
            return objArr[this.A02];
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public C0GQ(C0GK c0gk, int i) {
        this.A01 = c0gk;
        this.A02 = i;
        C0GK c0gk2 = C0GK.A00;
        this.A00 = c0gk.modCount;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int iA03 = AnonymousClass001.A03(getKey());
        Object value = getValue();
        return iA03 ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        A00();
        C0GK c0gk = this.A01;
        c0gk.A07();
        Object[] objArr = c0gk.valuesArray;
        if (objArr == null) {
            objArr = new Object[c0gk.keysArray.length];
            c0gk.valuesArray = objArr;
        }
        int i = this.A02;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(getKey());
        sbA0k.append('=');
        return AnonymousClass001.A0b(getValue(), sbA0k);
    }
}
