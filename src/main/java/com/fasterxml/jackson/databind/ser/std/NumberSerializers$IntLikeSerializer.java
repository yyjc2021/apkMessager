package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C4MK;
import p000X.EnumC39101mb;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class NumberSerializers$IntLikeSerializer extends NumberSerializers$Base {
    public static final NumberSerializers$IntLikeSerializer A00 = new NumberSerializers$IntLikeSerializer();

    public NumberSerializers$IntLikeSerializer() {
        super(EnumC39101mb.INT, Number.class, "integer");
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A0q(AnonymousClass001.A01(obj));
    }
}
