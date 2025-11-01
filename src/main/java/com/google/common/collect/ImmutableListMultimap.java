package com.google.common.collect;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC53328QCk;
import p000X.AbstractC53954Qjm;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C4G6;
import p000X.C4LH;
import p000X.C63V;

/* loaded from: classes4.dex */
public class ImmutableListMultimap extends ImmutableMultimap implements C4LH {
    public static final long serialVersionUID = 0;

    public ImmutableListMultimap(ImmutableMap map, int size) {
        super(map, size);
    }

    public static EmptyImmutableListMultimap A00() {
        return EmptyImmutableListMultimap.A00;
    }

    public static C63V A01() {
        return new C63V();
    }

    public static ImmutableListMultimap A02(C4G6 multimap) {
        if (multimap.isEmpty()) {
            return A00();
        }
        if (multimap instanceof ImmutableListMultimap) {
            ImmutableListMultimap immutableListMultimap = (ImmutableListMultimap) multimap;
            if (!((ImmutableMultimap) immutableListMultimap).A01.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return A04(multimap.AA8().entrySet());
    }

    public static ImmutableListMultimap A03(Object obj) {
        C63V c63vA01 = A01();
        c63vA01.A04("charset", obj);
        return c63vA01.A03();
    }

    public static ImmutableListMultimap A04(Collection collection) {
        if (collection.isEmpty()) {
            return A00();
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) entry.getValue());
            if (!immutableListCopyOf.isEmpty()) {
                builder.put(key, immutableListCopyOf);
                size += immutableListCopyOf.size();
            }
        }
        return new ImmutableListMultimap(builder.buildOrThrow(), size);
    }

    public static ImmutableListMultimap A05(Collection mapEntries, Comparator valueComparator) {
        if (mapEntries.isEmpty()) {
            return A00();
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(mapEntries.size());
        Iterator it = mapEntries.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            ImmutableList.Builder builder2 = (ImmutableList.Builder) entry.getValue();
            ImmutableList immutableListBuild = valueComparator == null ? builder2.build() : builder2.buildSorted(valueComparator);
            builder.put(key, immutableListBuild);
            size += immutableListBuild.size();
        }
        return new ImmutableListMultimap(builder.buildOrThrow(), size);
    }

    @Deprecated
    public static final void A06() {
        throw AnonymousClass001.A0p();
    }

    @Deprecated
    public static final void A07() {
        throw AnonymousClass001.A0p();
    }

    private void readObject(ObjectInputStream stream) throws Throwable {
        stream.defaultReadObject();
        int i = stream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0V("Invalid key count ", i));
        }
        ImmutableMap.Builder builderA0O = C18O.A0O();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = stream.readObject();
            object.getClass();
            int i4 = stream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException(AbstractC10760Rg.A0V("Invalid value count ", i4));
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            int i5 = 0;
            do {
                Object object2 = stream.readObject();
                object2.getClass();
                builder.add(object2);
                i5++;
            } while (i5 < i4);
            builderA0O.put(object, builder.build());
            i2 += i4;
        }
        try {
            AbstractC53328QCk.A00.A00(this, builderA0O.buildOrThrow());
            try {
                AbstractC53328QCk.A01.A00.set(this, Integer.valueOf(i2));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        } catch (IllegalArgumentException e2) {
            throw new InvalidObjectException(e2.getMessage()).initCause(e2);
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        AbstractC53954Qjm.A02(this, stream);
    }

    @Override // p000X.C4LH
    /* renamed from: A0K, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ImmutableList AWR(Object key) {
        ImmutableList immutableList = (ImmutableList) ((ImmutableMultimap) this).A01.get(key);
        return immutableList == null ? ImmutableList.m410of() : immutableList;
    }

    @Override // p000X.C4G6
    @Deprecated
    public /* bridge */ /* synthetic */ Collection CoB(Object key) {
        A06();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4LH
    /* renamed from: CoC */
    public /* bridge */ /* synthetic */ List CoB(Object obj) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4G6
    @Deprecated
    public /* bridge */ /* synthetic */ Collection CqK(Iterable key, Object values) {
        A07();
        throw null;
    }
}
