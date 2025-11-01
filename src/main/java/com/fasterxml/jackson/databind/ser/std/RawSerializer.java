package com.fasterxml.jackson.databind.ser.std;

import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;

/* loaded from: classes2.dex */
public class RawSerializer extends StdSerializer {
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A07, obj));
        c4mk.A19(obj.toString());
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A19(obj.toString());
    }
}
