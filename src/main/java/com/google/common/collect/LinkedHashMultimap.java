package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C123025qk;
import p000X.C51052OjE;
import p000X.InterfaceC55883Rre;
import p000X.RXG;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class LinkedHashMultimap extends LinkedHashMultimapGwtSerializationDependencies {
    public static final long serialVersionUID = 1;
    public transient int A00;
    public transient ValueEntry A01;

    public final class ValueEntry extends ImmutableEntry implements InterfaceC55883Rre {
        public ValueEntry nextInValueBucket;
        public ValueEntry predecessorInMultimap;
        public InterfaceC55883Rre predecessorInValueSet;
        public int smearedValueHash;
        public ValueEntry successorInMultimap;
        public InterfaceC55883Rre successorInValueSet;

        public InterfaceC55883Rre A00() {
            InterfaceC55883Rre interfaceC55883Rre = this.predecessorInValueSet;
            interfaceC55883Rre.getClass();
            return interfaceC55883Rre;
        }

        @Override // p000X.InterfaceC55883Rre
        public InterfaceC55883Rre BGt() {
            InterfaceC55883Rre interfaceC55883Rre = this.successorInValueSet;
            interfaceC55883Rre.getClass();
            return interfaceC55883Rre;
        }

        @Override // p000X.InterfaceC55883Rre
        public void D3H(InterfaceC55883Rre entry) {
            this.predecessorInValueSet = entry;
        }

        @Override // p000X.InterfaceC55883Rre
        public void D52(InterfaceC55883Rre entry) {
            this.successorInValueSet = entry;
        }
    }

    public static LinkedHashMultimap A00() {
        CompactLinkedHashMap compactLinkedHashMap = new CompactLinkedHashMap(16);
        compactLinkedHashMap.accessOrder = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LinkedHashMultimap linkedHashMultimap = new LinkedHashMultimap(compactLinkedHashMap);
        linkedHashMultimap.A00 = 2;
        linkedHashMultimap.A00 = 2;
        ValueEntry valueEntry = new ValueEntry(null, null);
        valueEntry.smearedValueHash = 0;
        valueEntry.nextInValueBucket = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        linkedHashMultimap.A01 = valueEntry;
        valueEntry.successorInMultimap = valueEntry;
        valueEntry.predecessorInMultimap = valueEntry;
        return linkedHashMultimap;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        ValueEntry valueEntry = new ValueEntry(null, null);
        valueEntry.smearedValueHash = 0;
        valueEntry.nextInValueBucket = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = valueEntry;
        valueEntry.successorInMultimap = valueEntry;
        valueEntry.predecessorInMultimap = valueEntry;
        this.A00 = 2;
        int i = stream.readInt();
        CompactLinkedHashMap compactLinkedHashMap = new CompactLinkedHashMap(12);
        compactLinkedHashMap.accessOrder = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object object = stream.readObject();
            compactLinkedHashMap.put(object, A0I(object));
        }
        int i3 = stream.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            Object object2 = stream.readObject();
            Object object3 = stream.readObject();
            Collection collection = (Collection) compactLinkedHashMap.get(object2);
            collection.getClass();
            collection.add(object3);
        }
        A0L(compactLinkedHashMap);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(keySet().size());
        Iterator it = keySet().iterator();
        while (it.hasNext()) {
            stream.writeObject(it.next());
        }
        stream.writeInt(((AbstractMapBasedMultimap) this).A00);
        Iterator it2 = A0M().iterator();
        while (it2.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it2);
            stream.writeObject(entryA13.getKey());
            stream.writeObject(entryA13.getValue());
        }
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.AbstractC50880OgH
    public Iterator A0C() {
        return new RXG(this);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.AbstractC50880OgH
    public Iterator A0D() {
        return new C123025qk(new RXG(this));
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public /* bridge */ /* synthetic */ Collection A0H() {
        return new CompactLinkedHashSet(this.A00);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public Collection A0I(Object key) {
        return new C51052OjE(this, key, this.A00);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection AS3() {
        return A0M();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, p000X.C4G6
    public void clear() {
        super.clear();
        ValueEntry valueEntry = this.A01;
        valueEntry.successorInMultimap = valueEntry;
        valueEntry.predecessorInMultimap = valueEntry;
    }
}
