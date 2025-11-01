package com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import p000X.InterfaceC56190Rxo;

/* loaded from: classes10.dex */
public abstract class AbstractSortedSetMultimap extends AbstractSetMultimap implements InterfaceC56190Rxo {
    public static final long serialVersionUID = 430848587173315748L;

    @Override // com.google.common.collect.AbstractSetMultimap
    /* renamed from: A0N */
    public /* bridge */ /* synthetic */ Set CqK(Iterable key, Object values) {
        return super.CqK(key, values);
    }

    public SortedSet A0O(Object key) {
        return (SortedSet) super.AWR(key);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection CoB(Object key) {
        return super.CoB(key);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, p000X.C4B1
    /* renamed from: CoD */
    public /* bridge */ /* synthetic */ Set CoB(Object key) {
        return super.CoB(key);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection CqK(Iterable key, Object values) {
        return super.CqK(key, values);
    }
}
