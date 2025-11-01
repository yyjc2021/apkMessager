package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC53954Qjm;
import p000X.C0RU;
import p000X.C4G6;

/* loaded from: classes2.dex */
public final class ArrayListMultimap extends ArrayListMultimapGwtSerializationDependencies {
    public static final long serialVersionUID = 0;
    public transient int A00;

    public ArrayListMultimap(C4G6 multimap) {
        int size = multimap.keySet().size();
        int i = multimap instanceof ArrayListMultimap ? ((ArrayListMultimap) multimap).A00 : 3;
        CompactHashMap compactHashMap = new CompactHashMap(size);
        boolean zIsEmpty = compactHashMap.isEmpty();
        if (!zIsEmpty) {
            Preconditions.checkArgument(zIsEmpty);
            throw C0RU.createAndThrow();
        }
        ((AbstractMapBasedMultimap) this).A01 = compactHashMap;
        this.A00 = i;
        Cjy(multimap);
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.A00 = 3;
        int i = stream.readInt();
        A0L(new CompactHashMap());
        AbstractC53954Qjm.A01(this, stream, i);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        AbstractC53954Qjm.A02(this, stream);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public /* bridge */ /* synthetic */ Collection A0H() {
        return new ArrayList(this.A00);
    }

    public ArrayListMultimap() {
        CompactHashMap compactHashMap = new CompactHashMap(12);
        boolean zIsEmpty = compactHashMap.isEmpty();
        if (zIsEmpty) {
            ((AbstractMapBasedMultimap) this).A01 = compactHashMap;
            this.A00 = 3;
        } else {
            Preconditions.checkArgument(zIsEmpty);
            throw C0RU.createAndThrow();
        }
    }
}
