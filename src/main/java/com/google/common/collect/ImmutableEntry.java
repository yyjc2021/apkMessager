package com.google.common.collect;

import java.io.Serializable;
import p000X.AbstractC882449f;

/* loaded from: classes2.dex */
public class ImmutableEntry extends AbstractC882449f implements Serializable {
    public static final long serialVersionUID = 0;
    public final Object key;
    public final Object value;

    public ImmutableEntry(Object key, Object value) {
        this.key = key;
        this.value = value;
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public final Object getKey() {
        return this.key;
    }

    @Override // p000X.AbstractC882449f, java.util.Map.Entry
    public final Object getValue() {
        return this.value;
    }
}
