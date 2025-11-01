package com.fasterxml.jackson.databind.ser.std;

import java.util.TimeZone;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C4UL;
import p000X.EnumC39391nP;

/* loaded from: classes3.dex */
public class TimeZoneSerializer extends StdScalarSerializer {
    public TimeZoneSerializer() {
        super(TimeZone.class);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        TimeZone timeZone = (TimeZone) obj;
        C4UL c4ulA03 = abstractC111145Jc.A03(EnumC39391nP.A0C, timeZone);
        c4ulA03.A01 = TimeZone.class;
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, c4ulA03);
        c4mk.A1A(timeZone.getID());
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A1A(((TimeZone) obj).getID());
    }
}
