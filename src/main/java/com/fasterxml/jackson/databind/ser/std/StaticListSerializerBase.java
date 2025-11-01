package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer;
import com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer;
import java.util.Collection;
import p000X.AbstractC57752iI;
import p000X.AbstractC65042x3;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass588;
import p000X.C38801m1;
import p000X.C38991mN;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class StaticListSerializerBase extends StdSerializer implements InterfaceC55745Rnp {
    public Boolean _unwrapSingle;

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        Collection collection = (Collection) obj;
        return collection == null || collection.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    @Override // p000X.InterfaceC55745Rnp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        JsonSerializer jsonSerializerA0Q;
        Object objA0c;
        if (interfaceC56093Rvi != null) {
            AbstractC72713Vx abstractC72713VxA02 = abstractC90784Lo._config.A02();
            AbstractC65042x3 abstractC65042x3Ayn = interfaceC56093Rvi.Ayn();
            jsonSerializerA0Q = (abstractC65042x3Ayn == null || (objA0c = abstractC72713VxA02.A0c(abstractC65042x3Ayn)) == null) ? null : abstractC90784Lo.A0Q(abstractC65042x3Ayn, objA0c);
        }
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        Boolean boolA01 = c38801m1A02 != null ? c38801m1A02.A01(AnonymousClass588.A04) : null;
        JsonSerializer jsonSerializerA0H = A0H(interfaceC56093Rvi, jsonSerializerA0Q, abstractC90784Lo);
        if (jsonSerializerA0H == null) {
            jsonSerializerA0H = abstractC90784Lo.A0L(interfaceC56093Rvi, String.class);
        }
        if (!C38991mN.A0N(jsonSerializerA0H)) {
            return new CollectionSerializer(abstractC90784Lo.A09().A0A(String.class), jsonSerializerA0H, null, Collection.class, true);
        }
        if (AbstractC57752iI.A00(boolA01, this._unwrapSingle)) {
            return this;
        }
        if (this instanceof StringCollectionSerializer) {
            StringCollectionSerializer stringCollectionSerializer = new StringCollectionSerializer(this);
            stringCollectionSerializer._unwrapSingle = boolA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return stringCollectionSerializer;
        }
        IndexedStringListSerializer indexedStringListSerializer = new IndexedStringListSerializer(this);
        indexedStringListSerializer._unwrapSingle = boolA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return indexedStringListSerializer;
    }
}
