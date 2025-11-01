package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.std.ArraySerializerBase;
import p000X.AbstractC38111ku;
import p000X.AbstractC90784Lo;
import p000X.C38101kt;
import p000X.C4MK;
import p000X.InterfaceC55745Rnp;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class StringArraySerializer extends ArraySerializerBase implements InterfaceC55745Rnp {
    public JsonSerializer _elementSerializer;
    public static final AbstractC38111ku A01 = C38101kt.A08.A0E(String.class);
    public static final StringArraySerializer A00 = new StringArraySerializer();

    public StringArraySerializer() {
        super(String[].class);
        this._elementSerializer = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, StringArraySerializer stringArraySerializer, String[] strArr) {
        int length = strArr.length;
        if (length != 0) {
            JsonSerializer jsonSerializer = stringArraySerializer._elementSerializer;
            int i = 0;
            if (jsonSerializer != null) {
                do {
                    String str = strArr[i];
                    if (str == null) {
                        abstractC90784Lo.A0W(c4mk);
                    } else {
                        jsonSerializer.A0D(c4mk, abstractC90784Lo, str);
                    }
                    i++;
                } while (i < length);
                return;
            }
            do {
                String str2 = strArr[i];
                if (str2 == null) {
                    c4mk.A0k();
                } else {
                    c4mk.A1A(str2);
                }
                i++;
            } while (i < length);
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Boolean bool;
        String[] strArr = (String[]) obj;
        int length = strArr.length;
        if (length == 1 && (((bool = this._unwrapSingle) == null && JsonSerializer.A08(abstractC90784Lo)) || bool == Boolean.TRUE)) {
            A00(c4mk, abstractC90784Lo, this, strArr);
            return;
        }
        c4mk.A14(strArr, length);
        A00(c4mk, abstractC90784Lo, this, strArr);
        c4mk.A0i();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((String[]) obj).length == 0;
    }
}
