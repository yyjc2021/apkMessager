package com.facebook.user.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes5.dex */
public class NeoUserStatusSettingSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new NeoUserStatusSettingSerializer(), NeoUserStatusSetting.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        NeoUserStatusSetting neoUserStatusSetting = (NeoUserStatusSetting) obj;
        if (neoUserStatusSetting == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, neoUserStatusSetting.neoUserStatusTag, "neoUserStatusTag");
        int i = neoUserStatusSetting.expirationTime;
        c4mk.A16("expirationTime");
        c4mk.A0q(i);
        int i2 = neoUserStatusSetting.updateTime;
        c4mk.A16("updateTime");
        c4mk.A0q(i2);
        c4mk.A0j();
    }
}
