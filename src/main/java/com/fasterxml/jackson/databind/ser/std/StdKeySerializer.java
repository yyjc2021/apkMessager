package com.fasterxml.jackson.databind.ser.std;

import p000X.AbstractC90784Lo;
import p000X.C4MK;

@Deprecated
/* loaded from: classes10.dex */
public class StdKeySerializer extends StdSerializer {
    public StdKeySerializer() {
        super(Object.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A16(obj.toString());
    }
}
