package com.google.common.base;

import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes2.dex */
public final class Absent extends Optional {
    public static final Absent INSTANCE = new Absent();
    public static final long serialVersionUID = 0;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.base.Optional
    public boolean equals(Object object) {
        return object == this;
    }

    @Override // com.google.common.base.Optional
    public Object get() {
        throw AnonymousClass001.A0P(AnonymousClass000.A00(35));
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        return 2040732332;
    }

    @Override // com.google.common.base.Optional
    public boolean isPresent() {
        return false;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Object mo10or(Object defaultValue) {
        if (defaultValue != null) {
            return defaultValue;
        }
        Preconditions.checkNotNull(defaultValue, "use Optional.orNull() instead of Optional.or(null)");
        throw C0RU.createAndThrow();
    }

    @Override // com.google.common.base.Optional
    public Object orNull() {
        return null;
    }

    @Override // com.google.common.base.Optional
    public String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Object mo9or(Supplier supplier) {
        Object obj = supplier.get();
        Preconditions.checkNotNull(obj, "use Optional.orNull() instead of a Supplier that returns null");
        return obj;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Optional mo8or(Optional secondChoice) {
        Preconditions.checkNotNull(secondChoice);
        return secondChoice;
    }
}
