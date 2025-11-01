package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.ser.std.NumberSerializer;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;

/* loaded from: classes2.dex */
public abstract class ToStringSerializerBase extends StdSerializer {
    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A0C, obj));
        A0D(c4mk, abstractC90784Lo, obj);
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        if (!(this instanceof ToStringSerializer)) {
            throw new IllegalStateException();
        }
        c4mk.A1A(obj.toString());
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        if (this instanceof NumberSerializer.BigDecimalAsStringSerializer) {
            return false;
        }
        if (this instanceof ToStringSerializer) {
            return obj.toString().isEmpty();
        }
        throw new IllegalStateException();
    }
}
