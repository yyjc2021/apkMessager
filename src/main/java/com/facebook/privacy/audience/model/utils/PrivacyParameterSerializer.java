package com.facebook.privacy.audience.model.utils;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes11.dex */
public class PrivacyParameterSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new PrivacyParameterSerializer(), PrivacyParameter.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        PrivacyParameter privacyParameter = (PrivacyParameter) obj;
        if (privacyParameter == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "value", privacyParameter.value);
        AbstractC39481nm.A0E(c4mk, "deny", privacyParameter.deny);
        AbstractC39481nm.A0E(c4mk, "allow", privacyParameter.allow);
        AbstractC39481nm.A0E(c4mk, "friends", privacyParameter.friends);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, privacyParameter.settings, "settings");
        c4mk.A0j();
    }
}
