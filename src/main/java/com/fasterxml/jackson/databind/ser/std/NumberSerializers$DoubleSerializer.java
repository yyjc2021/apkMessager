package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC111145Jc;
import p000X.AbstractC114125Xe;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C83193tS;
import p000X.EnumC39391nP;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class NumberSerializers$DoubleSerializer extends NumberSerializers$Base {
    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        String[] strArr = C83193tS.A03;
        if (!(!AbstractC114125Xe.A00(dDoubleValue))) {
            c4mk.A0o(dDoubleValue);
            return;
        }
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A0A, obj));
        c4mk.A0o(dDoubleValue);
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A0o(((Number) obj).doubleValue());
    }
}
