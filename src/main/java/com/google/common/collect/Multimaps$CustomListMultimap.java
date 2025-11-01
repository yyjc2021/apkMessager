package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;
import p000X.C0RU;
import p000X.C4GT;
import p000X.C5LF;
import p000X.PNO;
import p000X.PNP;
import p000X.PNQ;
import p000X.PNR;

/* loaded from: classes10.dex */
public class Multimaps$CustomListMultimap extends AbstractListMultimap {
    public static final long serialVersionUID = 0;
    public transient Supplier A00;

    public Multimaps$CustomListMultimap(Supplier map, Map factory) {
        boolean zIsEmpty = factory.isEmpty();
        if (!zIsEmpty) {
            Preconditions.checkArgument(zIsEmpty);
            throw C0RU.createAndThrow();
        }
        ((AbstractMapBasedMultimap) this).A01 = factory;
        this.A00 = map;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        object.getClass();
        this.A00 = (Supplier) object;
        Object object2 = stream.readObject();
        object2.getClass();
        A0L((Map) object2);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.A00);
        stream.writeObject(((AbstractMapBasedMultimap) this).A01);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.AbstractC50880OgH
    public Map A0E() {
        Map map = ((AbstractMapBasedMultimap) this).A01;
        return map instanceof NavigableMap ? new PNP(this, (NavigableMap) map) : map instanceof SortedMap ? new PNQ(this, (SortedMap) map) : new C5LF(this, map);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.AbstractC50880OgH
    public Set A0F() {
        Map map = ((AbstractMapBasedMultimap) this).A01;
        return map instanceof NavigableMap ? new PNR(this, (NavigableMap) map) : map instanceof SortedMap ? new PNO(this, (SortedMap) map) : new C4GT(this, map);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public /* bridge */ /* synthetic */ Collection A0H() {
        return (Collection) this.A00.get();
    }
}
