package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.util.List;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18N;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public final class IndexedStringListSerializer extends StaticListSerializerBase {
    public static final IndexedStringListSerializer A00 = new IndexedStringListSerializer();
    public static final long serialVersionUID = 1;

    public IndexedStringListSerializer() {
        super(List.class, false);
        this._unwrapSingle = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, List list, int i) throws Throwable {
        for (int i2 = 0; i2 < i; i2++) {
            try {
                String strA0w = C18N.A0w(list, i2);
                if (strA0w == null) {
                    abstractC90784Lo.A0W(c4mk);
                } else {
                    c4mk.A1A(strA0w);
                }
            } catch (Exception e) {
                StdSerializer.A04(abstractC90784Lo, list, e, i2);
                throw C0RU.createAndThrow();
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        List list = (List) obj;
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A05, abstractC111145Jc, list);
        c4mk.A11(list);
        A00(c4mk, abstractC90784Lo, list, list.size());
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        Boolean bool;
        List list = (List) obj;
        int size = list.size();
        if (size == 1 && (((bool = this._unwrapSingle) == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE)) {
            A00(c4mk, abstractC90784Lo, list, 1);
            return;
        }
        c4mk.A14(list, size);
        A00(c4mk, abstractC90784Lo, list, size);
        c4mk.A0i();
    }
}
