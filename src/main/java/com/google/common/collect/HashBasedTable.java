package com.google.common.collect;

import com.google.common.base.Supplier;
import java.io.Serializable;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass272;

/* loaded from: classes8.dex */
public class HashBasedTable extends StandardTable {
    public static final long serialVersionUID = 0;

    public class Factory implements Supplier, Serializable {
        public static final long serialVersionUID = 0;
        public int expectedSize;

        @Override // com.google.common.base.Supplier
        public /* bridge */ /* synthetic */ Object get() {
            return AbstractC22352AkD.A0s(AnonymousClass272.A00(this.expectedSize));
        }
    }
}
