package com.google.common.base;

import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes2.dex */
public final class Present extends Optional {
    public static final long serialVersionUID = 0;
    public final Object reference;

    public Present(Object reference) {
        this.reference = reference;
    }

    @Override // com.google.common.base.Optional
    public boolean equals(Object object) {
        if (object instanceof Present) {
            return this.reference.equals(((Present) object).reference);
        }
        return false;
    }

    @Override // com.google.common.base.Optional
    public Object get() {
        return this.reference;
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.Optional
    public boolean isPresent() {
        return true;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Object mo10or(Object defaultValue) {
        if (defaultValue != null) {
            return this.reference;
        }
        Preconditions.checkNotNull(defaultValue, "use Optional.orNull() instead of Optional.or(null)");
        throw C0RU.createAndThrow();
    }

    @Override // com.google.common.base.Optional
    public Object orNull() {
        return this.reference;
    }

    @Override // com.google.common.base.Optional
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(102));
        sbA0k.append(this.reference);
        return AnonymousClass001.A0e(")", sbA0k);
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Object mo9or(Supplier supplier) {
        Preconditions.checkNotNull(supplier);
        return this.reference;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: or */
    public Optional mo8or(Optional secondChoice) {
        Preconditions.checkNotNull(secondChoice);
        return this;
    }
}
