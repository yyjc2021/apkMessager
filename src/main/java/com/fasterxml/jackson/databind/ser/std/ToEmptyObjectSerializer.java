package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.EnumC39391nP;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class ToEmptyObjectSerializer extends StdSerializer {
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        abstractC111145Jc.A02(c4mk, abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A06, obj)));
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A15(obj, 0);
        c4mk.A0j();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return true;
    }
}
