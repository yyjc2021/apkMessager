package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import p000X.C4LH;

/* loaded from: classes3.dex */
public abstract class AbstractListMultimap extends AbstractMapBasedMultimap implements C4LH {
    public static final long serialVersionUID = 6588350623831699109L;

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    /* renamed from: AWT, reason: merged with bridge method [inline-methods] */
    public List AWR(Object key) {
        return (List) super.AWR(key);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    /* renamed from: CoC, reason: merged with bridge method [inline-methods] */
    public List CoB(Object key) {
        return (List) super.CoB(key);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection CqK(Iterable key, Object values) {
        return super.CqK(key, values);
    }
}
