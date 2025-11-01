package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.TreeSet;
import p000X.AbstractC53954Qjm;
import p000X.C5LF;
import p000X.PNP;
import p000X.PNQ;

/* loaded from: classes10.dex */
public class TreeMultimap extends AbstractSortedKeySortedSetMultimap {
    public static final long serialVersionUID = 0;
    public transient Comparator A00;
    public transient Comparator A01;

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Comparator comparator = (Comparator) stream.readObject();
        comparator.getClass();
        this.A00 = comparator;
        Comparator comparator2 = (Comparator) stream.readObject();
        comparator2.getClass();
        this.A01 = comparator2;
        A0L(new TreeMap(this.A00));
        AbstractC53954Qjm.A01(this, stream, stream.readInt());
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.A00);
        stream.writeObject(this.A01);
        AbstractC53954Qjm.A02(this, stream);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.AbstractC50880OgH
    public Map A0E() {
        Map map = ((AbstractMapBasedMultimap) this).A01;
        return map instanceof NavigableMap ? new PNP(this, (NavigableMap) map) : map instanceof SortedMap ? new PNQ(this, (SortedMap) map) : new C5LF(this, map);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public /* bridge */ /* synthetic */ Collection A0H() {
        return new TreeSet(this.A01);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public Collection A0I(Object key) {
        if (key == null) {
            this.A00.compare(key, key);
        }
        return A0H();
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Map AA8() {
        return super.A0P();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection AWR(Object key) {
        return super.A0O(key);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, p000X.C4B1
    /* renamed from: AWU */
    public /* bridge */ /* synthetic */ Set AWR(Object key) {
        return super.A0O(key);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.A0Q();
    }
}
