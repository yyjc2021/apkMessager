package com.google.common.collect;

import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import p000X.C4GT;
import p000X.PNO;
import p000X.PNR;

/* loaded from: classes10.dex */
public abstract class AbstractSortedKeySortedSetMultimap extends AbstractSortedSetMultimap {
    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.AbstractC50880OgH
    public Set A0F() {
        Map map = ((AbstractMapBasedMultimap) this).A01;
        return map instanceof NavigableMap ? new PNR(this, (NavigableMap) map) : map instanceof SortedMap ? new PNO(this, (SortedMap) map) : new C4GT(this, map);
    }

    public SortedMap A0P() {
        return (SortedMap) super.AA8();
    }

    public SortedSet A0Q() {
        return (SortedSet) super.keySet();
    }
}
