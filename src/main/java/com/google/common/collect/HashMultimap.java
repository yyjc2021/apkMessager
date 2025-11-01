package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import p000X.AbstractC53954Qjm;
import p000X.C4G6;

/* loaded from: classes2.dex */
public final class HashMultimap extends HashMultimapGwtSerializationDependencies {
    public static final long serialVersionUID = 0;
    public transient int A00;

    public HashMultimap(C4G6 multimap) {
        super(new CompactHashMap(multimap.keySet().size()));
        this.A00 = 2;
        Cjy(multimap);
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.A00 = 2;
        int i = stream.readInt();
        A0L(new CompactHashMap(12));
        AbstractC53954Qjm.A01(this, stream, i);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        AbstractC53954Qjm.A02(this, stream);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public /* bridge */ /* synthetic */ Collection A0H() {
        return new CompactHashSet(this.A00);
    }

    public HashMultimap() {
        super(new CompactHashMap(12));
        this.A00 = 2;
        this.A00 = 2;
    }
}
