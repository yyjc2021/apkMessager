package com.google.common.collect;

import com.facebook.base.activity.DeliverOnNewIntentWhenFinishing;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Map;
import p000X.AbstractC41802Jnr;

/* loaded from: classes8.dex */
public abstract class StandardTable extends AbstractC41802Jnr implements Serializable {
    public static final long serialVersionUID = 0;
    public transient Map A00;
    public Map backingMap;
    public Supplier factory;

    @Override // p000X.AbstractC41802Jnr
    public Object A02(Object rowKey, Object columnKey) {
        if (rowKey != null) {
            return super.A02(rowKey, DeliverOnNewIntentWhenFinishing.class);
        }
        return null;
    }
}
