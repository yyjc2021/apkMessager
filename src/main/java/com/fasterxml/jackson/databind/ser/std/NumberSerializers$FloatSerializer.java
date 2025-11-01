package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC90784Lo;
import p000X.C18N;
import p000X.C4MK;
import p000X.EnumC39101mb;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class NumberSerializers$FloatSerializer extends NumberSerializers$Base {
    public static final NumberSerializers$FloatSerializer A00 = new NumberSerializers$FloatSerializer();

    public NumberSerializers$FloatSerializer() {
        super(EnumC39101mb.FLOAT, Float.class, "number");
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A0p(C18N.A00(obj));
    }
}
