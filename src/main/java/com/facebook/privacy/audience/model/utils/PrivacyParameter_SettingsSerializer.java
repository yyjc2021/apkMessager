package com.facebook.privacy.audience.model.utils;

import com.facebook.privacy.audience.model.utils.PrivacyParameter;
import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes8.dex */
public class PrivacyParameter_SettingsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new PrivacyParameter_SettingsSerializer(), PrivacyParameter.Settings.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        PrivacyParameter.Settings settings = (PrivacyParameter.Settings) obj;
        if (settings == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        boolean z = settings.noTagExpansion;
        c4mk.A16("no_tag_expansion");
        c4mk.A1D(z);
        c4mk.A0j();
    }
}
