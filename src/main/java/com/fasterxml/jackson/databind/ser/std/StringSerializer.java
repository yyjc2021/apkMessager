package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

@JacksonStdImpl
/* loaded from: classes2.dex */
public final class StringSerializer extends StdScalarSerializer {
    public static final long serialVersionUID = 1;

    public StringSerializer() {
        super(String.class);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public final void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        c4mk.A1A((String) obj);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A1A((String) obj);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((String) obj).isEmpty();
    }
}
