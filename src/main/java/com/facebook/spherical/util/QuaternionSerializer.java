package com.facebook.spherical.util;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC44814L6t;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class QuaternionSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new QuaternionSerializer(), Quaternion.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Quaternion quaternion = (Quaternion) obj;
        if (quaternion == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        float f = quaternion.f3825w;
        c4mk.A16("w");
        c4mk.A0p(f);
        float f2 = quaternion.f3826x;
        c4mk.A16("x");
        c4mk.A0p(f2);
        float f3 = quaternion.f3827y;
        c4mk.A16("y");
        c4mk.A0p(f3);
        AbstractC44814L6t.A1M(c4mk, "z", quaternion.f3828z);
    }
}
