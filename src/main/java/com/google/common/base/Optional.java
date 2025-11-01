package com.google.common.base;

import java.io.Serializable;
import p000X.C0RU;

/* loaded from: classes2.dex */
public abstract class Optional implements Serializable {
    public static final long serialVersionUID = 0;

    public static Optional absent() {
        return Absent.INSTANCE;
    }

    public static Optional fromNullable(Object nullableReference) {
        return nullableReference == null ? Absent.INSTANCE : new Present(nullableReference);
    }

    /* renamed from: of */
    public static Optional m407of(Object reference) {
        if (reference != null) {
            return new Present(reference);
        }
        Preconditions.checkNotNull(reference);
        throw C0RU.createAndThrow();
    }

    public abstract boolean equals(Object object);

    public abstract Object get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    /* renamed from: or */
    public abstract Optional mo8or(Optional secondChoice);

    /* renamed from: or */
    public abstract Object mo9or(Supplier supplier);

    /* renamed from: or */
    public abstract Object mo10or(Object defaultValue);

    public abstract Object orNull();

    public abstract String toString();
}
