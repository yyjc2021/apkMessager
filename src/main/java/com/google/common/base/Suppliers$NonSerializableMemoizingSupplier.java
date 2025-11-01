package com.google.common.base;

import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public class Suppliers$NonSerializableMemoizingSupplier implements Supplier {
    public static final Supplier SUCCESSFULLY_COMPUTED = new Supplier() { // from class: com.google.common.base.Suppliers$NonSerializableMemoizingSupplier$$ExternalSyntheticLambda0
        @Override // com.google.common.base.Supplier
        public final Object get() {
            throw new IllegalStateException();
        }
    };
    public volatile Supplier delegate;
    public final Object lock = new Object();
    public Object value;

    public Suppliers$NonSerializableMemoizingSupplier(Supplier delegate) {
        this.delegate = delegate;
    }

    @Override // com.google.common.base.Supplier
    public Object get() {
        Supplier supplier = this.delegate;
        Supplier supplier2 = SUCCESSFULLY_COMPUTED;
        if (supplier != supplier2) {
            synchronized (this.lock) {
                if (this.delegate != supplier2) {
                    Object obj = this.delegate.get();
                    this.value = obj;
                    this.delegate = supplier2;
                    return obj;
                }
            }
        }
        return this.value;
    }

    public String toString() {
        Object objA0e = this.delegate;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Suppliers.memoize(");
        if (objA0e == SUCCESSFULLY_COMPUTED) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("<supplier that returned ");
            sbA0k2.append(this.value);
            objA0e = AnonymousClass001.A0e(">", sbA0k2);
        }
        sbA0k.append(objA0e);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
