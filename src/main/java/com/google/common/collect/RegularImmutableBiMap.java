package com.google.common.collect;

import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.C0RU;
import p000X.C142876mC;
import p000X.InterfaceC83633uU;

/* loaded from: classes5.dex */
public final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    public static final RegularImmutableBiMap A05 = new RegularImmutableBiMap();
    public final transient RegularImmutableBiMap A00;
    public final transient Object[] A01;
    public final transient int A02;
    public final transient int A03;
    public final transient Object A04;

    public RegularImmutableBiMap(Object[] alternatingKeysAndValues, int size) {
        this.A01 = alternatingKeysAndValues;
        this.A03 = size;
        this.A02 = 0;
        int iA00 = size >= 2 ? ImmutableSet.A00(size) : 0;
        Object objA02 = RegularImmutableMap.A02(alternatingKeysAndValues, size, iA00, 0);
        if (!(objA02 instanceof Object[])) {
            this.A04 = objA02;
            objA02 = RegularImmutableMap.A02(alternatingKeysAndValues, size, iA00, 1);
            if (!(objA02 instanceof Object[])) {
                this.A00 = new RegularImmutableBiMap(this, objA02, alternatingKeysAndValues, size);
                return;
            }
        }
        throw ((C142876mC) ((Object[]) objA02)[2]).A00();
    }

    public RegularImmutableBiMap A00() {
        return this.A00;
    }

    @Override // p000X.InterfaceC83633uU
    public /* bridge */ /* synthetic */ InterfaceC83633uU BUa() {
        throw C0RU.createAndThrow();
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        return new RegularImmutableMap.EntrySet(this, this.A01, this.A02, this.A03);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        return new RegularImmutableMap.KeySet(new RegularImmutableMap.KeysOrValuesAsList(this.A01, this.A02, this.A03), this);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object key) {
        Object objA01 = RegularImmutableMap.A01(this.A04, key, this.A01, this.A03, this.A02);
        if (objA01 == null) {
            return null;
        }
        return objA01;
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.A03;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new ImmutableBiMap.SerializedForm(this);
    }

    public RegularImmutableBiMap(RegularImmutableBiMap valueHashTable, Object alternatingKeysAndValues, Object[] size, int inverse) {
        this.A04 = alternatingKeysAndValues;
        this.A01 = size;
        this.A02 = 1;
        this.A03 = inverse;
        this.A00 = valueHashTable;
    }

    public RegularImmutableBiMap() {
        this.A04 = null;
        this.A01 = new Object[0];
        this.A02 = 0;
        this.A03 = 0;
        this.A00 = this;
    }
}
