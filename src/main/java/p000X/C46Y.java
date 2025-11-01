package p000X;

import java.util.Set;

/* renamed from: X.46Y, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C46Y<E> extends C44M<E> implements Set<E> {
    public abstract Set A03();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        return object == this || A03().equals(object);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return A03().hashCode();
    }
}
