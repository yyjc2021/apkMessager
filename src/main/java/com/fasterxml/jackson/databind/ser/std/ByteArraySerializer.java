package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class ByteArraySerializer extends StdSerializer {
    public static final long serialVersionUID = 1;

    public ByteArraySerializer() {
        super(byte[].class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        byte[] bArr = (byte[]) obj;
        C4UL c4ulA06 = JsonSerializer.A06(c4mk, EnumC39391nP.A07, abstractC111145Jc, bArr);
        c4mk.A0w(abstractC90784Lo._config._base._defaultBase64, bArr, 0, bArr.length);
        abstractC111145Jc.A02(c4mk, c4ulA06);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        byte[] bArr = (byte[]) obj;
        c4mk.A0w(abstractC90784Lo._config._base._defaultBase64, bArr, 0, bArr.length);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((byte[]) obj).length == 0;
    }
}
