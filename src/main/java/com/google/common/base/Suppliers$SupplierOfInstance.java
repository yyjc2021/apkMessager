package com.google.common.base;

import java.io.Serializable;
import java.util.Arrays;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public class Suppliers$SupplierOfInstance implements Supplier, Serializable {
    public static final long serialVersionUID = 0;
    public final Object instance;

    public Suppliers$SupplierOfInstance(Object instance) {
        this.instance = instance;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Suppliers$SupplierOfInstance) {
            return Objects.equal(this.instance, ((Suppliers$SupplierOfInstance) obj).instance);
        }
        return false;
    }

    @Override // com.google.common.base.Supplier
    public Object get() {
        return this.instance;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.instance});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC44809L6o.A00(274));
        sbA0k.append(this.instance);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
