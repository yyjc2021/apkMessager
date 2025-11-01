package com.google.common.collect;

import com.google.common.base.Supplier;
import java.io.Serializable;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class MultimapBuilder$ArrayListSupplier implements Supplier, Serializable {
    public int expectedValuesPerKey;

    @Override // com.google.common.base.Supplier
    public /* bridge */ /* synthetic */ Object get() {
        return AnonymousClass001.A0u(this.expectedValuesPerKey);
    }
}
