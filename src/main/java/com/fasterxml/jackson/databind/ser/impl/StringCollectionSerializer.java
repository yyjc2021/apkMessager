package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class StringCollectionSerializer extends StaticListSerializerBase {
    public static final StringCollectionSerializer A00 = new StringCollectionSerializer();

    public StringCollectionSerializer() {
        super(Collection.class, false);
        this._unwrapSingle = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Collection collection) throws Throwable {
        int i = 0;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (strA0h == null) {
                    abstractC90784Lo.A0W(c4mk);
                } else {
                    c4mk.A1A(strA0h);
                }
                i++;
            }
        } catch (Exception e) {
            StdSerializer.A04(abstractC90784Lo, collection, e, i);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        Collection collection = (Collection) obj;
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A05, abstractC111145Jc, collection);
        c4mk.A11(collection);
        A00(c4mk, abstractC90784Lo, collection);
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        Boolean bool;
        Collection collection = (Collection) obj;
        int size = collection.size();
        if (size == 1 && (((bool = this._unwrapSingle) == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE)) {
            A00(c4mk, abstractC90784Lo, collection);
            return;
        }
        c4mk.A14(collection, size);
        A00(c4mk, abstractC90784Lo, collection);
        c4mk.A0i();
    }
}
