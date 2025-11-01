package com.google.common.collect;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import p000X.C0RU;
import p000X.C27C;
import p000X.C4B1;
import p000X.C56L;
import p000X.PNT;
import p000X.PNU;

/* loaded from: classes10.dex */
public abstract class AbstractSetMultimap extends AbstractMapBasedMultimap implements C4B1 {
    public static final long serialVersionUID = 7431625294878419160L;

    @NeverInline
    public AbstractSetMultimap(Map map) {
        boolean zIsEmpty = map.isEmpty();
        if (zIsEmpty) {
            ((AbstractMapBasedMultimap) this).A01 = map;
        } else {
            Preconditions.checkArgument(zIsEmpty);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public /* bridge */ /* synthetic */ Collection A0G() {
        if (!(this instanceof AbstractSortedSetMultimap)) {
            return Collections.emptySet();
        }
        TreeSet treeSet = new TreeSet(((TreeMultimap) ((AbstractSortedSetMultimap) this)).A01);
        return treeSet instanceof NavigableSet ? C27C.A06(treeSet) : Collections.unmodifiableSortedSet(treeSet);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public Collection A0J(Object key, Collection collection) {
        return this instanceof AbstractSortedSetMultimap ? collection instanceof NavigableSet ? new PNT(null, this, key, (NavigableSet) collection) : new PNU(null, this, key, (SortedSet) collection) : new C56L(this, key, (Set) collection);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public Collection A0K(Collection collection) {
        return this instanceof AbstractSortedSetMultimap ? collection instanceof NavigableSet ? C27C.A06((NavigableSet) collection) : Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
    }

    public Set A0M() {
        return (Set) super.AS3();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    /* renamed from: A0N, reason: merged with bridge method [inline-methods] */
    public Set CqK(Iterable key, Object values) {
        return (Set) super.CqK(key, values);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection AS3() {
        return super.AS3();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    /* renamed from: AWU, reason: merged with bridge method [inline-methods] */
    public Set AWR(Object key) {
        return (Set) super.AWR(key);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    /* renamed from: CoD, reason: merged with bridge method [inline-methods] */
    public Set CoB(Object key) {
        return (Set) super.CoB(key);
    }
}
