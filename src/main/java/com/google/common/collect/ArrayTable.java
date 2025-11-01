package com.google.common.collect;

import java.io.Serializable;
import p000X.AbstractC41802Jnr;
import p000X.C39331InB;

/* loaded from: classes8.dex */
public final class ArrayTable extends AbstractC41802Jnr implements Serializable {
    public static final long serialVersionUID = 0;
    public transient C39331InB A00;
    public Object[][] array;
    public ImmutableMap columnKeyToIndex;
    public ImmutableList columnList;
    public ImmutableMap rowKeyToIndex;
    public ImmutableList rowList;

    @Override // p000X.AbstractC41802Jnr
    public Object A02(Object rowKey, Object columnKey) {
        Number number = (Number) this.rowKeyToIndex.get(rowKey);
        Number number2 = (Number) this.columnKeyToIndex.get(columnKey);
        if (number == null || number2 == null) {
            return null;
        }
        int iIntValue = number.intValue();
        int iIntValue2 = number2.intValue();
        return AbstractC41802Jnr.A00(this, iIntValue, iIntValue2)[iIntValue2];
    }
}
