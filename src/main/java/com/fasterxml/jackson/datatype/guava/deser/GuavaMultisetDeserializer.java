package com.fasterxml.jackson.datatype.guava.deser;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultiset;
import com.google.common.collect.BoundType;
import com.google.common.collect.GeneralRange;
import com.google.common.collect.HashMultiset;
import com.google.common.collect.LinkedHashMultiset;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.TreeMultiset;
import p000X.C4MV;
import p000X.C53523QMk;
import p000X.C54077Qnw;
import p000X.InterfaceC83833ut;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class GuavaMultisetDeserializer extends GuavaCollectionDeserializer {
    public static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0U(C4MV c4mv) {
        return A16();
    }

    public InterfaceC83833ut A16() {
        if (!(this instanceof TreeMultisetDeserializer)) {
            if (this instanceof LinkedHashMultisetDeserializer) {
                LinkedHashMultiset linkedHashMultiset = new LinkedHashMultiset();
                ((AbstractMapBasedMultiset) linkedHashMultiset).A01 = linkedHashMultiset.A07();
                return linkedHashMultiset;
            }
            HashMultiset hashMultiset = new HashMultiset();
            ((AbstractMapBasedMultiset) hashMultiset).A01 = hashMultiset.A07();
            return hashMultiset;
        }
        NaturalOrdering naturalOrdering = NaturalOrdering.A02;
        TreeMultiset treeMultiset = new TreeMultiset();
        Preconditions.checkNotNull(naturalOrdering);
        treeMultiset.comparator = naturalOrdering;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        BoundType boundType = BoundType.OPEN;
        treeMultiset.A00 = new GeneralRange(boundType, boundType, null, null, naturalOrdering, false, false);
        C54077Qnw c54077Qnw = new C54077Qnw();
        treeMultiset.A01 = c54077Qnw;
        c54077Qnw.A07 = c54077Qnw;
        c54077Qnw.A05 = c54077Qnw;
        treeMultiset.A02 = new C53523QMk();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return treeMultiset;
    }
}
