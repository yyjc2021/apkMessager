package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.datatype.guava.SimpleCacheDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.GuavaOptionalDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.HashCodeDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.HashMultisetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.HostAndPortDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableBiMapDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableListDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableMapDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableMultisetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableSetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableSortedMapDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableSortedMultisetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.ImmutableSortedSetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.InternetDomainNameDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.LinkedHashMultisetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.RangeDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.RangeSetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.TreeMultisetDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.multimap.list.ArrayListMultimapDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.multimap.list.LinkedListMultimapDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.multimap.set.HashMultimapDeserializer;
import com.fasterxml.jackson.datatype.guava.deser.multimap.set.LinkedHashMultimapDeserializer;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.BoundType;
import com.google.common.collect.EnumBiMap;
import com.google.common.collect.EnumHashBiMap;
import com.google.common.collect.EnumMultiset;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.HashMultiset;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.ImmutableSortedMultiset;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.LinkedHashMultiset;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Range;
import com.google.common.collect.TreeMultimap;
import com.google.common.collect.TreeMultiset;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Optional;
import redex.C$StoreFenceHelper;

/* renamed from: X.1n3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39191n3 extends C4DW implements Serializable {
    public static final long serialVersionUID = 1;
    public BoundType _defaultBoundType = null;

    @NeverInline
    public static void A00(C83823us c83823us, String str) {
        Class cls = c83823us._elementType._class;
        if (!Comparable.class.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A12("Can not handle ", str, " with elements that are not Comparable<?> (", cls.getName(), ")"));
        }
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AU6(AbstractC38111ku abstractC38111ku) {
        if (AbstractC83793uo.class.isAssignableFrom(abstractC38111ku._class)) {
            return new RangeSetDeserializer();
        }
        Class cls = abstractC38111ku._class;
        if (cls == Range.class) {
            return new RangeDeserializer(abstractC38111ku, this._defaultBoundType);
        }
        if (cls == C83803uq.class) {
            return HostAndPortDeserializer.A00;
        }
        if (cls == C83813ur.class) {
            return InternetDomainNameDeserializer.A00;
        }
        if (cls == AbstractC63062tG.class) {
            return HashCodeDeserializer.A00;
        }
        return null;
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUB(JsonDeserializer jsonDeserializer, AbstractC83623uT abstractC83623uT, C83823us c83823us) {
        Class cls = c83823us._class;
        if (!ImmutableCollection.class.isAssignableFrom(cls)) {
            if (!InterfaceC83833ut.class.isAssignableFrom(cls)) {
                return null;
            }
            if (InterfaceC56189Rxn.class.isAssignableFrom(cls)) {
                TreeMultiset.class.isAssignableFrom(cls);
                return new TreeMultisetDeserializer(c83823us, jsonDeserializer, abstractC83623uT);
            }
            if (LinkedHashMultiset.class.isAssignableFrom(cls)) {
                return new LinkedHashMultisetDeserializer(c83823us, jsonDeserializer, abstractC83623uT);
            }
            if (!HashMultiset.class.isAssignableFrom(cls)) {
                EnumMultiset.class.isAssignableFrom(cls);
            }
            return new HashMultisetDeserializer(c83823us, jsonDeserializer, abstractC83623uT);
        }
        if (!ImmutableList.class.isAssignableFrom(cls)) {
            if (ImmutableMultiset.class.isAssignableFrom(cls)) {
                if (!ImmutableSortedMultiset.class.isAssignableFrom(cls)) {
                    return new ImmutableMultisetDeserializer(c83823us, jsonDeserializer, null, abstractC83623uT, null);
                }
                A00(c83823us, "ImmutableSortedMultiset");
                return new ImmutableSortedMultisetDeserializer(c83823us, jsonDeserializer, null, abstractC83623uT, null);
            }
            if (ImmutableSet.class.isAssignableFrom(cls)) {
                if (!ImmutableSortedSet.class.isAssignableFrom(cls)) {
                    return new ImmutableSetDeserializer(c83823us, jsonDeserializer, null, abstractC83623uT, null);
                }
                A00(c83823us, "ImmutableSortedSet");
                return new ImmutableSortedSetDeserializer(c83823us, jsonDeserializer, null, abstractC83623uT, null);
            }
        }
        return new ImmutableListDeserializer(c83823us, jsonDeserializer, null, abstractC83623uT, null);
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUQ(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC83623uT abstractC83623uT, C83603uR c83603uR) {
        Class cls = c83603uR._class;
        if (ImmutableMap.class.isAssignableFrom(cls)) {
            return ImmutableSortedMap.class.isAssignableFrom(cls) ? new ImmutableSortedMapDeserializer(c83603uR, jsonDeserializer, abstractC83613uS, null, abstractC83623uT) : ImmutableBiMap.class.isAssignableFrom(cls) ? new ImmutableBiMapDeserializer(c83603uR, jsonDeserializer, abstractC83613uS, null, abstractC83623uT) : new ImmutableMapDeserializer(c83603uR, jsonDeserializer, abstractC83613uS, null, abstractC83623uT);
        }
        if (!InterfaceC83633uU.class.isAssignableFrom(cls)) {
            return null;
        }
        EnumBiMap.class.isAssignableFrom(cls);
        EnumHashBiMap.class.isAssignableFrom(cls);
        HashBiMap.class.isAssignableFrom(cls);
        return null;
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUR(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC83623uT abstractC83623uT, C63862uu c63862uu) {
        Optional optionalEmpty;
        Class cls = c63862uu._class;
        if (C4LH.class.isAssignableFrom(cls)) {
            ImmutableListMultimap.class.isAssignableFrom(cls);
            if (!ArrayListMultimap.class.isAssignableFrom(cls)) {
                if (!LinkedListMultimap.class.isAssignableFrom(cls)) {
                    PNx.class.isAssignableFrom(cls);
                }
            }
            return new ArrayListMultimapDeserializer(jsonDeserializer, abstractC83613uS, abstractC83623uT, c63862uu);
        }
        if (C4B1.class.isAssignableFrom(cls)) {
            if (InterfaceC56190Rxo.class.isAssignableFrom(cls)) {
                TreeMultimap.class.isAssignableFrom(cls);
                PNy.class.isAssignableFrom(cls);
            }
            if (!ImmutableSetMultimap.class.isAssignableFrom(cls)) {
                if (HashMultimap.class.isAssignableFrom(cls)) {
                    return new HashMultimapDeserializer(jsonDeserializer, abstractC83613uS, abstractC83623uT, c63862uu);
                }
                if (!LinkedHashMultimap.class.isAssignableFrom(cls)) {
                    PNy.class.isAssignableFrom(cls);
                }
            }
            return new LinkedHashMultimapDeserializer(jsonDeserializer, abstractC83613uS, abstractC83623uT, c63862uu);
        }
        if (!C4G6.class.isAssignableFrom(cls)) {
            AbstractC41802Jnr.class.isAssignableFrom(cls);
            if (InterfaceC50553OYf.class.isAssignableFrom(cls)) {
                SimpleCacheDeserializer simpleCacheDeserializer = new SimpleCacheDeserializer(c63862uu);
                simpleCacheDeserializer.type = c63862uu;
                simpleCacheDeserializer.keyDeserializer = abstractC83613uS;
                simpleCacheDeserializer.elementTypeDeserializer = abstractC83623uT;
                simpleCacheDeserializer.elementDeserializer = jsonDeserializer;
                simpleCacheDeserializer.nullProvider = null;
                simpleCacheDeserializer.skipNullValues = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                optionalEmpty = Optional.of(simpleCacheDeserializer);
            } else {
                optionalEmpty = Optional.empty();
            }
            if (optionalEmpty.isPresent()) {
                return (JsonDeserializer) optionalEmpty.get();
            }
            return null;
        }
        return new LinkedListMultimapDeserializer(jsonDeserializer, abstractC83613uS, abstractC83623uT, c63862uu);
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUY(JsonDeserializer jsonDeserializer, AbstractC83623uT abstractC83623uT, AnonymousClass372 anonymousClass372) {
        if (C18O.A1W(anonymousClass372._class, com.google.common.base.Optional.class)) {
            return new GuavaOptionalDeserializer(anonymousClass372, jsonDeserializer, null, abstractC83623uT);
        }
        return null;
    }
}
